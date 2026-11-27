# xiaonan Frontend

xiaonan 前端采用 Vue 3、TypeScript 和 Vite 工作区结构，业务应用位于 `apps/xiaonan`，包名为 `@xiaonan/frontend`。

## 开发

使用 Node.js 22.18+（22.x）和 pnpm 10.32.1：

```bash
pnpm install --frozen-lockfile
pnpm dev
```

入口为 `http://localhost:5888`，代理后端 `http://localhost:8080/api`。管理员凭据由后端配置提供。

## 验证

```bash
pnpm typecheck
pnpm test:unit
pnpm build
```

构建结果位于 `apps/xiaonan/dist`。完整配置见 [项目说明](../README.md)。
