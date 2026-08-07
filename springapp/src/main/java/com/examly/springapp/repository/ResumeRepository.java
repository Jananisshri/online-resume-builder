package com.examly.springapp.repository;

import com.examly.springapp.model.Resume;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByUser(User user);

    Optional<Resume> findByIdAndUser(Long id, User user);

    List<Resume> findByTitleContainingIgnoreCase(String title);

    Optional<Resume> findByShareToken(String shareToken);
}