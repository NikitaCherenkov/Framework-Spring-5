package ru.gb.springdemo.api;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ru.gb.springdemo.model.Book;
import ru.gb.springdemo.model.Issue;
import ru.gb.springdemo.model.Reader;
import ru.gb.springdemo.repository.BookRepository;
import ru.gb.springdemo.repository.IssueRepository;
import ru.gb.springdemo.repository.ReaderRepository;

import java.util.List;

@Controller
public class UIController {

    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;
    private final IssueRepository issueRepository;

    public UIController(BookRepository bookRepository, ReaderRepository readerRepository, IssueRepository issueRepository) {
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
        this.issueRepository = issueRepository;
    }

    @GetMapping("/ui/books")
    public String booksPage(Model model) {
        List<Book> books = bookRepository.findAll();
        model.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/ui/reader")
    public String readersPage(Model model) {
        List<Reader> readers = readerRepository.findAll();
        model.addAttribute("readers", readers);
        return "readers";
    }

    @GetMapping("/ui/issues")
    public String issuesPage(Model model) {
        List<Issue> issues = issueRepository.findAll();
        model.addAttribute("issues", issues);
        return "issues";
    }

    @GetMapping("/ui/reader/{id}")
    public String readerIssuesPage(@PathVariable long id, Model model) {
        Reader reader = readerRepository.findById(id).orElse(null);
        if (reader == null) {
            return "redirect:/ui/reader";
        }
        List<Issue> activeIssues = issueRepository.findActiveByReaderId(id);
        model.addAttribute("reader", reader);
        model.addAttribute("issues", activeIssues);
        return "reader-issues";
    }
}