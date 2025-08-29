```mermaid
sequenceDiagram
participant User as User
participant Client as MCP Client (VS Code / Claude Desktop)
participant Server as MCP Server
participant LLM as Model (OpenAI/Claude/…)

    User->>Client: Поставити задачу (напр., "знайди у БД замовлення No.123")
    Client->>Server: listTools
    Server-->>Client: Список tools (імена, описи, schema)

    Client->>LLM: Повідомлення користувача + опис доступних tools
    LLM-->>Client: Рішення викликати tool (наприклад, getOrderById)

    Client->>Server: callTool(name=getOrderById, input={id:123})
    Server-->>Client: ToolResult (JSON/текст/…)
    Client->>LLM: Додає ToolResult у контекст
    LLM-->>Client: Пояснення/відповідь користувачу

```