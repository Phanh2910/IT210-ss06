package ra.edu.book.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.edu.book.model.Book;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> getSampleBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "The Great Gatsby", "F. Scott Fitzgerald", 250000));
        books.add(new Book(2, "Thinking in Java", "Bruce Eckel", 350000));
        books.add(new Book(3, "Effective Java", "Joshua Bloch", 450000));
        books.add(new Book(4, "Clean Code", "Robert C. Martin", 290000));
        return books;
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", getSampleBooks());
        return "book-list";
    }

    @GetMapping("/{id}")
    public String bookDetails(@PathVariable("id") int id, Model model) {
        List<Book> books = getSampleBooks();
        Book foundBook = null;
        for (Book book : books) {
            if (book.getId() == id) {
                foundBook = book;
                break;
            }
        }
        if (foundBook != null) {
            model.addAttribute("book", foundBook);
            return "book-details";
        }
        return "redirect:/books";
    }
}