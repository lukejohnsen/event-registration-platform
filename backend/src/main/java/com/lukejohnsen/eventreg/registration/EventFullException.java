package com.lukejohnsen.eventreg.registration;

public class EventFullException extends RuntimeException {
    public EventFullException(Long eventId) {
        super("Event " + eventId + " is already full");
    }
}
