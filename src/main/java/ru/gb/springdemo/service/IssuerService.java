package ru.gb.springdemo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.gb.springdemo.api.IssueRequest;
import ru.gb.springdemo.model.Issue;
import ru.gb.springdemo.repository.BookRepository;
import ru.gb.springdemo.repository.IssueRepository;
import ru.gb.springdemo.repository.ReaderRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class IssuerService {

    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;
    private final IssueRepository issueRepository;

    @Value("${application.issue.max-allowed-books:1}")
    private int maxAllowedBooks;

    public IssuerService(BookRepository bookRepository, ReaderRepository readerRepository, IssueRepository issueRepository) {
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
        this.issueRepository = issueRepository;
    }

    public Issue issue(IssueRequest request) {
        if (!bookRepository.existsById(request.getBookId())) {
            throw new NoSuchElementException("Не найдена книга с идентификатором \"" + request.getBookId() + "\"");
        }
        if (!readerRepository.existsById(request.getReaderId())) {
            throw new NoSuchElementException("Не найден читатель с идентификатором \"" + request.getReaderId() + "\"");
        }

        List<Issue> activeIssues = issueRepository.findActiveByReaderId(request.getReaderId());
        if (activeIssues.size() >= maxAllowedBooks) {
            throw new IllegalStateException("У читателя превышен лимит книг. Максимум: " + maxAllowedBooks);
        }

        Issue issue = new Issue(request.getBookId(), request.getReaderId());
        return issueRepository.save(issue);
    }

    public Issue getIssueById(long id) {
        return issueRepository.findById(id).orElse(null);
    }

    public void returnBook(long issueId) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new NoSuchElementException("Не найдена выдача с идентификатором \"" + issueId + "\""));

        issue.setReturnedAt(LocalDateTime.now());
        issueRepository.save(issue);
    }

    public List<Issue> getIssuesByReaderId(long readerId) {
        return issueRepository.findByReaderId(readerId);
    }
}