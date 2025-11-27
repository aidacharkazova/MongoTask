package com.example.eventmanager.repository;

import com.example.eventmanager.model.Event;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface EventRepository extends MongoRepository<Event, String> {

    List<Event> findByDateAfter(LocalDate date);

    List<Event> findByCategoryAndMaxAttendeesGreaterThan(String category, int attendees);

    List<Event> findByTitleStartingWith(String prefix);
}

