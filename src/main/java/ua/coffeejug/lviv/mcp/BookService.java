package ua.coffeejug.lviv.mcp;


import jakarta.annotation.PostConstruct;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    public record Book(String title, String author, int year) {
    }

    private List<Book> books = new ArrayList<>();

    @Tool(name = "get_books", description = "Get a list of books")
    public List<Book> getBooks() {
        return books;
    }


    @Tool(name = "get_book", description = "Get a single book by title")
    public Book getBook(String title) {
        return books.stream().filter(course -> course.title().equals(title)).findFirst().orElse(null);
    }

    @Tool(name = "add_book", description = "Add a single book")
    public void addBook(Book book) {
        books.add(book);
    }

    public String getAllBooksAsCsv() {
        StringBuilder csv = new StringBuilder();
        csv.append("Title,Author,Year of pub\n");

        for (Book book : books) {
            csv.append(String.format("%s,%s,%d,\n",
                    book.title(),
                    book.author(),
                    book.year()
            ));
        }

        return csv.toString();
    }

    @PostConstruct
    public void init() {
        books.addAll(
                List.of(
                        new Book("To Kill a Mockingbird", "Harper Lee", 1960),
                        new Book("1984", "George Orwell", 1949),
                        new Book("Pride and Prejudice", "Jane Austen", 1813),
                        new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925),
                        new Book("The Catcher in the Rye", "J.D. Salinger", 1951),
                        new Book("Moby-Dick", "Herman Melville", 1851),
                        new Book("The Hobbit", "J.R.R. Tolkien", 1937),
                        new Book("War and Peace", "Leo Tolstoy", 1869),
                        new Book("Brave New World", "Aldous Huxley", 1932),
                        new Book("Crime and Punishment", "Fyodor Dostoevsky", 1866),
                        new Book("Jane Eyre", "Charlotte Brontë", 1847),
                        new Book("The Lord of the Rings", "J.R.R. Tolkien", 1954),
                        new Book("The Brothers Karamazov", "Fyodor Dostoevsky", 1880),
                        new Book("The Alchemist", "Paulo Coelho", 1988),
                        new Book("The Da Vinci Code", "Dan Brown", 2003),
                        new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", 1997),
                        new Book("The Road", "Cormac McCarthy", 2006),
                        new Book("Sapiens: A Brief History of Humankind", "Yuval Noah Harari", 2011),
                        new Book("The Name of the Wind", "Patrick Rothfuss", 2007),
                        new Book("A Game of Thrones", "George R. R. Martin", 1996)
                )
        );
    }

}
