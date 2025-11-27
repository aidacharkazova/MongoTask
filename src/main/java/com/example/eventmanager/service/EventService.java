package com.example.eventmanager.service;

import com.example.eventmanager.model.Event;
import com.example.eventmanager.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public Event createEvent(Event event) {
        return repository.save(event);
    }

    public List<Event> findAllEvents() {
        return repository.findAll();
    }

    public Optional<Event> findEventById(String id) {
        return repository.findById(id);
    }

    public Optional<Event> updateEvent(String id, Event updatedEvent) {
        return repository.findById(id).map(existingEvent -> {
            existingEvent.setTitle(updatedEvent.getTitle());
            existingEvent.setDate(updatedEvent.getDate());
            existingEvent.setCategory(updatedEvent.getCategory());
            existingEvent.setMaxAttendees(updatedEvent.getMaxAttendees());
            existingEvent.setLocation(updatedEvent.getLocation());

            return repository.save(existingEvent);
        });
    }

    public void deleteEvent(String id) {
        repository.deleteById(id);
    }


    public List<Event> findFutureEvents(LocalDate date) {
        return repository.findByDateAfter(date);
    }

    public List<Event> getFilteredEvents(String category, int attendees) {
        return repository.findByCategoryAndMaxAttendeesGreaterThan(category, attendees);
    }
}

