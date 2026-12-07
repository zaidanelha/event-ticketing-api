package com.zaidan.event_ticketing_api.repository;

import com.zaidan.event_ticketing_api.entity.Reservation;
import com.zaidan.event_ticketing_api.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<Reservation> findByIdAndUserId(Long id, Long userId);
    List<Reservation> findByStatusAndExpiresAtBefore(ReservationStatus status, LocalDateTime now);
}