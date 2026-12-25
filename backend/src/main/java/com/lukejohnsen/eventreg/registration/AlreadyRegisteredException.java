package com.lukejohnsen.eventreg.registration;

public class AlreadyRegisteredException extends RuntimeException {
    public AlreadyRegisteredException(String email, Long eventId) {
        super(email + " is already registered for event " + eventId);
    }
}
