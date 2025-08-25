package ru.gb.springdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.gb.springdemo.model.Issue;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    @Query("SELECT i FROM Issue i WHERE i.readerId = :readerId")
    List<Issue> findByReaderId(@Param("readerId") Long readerId);

    @Query("SELECT i FROM Issue i WHERE i.readerId = :readerId AND i.returnedAt IS NULL")
    List<Issue> findActiveByReaderId(@Param("readerId") Long readerId);
}