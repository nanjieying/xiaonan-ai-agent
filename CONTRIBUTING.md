# 开发约定

工程模块、依赖和本地启动步骤见 [README.md](README.md)。

- 后端业务代码统一放在 `cn.xiaonan` 包下，Maven 模块使用 `xiaonan-` 前缀。
- 前端业务代码位于 `xiaonan-frontend/apps/xiaonan`；公共 Vben 包保持原有命名。
- 环境配置前缀为 `xiaonan`，项目环境变量前缀为 `XIAONAN_`。
- 不提交真实凭据、运行数据、依赖目录和构建产物。
- 后端改动运行 `./mvnw -B -ntp verify`；前端改动在 `xiaonan-frontend` 运行 `pnpm typecheck`、相关单元测试和 `pnpm build`。
- 涉及 Agent、MCP、知识库的行为变更，另用实际模型、数据库和 MCP 服务联调。
- Git 提交遵守当前工作区 AGENTS.md 以及用户指定的提交流程。
