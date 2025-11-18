package com.example.demo.repository;

import com.example.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
    // Custom queries if needed
}