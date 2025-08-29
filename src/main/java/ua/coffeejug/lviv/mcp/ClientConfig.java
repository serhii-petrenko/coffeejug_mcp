package ua.coffeejug.lviv.mcp;

import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;

@Configuration
@Profile("client")
public class ClientConfig {

    @Bean
    CommandLineRunner listTools(List<McpSyncClient> clients) {
        return args -> {
            if (clients.isEmpty()) {
                System.out.println("No MCP clients configured/connected.");
                return;
            }

            McpSyncClient client = clients.get(0);

            var tools = client.listTools();
            tools.tools().forEach(t ->
                    System.out.println("Tool: " + t.name() + " — " + t.description())
            );
        };
    }

}
