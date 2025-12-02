package com.eventpower.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.eventpower.entity.Event;

public interface EventRepository extends CrudRepository<Event, Long> {

    List<Event> findByName(String name);

    Event findById(long id);
}
