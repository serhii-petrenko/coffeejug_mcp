package ua.coffeejug.lviv.mcp;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.modelcontextprotocol.server.McpServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpApplication.class, args);
	}

	@Bean
	public List<ToolCallback> serverTools(BookService service) {
		return List.of(ToolCallbacks.from(service));
	}

	@Bean
	public List<McpServerFeatures.SyncResourceSpecification> actorResources(ActorService service) {

		var allActorsResource = new McpSchema.Resource(
				"service://all",
				"All Famous Actors",
				"Complete list of famous service in CSV format",
				"text/csv",
				null
		);

		var allActorsSpec = new McpServerFeatures.SyncResourceSpecification(
				allActorsResource,
				(exchange, request) -> {
					String csvContent = service.getAllActorsAsCsv();
					return new McpSchema.ReadResourceResult(
							List.of(new McpSchema.TextResourceContents(
									request.uri(),
									"text/csv",
									csvContent
							))
					);
				}
		);

		var actorByIdResource = new McpSchema.Resource(
				"service://actor/{id}",
				"Actor by ID",
				"Get specific actor information by ID",
				"application/json",
				null
		);

		var actorByIdSpec = new McpServerFeatures.SyncResourceSpecification(
				actorByIdResource,
				(exchange, request) -> {
					try {
						String uri = request.uri();
						String id = uri.substring(uri.lastIndexOf('/') + 1);

						ActorService.Actor actor = service.getActorById(Integer.parseInt(id));
						String jsonContent = new ObjectMapper().writeValueAsString(actor);

						return new McpSchema.ReadResourceResult(
								List.of(new McpSchema.TextResourceContents(
										request.uri(),
										"application/json",
										jsonContent
								))
						);
					} catch (Exception e) {
						throw new RuntimeException("Actor not found", e);
					}
				}
		);

		return List.of(allActorsSpec, actorByIdSpec);
	}

    @Bean
    public List<McpServerFeatures.SyncResourceSpecification> bookResources(BookService service) {

        var allBooksResource = new McpSchema.Resource(
                "books://all",
                "All available books",
                "Complete list of famous service in CSV format",
                "text/csv",
                null
        );

        var allBooksSpec = new McpServerFeatures.SyncResourceSpecification(
                allBooksResource,
                (exchange, request) -> {
                    String csvContent = service.getAllBooksAsCsv();
                    return new McpSchema.ReadResourceResult(
                            List.of(new McpSchema.TextResourceContents(
                                    request.uri(),
                                    "text/csv",
                                    csvContent
                            ))
                    );
                }
        );

        return List.of(allBooksSpec);
    }

}
