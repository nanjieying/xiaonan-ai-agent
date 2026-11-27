# xiaonan AI Agent

xiaonan AI Agent 应用平台，包含 Agent 编排、MCP 工具、知识库 RAG、技能管理、模型配置、数据源和对话管理。

后端为 Spring Boot 模块化单体，使用 Java 17、Spring Boot 3.3.5、LangChain4j 1.20.1、MyBatis-Plus、Sa-Token；前端为 Vue 3、TypeScript、Vite、Naive UI 和 Vben 工作区。不依赖 Nacos，业务数据使用 MySQL；向量库按需配置 pgvector 或 Milvus。

## 工程结构

| 路径 | 职责 |
| --- | --- |
| `xiaonan-server` | Spring Boot 启动入口、环境配置 |
| `xiaonan-core` | Agent、MCP、知识库、模型、技能及聊天运行时 |
| `xiaonan-aigc` | AI 业务 API、实体和基础业务实现 |
| `xiaonan-auth` | 登录认证与权限 |
| `xiaonan-datasource` | 数据源管理 |
| `xiaonan-monitor` | 监控与运行统计 |
| `xiaonan-common` | BOM、公共工具、存储与任务等公共模块 |
| `xiaonan-frontend/apps/xiaonan` | 前端业务应用，包名 `@xiaonan/frontend` |
| `docs/db/xiaonan.sql` | MySQL 初始化脚本 |
| `docker` | Compose、Nginx、Supervisor 和配置示例 |

后端 Maven groupId 和 Java 根包均为 `cn.xiaonan`，配置前缀为 `xiaonan`，项目环境变量前缀为 `XIAONAN_`。第三方库的包名保持原样。

## 本地启动

准备 JDK 17、Node.js 22.18+（22.x）、pnpm 10.32.1 和 MySQL 8。Maven 可使用仓库中的 `./mvnw`；macOS 若 `JAVA_HOME` 无效，可先执行 `export JAVA_HOME=$(/usr/libexec/java_home -v 17)`。

### 1. 初始化数据库

新建数据库 `xiaonan`，并在该库中导入 `docs/db/xiaonan.sql`：

```bash
mysql -u root -p -e 'CREATE DATABASE xiaonan CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;'
mysql -u root -p xiaonan < docs/db/xiaonan.sql
```

初始化脚本含 `DROP TABLE`，仅用于新库；已有业务数据库需另行制定迁移方案。

### 2. 配置后端

```bash
cp xiaonan-server/src/main/resources/application-local.example.yml \
   xiaonan-server/src/main/resources/application-local.yml
export XIAONAN_MYSQL_USERNAME=root
export XIAONAN_MYSQL_PASSWORD='你的数据库密码'
export XIAONAN_ADMIN_PASSWORD='你的管理员密码'
```

默认连接 `localhost:3306/xiaonan`。初始化 SQL 包含开发示例账号 `admin / 123456`，导入后应修改其密码；`XIAONAN_ADMIN_PASSWORD` 仅配置本地兜底账号，不会覆盖数据库账号密码。连接地址可通过 `XIAONAN_MYSQL_URL` 覆盖。本地配置文件已被 Git 忽略，不应提交真实密码和模型密钥。

```bash
./mvnw -B -ntp verify
java -jar xiaonan-server/target/xiaonan-server.jar
```

后端监听 `http://localhost:8080`，业务接口前缀 `/api`，健康检查 `/actuator/health`。默认启用 `local` 配置；若构建后修改本地配置，需要重新打包或通过 `--spring.config.additional-location=file:<配置路径>` 加载外部配置。

### 3. 启动前端

```bash
cd xiaonan-frontend
pnpm install --frozen-lockfile
pnpm dev
```

访问 `http://localhost:5888`。开发服务器将 `/api` 代理至 `http://localhost:8080/api`。前端环境变量位于 `apps/xiaonan/.env*`；更改后端地址时修改该应用的 `vite.config.ts`。安装依赖会生成工作区工具入口，不会自动安装 Git hooks。

### 4. 配置 AI 能力

登录后添加模型供应商及其 API Key，配置可用的聊天模型。知识库还需配置嵌入模型与向量数据源；MCP 服务需配置对应连接地址或本地启动命令。默认文件存储使用本地目录 `/tmp/xiaonan-oss`，可切换为 S3 兼容存储。Docling 是可选外部服务，默认关闭。

## 验证与打包

```bash
# 仓库根目录：编译并打包全部后端模块
./mvnw -B -ntp verify

# 前端目录
pnpm typecheck
pnpm test:unit
pnpm build
```

前端产物为 `xiaonan-frontend/apps/xiaonan/dist`，后端产物为 `xiaonan-server/target/xiaonan-server.jar`。当前后端没有自动化测试用例，Maven verify 通过只代表编译和打包通过；AI 功能仍需实际数据库、模型及 MCP 服务联调。

`./xiaonan.sh` 提供本地启动辅助命令，使用前需完成数据库配置和前端依赖安装；它依赖 PATH 中的 Maven 和 pnpm。`./build-release.sh` 生成 `release/` 交付目录。容器部署见 [docker/README.md](docker/README.md)，包含应用、MySQL、pgvector 和 RustFS。
