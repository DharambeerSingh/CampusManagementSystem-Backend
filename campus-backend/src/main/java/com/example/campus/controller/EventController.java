package com.example.campus.controller;



import com.example.campus.model.Event;
import com.example.campus.repository.EventRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*") // temporary for testing
public class EventController {

    private final EventRepository repo;

    public EventController(EventRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return repo.findAll();
    }

    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        return repo.save(event);
    }

    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id, @RequestBody Event event) {
        Event existing = repo.findById(id).orElseThrow();
        existing.setTitle(event.getTitle());
        existing.setDate(event.getDate());
        existing.setDescription(event.getDescription());
        existing.setLocation(event.getLocation());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        repo.deleteById(id);
    }
}

