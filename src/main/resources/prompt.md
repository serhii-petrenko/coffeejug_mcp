```mermaid
sequenceDiagram
    participant User as User
    participant Client as MCP Client (VS Code / Claude Desktop)
    participant Server as MCP Server
    participant LLM as Model (OpenAI/Claude/…)

    User->>Client: Обрати промпт (наприклад, "generate-tests")
    Client->>Server: listPrompts
    Server-->>Client: Список промптів (id, опис, аргументи)

    User->>Client: Заповнити аргументи (language, sourceCode,…)
    Client->>Server: getPrompt(id, args)
    Server-->>Client: PromptResult = messages[] (system/user/assistant)

    note over Client: Клієнт може додати ресурси (files, diff) або tool-виклики

    Client->>LLM: Надіслати messages[] (із PromptResult + інший контекст)
    LLM-->>Client: Відповідь моделі

    opt За потреби
      Client->>Server: callTool(toolName, input)
      Server-->>Client: Tool result
      Client->>LLM: Оновлений контекст (включно з tool result)
      LLM-->>Client: Остаточна відповідь
    end

```