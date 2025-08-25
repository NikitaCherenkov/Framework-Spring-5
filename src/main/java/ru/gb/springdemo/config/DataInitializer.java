package ru.gb.springdemo.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.gb.springdemo.model.Book;
import ru.gb.springdemo.model.Reader;
import ru.gb.springdemo.model.Issue;
import ru.gb.springdemo.repository.BookRepository;
import ru.gb.springdemo.repository.ReaderRepository;
import ru.gb.springdemo.repository.IssueRepository;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;
    private final IssueRepository issueRepository;

    public DataInitializer(BookRepository bookRepository,
                           ReaderRepository readerRepository,
                           IssueRepository issueRepository) {
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
        this.issueRepository = issueRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        issueRepository.deleteAll();
        bookRepository.deleteAll();
        readerRepository.deleteAll();

        Book book1 = bookRepository.save(new Book("Война и мир"));
        Book book2 = bookRepository.save(new Book("Преступление и наказание"));
        Book book3 = bookRepository.save(new Book("Мастер и Маргарита"));
        Book book5 = bookRepository.save(new Book("Гарри Поттер и философский камень"));

        Reader reader1 = readerRepository.save(new Reader("Иван Иванов"));
        Reader reader2 = readerRepository.save(new Reader("Петр Петров"));
        Reader reader3 = readerRepository.save(new Reader("Мария Сидорова"));

        Issue issue1 = new Issue(book1.getId(), reader1.getId());
        issueRepository.save(issue1);

        Issue issue2 = new Issue(book2.getId(), reader1.getId());
        issue2.setReturnedAt(LocalDateTime.now().minusDays(5));
        issueRepository.save(issue2);

        Issue issue3 = new Issue(book3.getId(), reader2.getId());
        issueRepository.save(issue3);

        System.out.println("Тестовые данные добавлены");
    }
}