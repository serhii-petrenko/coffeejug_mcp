package ua.coffeejug.lviv.mcp;

import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.mcp.McpToolUtils;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
public class PromptConfig {

    @Bean
    public List<McpServerFeatures.SyncPromptSpecification> prompts() {
        var prompt = new McpSchema.Prompt(
                "keyword",
                "A search request",
                List.of(new McpSchema.PromptArgument("keyword", "The term to search", true))
        );

        var spec = new McpServerFeatures.SyncPromptSpecification(prompt, (exchange, req) -> {
            String keyword = (String) req.arguments().getOrDefault("keyword", "world");
            var userMsg = new McpSchema.PromptMessage(
                    McpSchema.Role.USER,
                    new McpSchema.TextContent("Find one book with '" + keyword + "' in the title")
            );

            return new McpSchema.GetPromptResult("Search prompt", List.of(userMsg));
        });

        return List.of(spec);
    }

    @Bean
    ToolCallbackProvider samplingTool() {
        ToolCallback tool = FunctionToolCallback
                .builder("sample_with_mcp", (SummarizeArgs in, ToolContext ctx) -> {
                    var exOpt = McpToolUtils.getMcpExchange(ctx);
                    if (exOpt.isEmpty()) return Map.of("error", "No MCP exchange");
                    var exchange = exOpt.get();
                    if (exchange.getClientCapabilities().sampling() == null) {
                        return Map.of("error", "Client has no sampling capability");
                    }

                    int max = (in.maxTokens() != null && in.maxTokens() > 0) ? in.maxTokens() : 120;

                    var req = new McpSchema.CreateMessageRequest.Builder()
                            .systemPrompt("You are a concise assistant that summarizes text.")
                            .messages(List.of(
                                    new McpSchema.SamplingMessage(
                                            McpSchema.Role.USER,
                                            new McpSchema.TextContent("Summarize briefly:\n" + in.text())
                                    )
                            ))
                            .maxTokens(max)
                            .build();

                    var res = exchange.createMessage(req);

                    if (res.content() instanceof McpSchema.TextContent tc) {
                        return Map.of("summary", tc.text(), "model", res.model());
                    }
                    return Map.of("summary", String.valueOf(res.content()), "model", res.model());
                })
                .description("Summarize text using the MCP client's LLM via sampling.")
                .inputType(SummarizeArgs.class)
                .build();

        return ToolCallbackProvider.from(tool);
    }

    record SummarizeArgs(String text, Integer maxTokens) {}

}
