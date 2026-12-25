package com.lukejohnsen.eventreg.event;

import com.lukejohnsen.eventreg.registration.RegistrationRepository;
import com.lukejohnsen.eventreg.registration.RegistrationStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class EventService {

    private final EventRepository eventRepository;
    private final RegistrationRepository registrationRepository;
    private final Clock clock;


    public EventService(EventRepository eventRepository, RegistrationRepository registrationRepository, Clock clock) {
        this.eventRepository = eventRepository;
        this.registrationRepository = registrationRepository;
        this.clock = clock;
    }

    public List<EventResponse> listUpcoming() {
        return eventRepository.findByStartsAtAfterOrderByStartsAtAsc(Instant.now(clock)).stream()
                .map(this::toResponse)
                .toList();
    }

    public EventResponse get(Long id) {
        return eventRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(()  -> new EventNotFoundException(id));
    }

    @Transactional
    public EventResponse create(CreateEventRequest request) {
        Event saved = eventRepository.save(new Event(request.name(), request.description(), request.venue(), request.startsAt(), request.capacity()));
        return EventResponse.from(saved, seatsRemaining(saved));
    }

    public int seatsRemaining(Event event) {
        long confirmed = registrationRepository.countByEventIdAndStatus(event.getId(), RegistrationStatus.CONFIRMED);
        return Math.max(0, event.getCapacity() - (int) confirmed);
    }

    private EventResponse toResponse(Event event) {
        return EventResponse.from(event, seatsRemaining(event));
    }

}
