package com.lukejohnsen.eventreg.registration;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class AlreadyRegisteredException extends RuntimeException {
    public AlreadyRegisteredException(String email, Long eventId) {
        super(email + " is already registered for event " + eventId);
    }
}
