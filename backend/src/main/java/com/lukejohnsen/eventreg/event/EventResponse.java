package com.lukejohnsen.eventreg.event;

import java.time.Instant;


public record EventResponse(Long id, String name, String description, String venue, Instant startsAt, int capacity) {

    public static EventResponse from(Event event) {
        return new EventResponse(event.getId(), event.getName(), event.getDescription(), event.getVenue(), event.getStartsAt(), event.getCapacity());
    }
}
