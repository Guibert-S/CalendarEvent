package com.example.calendarevent.controller;

import com.example.calendarevent.model.SportCalendarEvent;
import com.example.calendarevent.repository.SportCalendarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sportsEvents")
public class SportCalendarEventController {

    @Autowired
    private SportCalendarRepository repository;

    @PostMapping
    public ResponseEntity<SportCalendarEvent> createSportCalendarEvent(@RequestBody SportCalendarEvent event) {
        try {
            SportCalendarEvent savedEvent = repository.save(event);
            return new ResponseEntity<>(savedEvent, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public List<SportCalendarEvent> getAllSportCalendarEvents() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SportCalendarEvent> getSportCalendarEventById(@PathVariable("id") long id) {
        Optional<SportCalendarEvent> eventData = repository.findById(id);
        return eventData.map(event -> new ResponseEntity<>(event, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SportCalendarEvent> updateSportCalendarEvent(@PathVariable("id") long id, @RequestBody SportCalendarEvent eventDetails) {
        Optional<SportCalendarEvent> eventData = repository.findById(id);
        if (eventData.isPresent()) {
            SportCalendarEvent updatedEvent = eventData.get();
            updatedEvent.setSportId(eventDetails.getSportId());
            updatedEvent.setSiteId(eventDetails.getSiteId());
            updatedEvent.setDate(eventDetails.getDate());
            return new ResponseEntity<>(repository.save(updatedEvent), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteSportCalendarEvent(@PathVariable("id") long id) {
        try {
            repository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/Bydate/{date}")
    public ResponseEntity<List<SportCalendarEvent>> getSportCalendarEventsByDate(@PathVariable("date") String dateString) {
        try {
            // Parse the date string into a Date object
            Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateString);
            List<SportCalendarEvent> events = repository.findByDate(date);
            return new ResponseEntity<>(events, HttpStatus.OK);
        } catch (ParseException e) {
            // Handle parsing exception appropriately (e.g., return bad request)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Bysiteid/{site_id}")
    public ResponseEntity<List<SportCalendarEvent>> getSportCalendarEventsBySiteId(@PathVariable("site_id") String siteId) {
        try {
            List<SportCalendarEvent> events = repository.findBySiteId(siteId);
            return new ResponseEntity<>(events, HttpStatus.OK);
        } catch (Exception e) {
            // Handle parsing exception appropriately (e.g., return bad request)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }



}
