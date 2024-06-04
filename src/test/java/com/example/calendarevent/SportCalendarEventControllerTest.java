package com.example.calendarevent;

import com.example.calendarevent.controller.SportCalendarEventController;
import com.example.calendarevent.model.SportCalendarEvent;
import com.example.calendarevent.repository.SportCalendarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.text.SimpleDateFormat;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class SportCalendarEventControllerTest {

    @Mock
    private SportCalendarRepository repository;

    @InjectMocks
    private SportCalendarEventController controller;

    private SportCalendarEvent event1;
    private SportCalendarEvent event2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        event1 = new SportCalendarEvent(1L, 13, "site1", new Date());
        event2 = new SportCalendarEvent(2L, 34, "site2", new Date());
    }

    @Test
    void createSportCalendarEvent() {
        when(repository.save(any(SportCalendarEvent.class))).thenReturn(event1);

        ResponseEntity<SportCalendarEvent> response = controller.createSportCalendarEvent(event1);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(event1, response.getBody());
    }

    @Test
    void getAllSportCalendarEvents() {
        List<SportCalendarEvent> events = Arrays.asList(event1, event2);
        when(repository.findAll()).thenReturn(events);

        List<SportCalendarEvent> response = controller.getAllSportCalendarEvents();

        assertEquals(2, response.size());
        assertEquals(events, response);
    }

    @Test
    void getSportCalendarEventById() {
        when(repository.findById(1L)).thenReturn(Optional.of(event1));

        ResponseEntity<SportCalendarEvent> response = controller.getSportCalendarEventById(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(event1, response.getBody());
    }

    @Test
    void getSportCalendarEventById_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        ResponseEntity<SportCalendarEvent> response = controller.getSportCalendarEventById(1L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void updateSportCalendarEvent() {
        SportCalendarEvent updatedEvent = new SportCalendarEvent(1L, 13, "site1_updated", new Date());
        when(repository.findById(1L)).thenReturn(Optional.of(event1));
        when(repository.save(any(SportCalendarEvent.class))).thenReturn(updatedEvent);

        ResponseEntity<SportCalendarEvent> response = controller.updateSportCalendarEvent(1L, updatedEvent);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(updatedEvent, response.getBody());
    }

    @Test
    void updateSportCalendarEvent_NotFound() {
        SportCalendarEvent updatedEvent = new SportCalendarEvent(1L, 13, "site1_updated", new Date());
        when(repository.findById(1L)).thenReturn(Optional.empty());

        ResponseEntity<SportCalendarEvent> response = controller.updateSportCalendarEvent(1L, updatedEvent);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void deleteSportCalendarEvent() {
        doNothing().when(repository).deleteById(1L);

        ResponseEntity<HttpStatus> response = controller.deleteSportCalendarEvent(1L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void deleteSportCalendarEvent_Error() {
        doThrow(new RuntimeException()).when(repository).deleteById(1L);

        ResponseEntity<HttpStatus> response = controller.deleteSportCalendarEvent(1L);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testGetSportCalendarEventsByDate_MultipleEventsSameDate() throws Exception {
        // Sample date
        Date expectedDate = new SimpleDateFormat("yyyy-MM-dd").parse("2024-07-27");

        // Mock repository behavior (multiple events with the same date)
        List<SportCalendarEvent> mockEvents = Arrays.asList(
                new SportCalendarEvent(1L, 10, "site_A", expectedDate),
                new SportCalendarEvent(2L, 20, "site_B", expectedDate),
                new SportCalendarEvent(3L, 30, "site_C", expectedDate)
        );
        when(repository.findByDate(expectedDate)).thenReturn(mockEvents);

        // Perform the test call
        ResponseEntity<List<SportCalendarEvent>> response = controller.getSportCalendarEventsByDate("2024-07-27");

        // Assert response status and content size
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(3, response.getBody().size());

        // Assert returned events contain all expected events (order doesn't matter)
        List<SportCalendarEvent> responseEvents = response.getBody();
        assertTrue(responseEvents.containsAll(mockEvents));
    }



}
