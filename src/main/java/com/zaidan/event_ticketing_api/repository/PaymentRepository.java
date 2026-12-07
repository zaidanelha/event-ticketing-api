package com.zaidan.event_ticketing_api.repository;

import com.zaidan.event_ticketing_api.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByIdempotencyKey(String idempotencyKey);
    Optional<Payment> findByReservationId(Long reservationId);
}