package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<Library, Integer> {
    // No code needed here. Spring Boot creates it automatically.
}