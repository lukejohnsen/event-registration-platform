package com.lukejohnsen.eventreg.event;

import jakarta.validation.constraints.*;

import java.time.Instant;

public record CreateEventRequest(
        @NotBlank
        @Size(max = 120)
        String name ,
        String description,
        @NotBlank
        @Size(max = 200)
        String venue,
        @NotNull
        @Future
        Instant startsAt,
        @NotNull
        @Positive
        Integer capacity) {
}
