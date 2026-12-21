package com.lukejohnsen.eventreg.event;

import java.time.Instant;

public record CreateEventRequest(String name, String description, String venue, Instant startsAt, Integer capacity) {
}
