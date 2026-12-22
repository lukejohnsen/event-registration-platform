package com.lukejohnsen.eventreg.registration;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    boolean existsByEventIdAndAttendeeId(Long eventId, Long attendeeId);

    long countByEventIdAndStatus(Long eventId, RegistrationStatus status);
}
