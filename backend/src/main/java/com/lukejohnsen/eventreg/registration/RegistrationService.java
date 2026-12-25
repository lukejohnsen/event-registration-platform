package com.lukejohnsen.eventreg.registration;

import com.lukejohnsen.eventreg.attendee.Attendee;
import com.lukejohnsen.eventreg.attendee.AttendeeRepository;
import com.lukejohnsen.eventreg.event.Event;
import com.lukejohnsen.eventreg.event.EventNotFoundException;
import com.lukejohnsen.eventreg.event.EventRepository;
import com.lukejohnsen.eventreg.event.EventService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.util.Locale;

@Service
public class RegistrationService {
    private final EventRepository eventRepository;
    private final AttendeeRepository attendeeRepository;
    private final RegistrationRepository registrationRepository;
    private final EventService eventService;
    private final Clock clock;

    public RegistrationService(EventRepository eventRepository, AttendeeRepository attendeeRepository, RegistrationRepository registrationRepository, EventService eventService, Clock clock) {
        this.eventRepository = eventRepository;
        this.attendeeRepository = attendeeRepository;
        this.registrationRepository = registrationRepository;
        this.eventService = eventService;
        this.clock = clock;
    }

    @Transactional
    public RegistrationResponse register(Long eventId, RegistrationRequest registrationRequest) {
        Event event = eventRepository.findByIdForUpdate(eventId)
                .orElseThrow(() -> new EventNotFoundException(eventId));

        if (!event.getStartsAt().isAfter(Instant.now(clock))) {
            throw new EventAlreadyStartedException(eventId);
        }

        String email = registrationRequest.email().trim().toLowerCase(Locale.ROOT);

        Attendee attendee = attendeeRepository.findByEmail(email)
                .orElseGet(() -> attendeeRepository.save(new Attendee(registrationRequest.fullName(), email)));

        if (registrationRepository.existsByEventIdAndAttendeeId(eventId, attendee.getId())) {
            throw new AlreadyRegisteredException(email, eventId);
        }

        if (eventService.seatsRemaining(event) == 0) {
            throw new EventFullException(eventId);
        }

        try {
            Registration saved = registrationRepository.saveAndFlush(
                    new Registration(event, attendee, RegistrationStatus.CONFIRMED)
            );

            return RegistrationResponse.from(saved);
        } catch (DataIntegrityViolationException e) {
            throw new AlreadyRegisteredException(email, eventId);
        }
    }
}
