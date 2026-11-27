# xiaonan-ai-agent

前后端分离的空项目骨架，可作为新业务的起点。

- 后端：Java 21、Spring Boot 3.5.4、Maven。
- 前端：Vue 3、TypeScript、Vite，保留类型检查、ESLint 和 Prettier。
- 不包含业务接口、数据库连接或 AI 服务配置；启动无需数据库和 API Key。

## 环境要求

- JDK 21，并将 `JAVA_HOME` 指向有效的 JDK 目录。
- Node.js 22.12 或以上版本、npm。
- 首次构建需要联网下载 Maven 和 npm 依赖。

## 启动后端

在项目根目录执行：

```sh
./mvnw spring-boot:run
```

Windows 使用 `mvnw.cmd spring-boot:run`。

后端监听 `http://localhost:8088`，上下文路径为 `/api`。目前没有业务接口，访问 `/api/` 返回 404 是正常现象。配置文件为 `src/main/resources/application.yml`。

## 启动前端

在另一个终端执行：

```sh
cd yu-ai-code-mother-frontend
npm ci
npm run dev
```

打开终端输出的本地地址，默认是 `http://localhost:5173`。首页仅显示项目名称。

开发服务器已将 `/api` 请求代理到 `http://localhost:8088`，便于后续添加接口。

## 构建与检查

后端，在项目根目录执行：

```sh
./mvnw clean verify
```

可执行 JAR 输出到 `target/xiaonan-ai-agent-0.0.1-SNAPSHOT.jar`。

前端，在 `yu-ai-code-mother-frontend` 目录执行：

```sh
npm run build
npm run lint
```

`build` 包含 TypeScript 类型检查，构建产物输出到 `dist/`。`npm run preview` 可预览构建结果。
