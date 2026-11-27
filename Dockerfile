# ==============================================================================
# Xiaonan 一体化镜像
#
# 将前端静态资源与后端服务打包进同一个镜像，由 Supervisor 统一托管：
#   - Nginx  : 对外暴露 80 端口，托管前端静态资源并反向代理 /api 到后端
#   - 后端   : Spring Boot（内嵌 Tomcat，仅监听 127.0.0.1:8080，不对外暴露）
#
# 同时内置运维排查所需工具（curl / vim / netcat / procps / mysql-client /
# postgresql-client / redis-tools），便于在容器内直接连库排查问题。
#
# 构建（在项目根目录执行）：
#   docker build -f Dockerfile -t xiaonan:latest .
#
# 运行：
#   docker run -d --name xiaonan -p 80:80 \
#     -v "$PWD/docker/application-docker.yml:/opt/xiaonan/config/application-docker.yml:ro" \
#     xiaonan:latest
#
# 更推荐使用 docker 目录下的 compose 编排（会拉起 MySQL / PGVector / RustFS）：
#   cd docker && docker compose up -d
# ==============================================================================

# ------------------------------------------------------------------------------
# 阶段 1：构建前端静态资源
# ------------------------------------------------------------------------------
FROM node:22-alpine AS frontend-builder

WORKDIR /build/xiaonan-frontend

# 启用与项目 packageManager 字段一致的 pnpm 版本
RUN corepack enable && corepack prepare pnpm@10.32.1 --activate

# 整体拷贝（node_modules / dist 等已由 .dockerignore 排除）。
# workspace 声明了 packages/@core/* 等多层路径，逐层 COPY 易漏且难维护，
# 这里直接拷全量，依赖安装层仍可被 Docker 缓存复用。
COPY xiaonan-frontend/ ./

# 安装时跳过生命周期脚本，再显式生成 Vben 工作区工具入口。
# 使用冻结锁文件，确保容器与本地构建解析到同一组依赖。
ENV CI=true
RUN pnpm install --frozen-lockfile --ignore-scripts \
    && pnpm run postinstall
RUN pnpm --filter @xiaonan/frontend build

# ------------------------------------------------------------------------------
# 阶段 2：构建后端可执行 jar
# ------------------------------------------------------------------------------
FROM maven:3.9-eclipse-temurin-17 AS backend-builder

WORKDIR /build

# 整体拷贝后端模块（target 等已由 .dockerignore 排除）。
# 依赖下载与编译在 Maven 本地仓库卷 / 分层缓存下仍可复用。
COPY pom.xml ./
COPY xiaonan-common/ xiaonan-common/
COPY xiaonan-auth/ xiaonan-auth/
COPY xiaonan-monitor/ xiaonan-monitor/
COPY xiaonan-core/ xiaonan-core/
COPY xiaonan-aigc/ xiaonan-aigc/
COPY xiaonan-datasource/ xiaonan-datasource/
COPY xiaonan-server/ xiaonan-server/

RUN mvn -B -DskipTests clean package

# ------------------------------------------------------------------------------
# 阶段 3：运行镜像（前后端合一）
# ------------------------------------------------------------------------------
FROM eclipse-temurin:17-jre-jammy

ENV TZ=Asia/Shanghai \
    DEBIAN_FRONTEND=noninteractive \
    LANG=C.UTF-8 \
    JAVA_OPTS="-Xms512m -Xmx1024m -Dfile.encoding=UTF-8 -Duser.timezone=Asia/Shanghai" \
    XIAONAN_HOME=/opt/xiaonan

# Nginx + Supervisor + 常用排查工具（含 MySQL / PostgreSQL / Redis 客户端）
RUN apt-get update \
    && apt-get install -y --no-install-recommends \
        nginx \
        supervisor \
        curl \
        wget \
        vim \
        less \
        netcat-openbsd \
        procps \
        tzdata \
        ca-certificates \
        default-mysql-client \
        postgresql-client \
        redis-tools \
    && rm -rf /var/lib/apt/lists/* \
    && mkdir -p /var/log/supervisor /var/log/nginx /run/nginx "$XIAONAN_HOME" \
    && rm -f /etc/nginx/sites-enabled/default

WORKDIR $XIAONAN_HOME

# 前端静态资源
COPY --from=frontend-builder /build/xiaonan-frontend/apps/xiaonan/dist/ /usr/share/nginx/html/
# 后端可执行 jar
COPY --from=backend-builder /build/xiaonan-server/target/xiaonan-server.jar $XIAONAN_HOME/app.jar
# Nginx / Supervisor 配置与入口脚本
COPY docker/nginx/default.conf /etc/nginx/conf.d/xiaonan.conf
COPY docker/supervisor/xiaonan.conf /etc/supervisor/conf.d/xiaonan.conf
COPY docker/entrypoint.sh /usr/local/bin/xiaonan-entrypoint
COPY xiaonan-frontend/LICENSE ./licenses/frontend-LICENSE
RUN chmod +x /usr/local/bin/xiaonan-entrypoint

# 后端工作目录与持久化目录：
#   logs      —— logback 的 log.path 为相对路径 logs/<appName>，随工作目录落在此处
#   xiaonan-workspace —— 技能解压工作区（xiaonan.skill.workspace-dir 指向该目录）
# 后端工作目录固定为 $XIAONAN_HOME，确保上述相对路径稳定
RUN mkdir -p "$XIAONAN_HOME/logs" "$XIAONAN_HOME/config" "$XIAONAN_HOME/xiaonan-workspace"

VOLUME ["$XIAONAN_HOME/logs", "$XIAONAN_HOME/xiaonan-workspace"]

EXPOSE 80

HEALTHCHECK --interval=30s --timeout=5s --start-period=90s --retries=3 \
    CMD curl -fsS http://127.0.0.1/healthz || exit 1

ENTRYPOINT ["/usr/local/bin/xiaonan-entrypoint"]
CMD ["/usr/bin/supervisord", "-c", "/etc/supervisor/conf.d/xiaonan.conf"]
