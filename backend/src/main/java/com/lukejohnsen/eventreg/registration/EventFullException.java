package com.lukejohnsen.eventreg.registration;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EventFullException extends RuntimeException {
    public EventFullException(Long eventId) {
        super("Event " + eventId + " is already full");
    }
}
