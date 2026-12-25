package com.lukejohnsen.eventreg.registration;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EventAlreadyStartedException extends RuntimeException {
    public EventAlreadyStartedException(Long eventId) {
        super("Event " + eventId + " has already started and is no longer accepting registrations");
    }
}