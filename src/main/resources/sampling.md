```mermaid
sequenceDiagram
participant Server as MCP Server
participant Client as MCP Client (наприклад, VS Code / Claude Desktop)
participant Model as LLM (OpenAI / Claude / Local)

    Server->>Client: JSON-RPC "sampling/createMessage" (messages, params)
    note right of Server: Сервер каже:<br/>"Мені потрібен completion<br/>за цим промптом"

    Client->>Model: Надсилає промпт у свою LLM (із врахуванням контексту, інструкцій)
    Model-->>Client: Згенерований текст (assistant message)

    Client-->>Server: JSON-RPC result {"message": {...}}
    note right of Client: Клієнт повертає готову<br/>відповідь моделі назад серверу

```