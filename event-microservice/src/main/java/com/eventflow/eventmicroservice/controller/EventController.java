package com.eventflow.eventmicroservice.controller;

import com.eventflow.eventmicroservice.dto.EventDTO;
import com.eventflow.eventmicroservice.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/event")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<EventDTO>> getAllEvent(){
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @PostMapping("/create")
    public ResponseEntity<String> createEvent(
            @RequestBody EventDTO eventDTO) {

        String createdEvent = eventService.createAnEvent(eventDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdEvent);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteEvent(
            @RequestParam Long id) {

        String createdEvent = eventService.deleteAnEvent(id);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdEvent);
    }

    @GetMapping("/validate")
    public ResponseEntity<EventDTO> validateById(
            @RequestParam Long id
    ){
        return ResponseEntity.ok(eventService.validateEventById(id));
    }


}
