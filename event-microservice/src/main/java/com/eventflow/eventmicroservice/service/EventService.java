package com.eventflow.eventmicroservice.service;

import com.eventflow.eventmicroservice.dto.EventDTO;
import com.eventflow.eventmicroservice.model.Event;
import com.eventflow.eventmicroservice.repo.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;


    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public String createAnEvent(EventDTO eventDTO){
        Event event = new Event();
        event.setName(eventDTO.getName());
        event.setDateTime(eventDTO.getDateTime());
        Event event1 = eventRepository.save(event);
        return "Event Create Success";
    }

    public String deleteAnEvent(Long id){
       Optional<Event> event = eventRepository.findById(id);
       Event ActualEvent = event.get();
       eventRepository.delete(ActualEvent);
       return "Delete Success";
    }

    public List<EventDTO> getAllEvents() {

        return eventRepository.findAll()
                .stream()
                .map(event -> EventDTO.builder()
                        .id(event.getId())
                        .name(event.getName())
                        .dateTime(event.getDateTime())
                        .build())
                .toList();
    }

    public EventDTO validateEventById(Long id){

        Optional<Event> optionalEvent = eventRepository.findById(id);

        EventDTO eventDTO = new EventDTO();
        eventDTO.setId(optionalEvent.get().getId());
        eventDTO.setName(optionalEvent.get().getName());
        eventDTO.setDateTime(optionalEvent.get().getDateTime());
        return eventDTO;

    }

}
