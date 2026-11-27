# xiaonan-ai-agent 前端

基于 Vue 3 + TypeScript + Vite 的空项目骨架，首页仅显示项目名称。

## 开发

使用 Node.js 22.12 或以上版本，在本目录执行：

```sh
npm ci
npm run dev
```

默认开发地址为 `http://localhost:5173`。`/api` 请求代理到本地后端 `http://localhost:8088`。

## 常用命令

```sh
npm run build       # 类型检查并构建，产物位于 dist/
npm run type-check  # 仅检查 TypeScript 类型
npm run lint        # 检查代码规范
npm run format     # 格式化 src/ 下的源码
npm run preview    # 预览构建产物
```

前后端环境和启动说明见[项目 README](../README.md)。
