```mermaid
sequenceDiagram
    participant User as User
    participant Client as MCP Client (VS Code / Claude Desktop)
    participant Server as MCP Server
    participant LLM as Model (OpenAI/Claude/…)

    User->>Client: "Підсумуй файл/дані"
    Client->>Server: listResources
    Server-->>Client: Ресурси (URI, описи, можливі params)

    User->>Client: Обрати ресурс (напр., resource:repo/README.md)
    Client->>Server: readResource(uri, params)
    Server-->>Client: ResourceContents (text/binary + mime)

    note over Client: Клієнт може обрізати/нормалізувати контент

    Client->>LLM: Надсилає вміст ресурсу як контекст (messages/attachments)
    LLM-->>Client: Відповідь (резюме/аналіз/трансформація)
    Client-->>User: Результат для користувача

```