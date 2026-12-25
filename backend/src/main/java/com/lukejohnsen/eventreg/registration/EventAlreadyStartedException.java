package com.lukejohnsen.eventreg.registration;

public class EventAlreadyStartedException extends RuntimeException {
    public EventAlreadyStartedException(Long eventId) {
        super("Event " + eventId + " has already started and is no longer accepting registrations");
    }
}