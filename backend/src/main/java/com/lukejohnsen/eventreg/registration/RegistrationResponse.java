package com.lukejohnsen.eventreg.registration;

import java.time.Instant;

public record RegistrationResponse(Long id, Long eventId, String fullName, String email, RegistrationStatus status, Instant createdAt) {
    public static RegistrationResponse from(Registration registration) {
        return new RegistrationResponse(registration.getId(),
                registration.getEvent().getId(),
                registration.getAttendee().getFullName(),
                registration.getAttendee().getEmail(),
                registration.getStatus(),
                registration.getCreatedAt());
    }
}

