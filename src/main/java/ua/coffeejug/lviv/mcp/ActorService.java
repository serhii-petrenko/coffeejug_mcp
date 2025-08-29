package ua.coffeejug.lviv.mcp;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ActorService {

    record Actor(int id, String name, int age, String nationality, String movies) {
    }

    List<Actor> actors = List.of(
            new Actor(1, "Leonardo DiCaprio", 49, "American", "Titanic, Inception, The Wolf of Wall Street"),
            new Actor(2, "Meryl Streep", 74, "American", "The Devil Wears Prada, Mamma Mia, The Iron Lady"),
            new Actor(3, "Robert Downey Jr.", 59, "American", "Iron Man, Sherlock Holmes, Avengers"),
            new Actor(4, "Scarlett Johansson", 39, "American", "Black Widow, Lost in Translation, Marriage Story"),
            new Actor(5, "Tom Hanks", 67, "American", "Forrest Gump, Cast Away, Saving Private Ryan"),
            new Actor(6, "Emma Stone", 35, "American", "La La Land, Easy A, Cruella"),
            new Actor(7, "Ryan Gosling", 43, "Canadian", "La La Land, Drive, Blade Runner 2049"),
            new Actor(8, "Natalie Portman", 42, "Israeli-American", "Black Swan, V for Vendetta, Thor")
    );

    public String getAllActorsAsCsv() {
        StringBuilder csv = new StringBuilder();
        csv.append("ID,Name,Age,Nationality,Famous Movies\n");

        for (Actor actor : actors) {
            csv.append(String.format("%d,%s,%d,%s,\"%s\"\n",
                    actor.id(),
                    actor.name(),
                    actor.age(),
                    actor.nationality(),
                    actor.movies()
            ));
        }

        return csv.toString();
    }

    public Actor getActorById(int id) {
        return actors.stream()
                .filter(actor -> actor.id() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Actor not found with ID: " + id));
    }

}
