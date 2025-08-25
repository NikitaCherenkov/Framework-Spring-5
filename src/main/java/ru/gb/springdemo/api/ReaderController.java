package ru.gb.springdemo.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.gb.springdemo.model.Issue;
import ru.gb.springdemo.model.Reader;
import ru.gb.springdemo.repository.ReaderRepository;
import ru.gb.springdemo.service.IssuerService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/reader")
public class ReaderController {

    private final ReaderRepository readerRepository;
    private final IssuerService issuerService;

    public ReaderController(ReaderRepository readerRepository, IssuerService issuerService) {
        this.readerRepository = readerRepository;
        this.issuerService = issuerService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reader> getReader(@PathVariable long id) {
        Optional<Reader> reader = readerRepository.findById(id);
        if (reader.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(reader.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReader(@PathVariable long id) {
        if (!readerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        readerRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping
    public ResponseEntity<Reader> createReader(@RequestBody ReaderRequest request) {
        Reader reader = new Reader(request.getName());
        readerRepository.save(reader);
        return ResponseEntity.status(HttpStatus.CREATED).body(reader);
    }

    @GetMapping("/{id}/issue")
    public ResponseEntity<List<Issue>> getReaderIssues(@PathVariable long id) {
        if (!readerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        List<Issue> issues = issuerService.getIssuesByReaderId(id);
        return ResponseEntity.ok(issues);
    }
}

class ReaderRequest {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}