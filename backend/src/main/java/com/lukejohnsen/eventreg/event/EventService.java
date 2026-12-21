package com.lukejohnsen.eventreg.event;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventService {

    private final EventRepository eventRepository;
    private final Clock clock;

    public EventService(EventRepository eventRepository, Clock clock) {
        this.eventRepository = eventRepository;
        this.clock = clock;
    }

    public List<EventResponse> listUpcoming() {
        return eventRepository.findByStartsAtAfterOrderByStartsAtAsc(Instant.now(clock)).stream()
                .map(EventResponse::from)
                .toList();
    }

    public EventResponse get(Long id) {
        return eventRepository.findById(id)
                .map(EventResponse::from)
                .orElseThrow();
    }

    @Transactional
    public EventResponse create(CreateEventRequest request) {
        Event saved = eventRepository.save(new Event(request.name(), request.description(), request.venue(), request.startsAt(), request.capacity()));
        return EventResponse.from(saved);
    }


}
