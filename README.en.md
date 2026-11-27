# xiaonan AI Agent

xiaonan is an AI Agent application platform, including Agents, MCP integrations, RAG knowledge bases, skills, model management and the Vue administration frontend.

The Java root package and Maven groupId are `cn.xiaonan`; modules use the `xiaonan-` prefix. The frontend lives in `xiaonan-frontend/apps/xiaonan` with package name `@xiaonan/frontend`. Configuration keys use `xiaonan` and project environment variables use `XIAONAN_`.

Use JDK 17, MySQL 8, Node.js 22.18+ (22.x), and pnpm 10.32.1. Follow the [local setup instructions](README.md) to initialize a new database and configure credentials before starting the backend. Build with `./mvnw -B -ntp verify`; run `java -jar xiaonan-server/target/xiaonan-server.jar`. In `xiaonan-frontend`, run `pnpm install --frozen-lockfile` and `pnpm dev`.

Backend: port 8080, API prefix `/api`. Frontend: port 5888. AI and retrieval features require actual model credentials and a configured vector data source; MCP requires reachable servers.
