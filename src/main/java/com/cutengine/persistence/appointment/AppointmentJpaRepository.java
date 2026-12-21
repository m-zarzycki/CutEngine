package com.cutengine.persistence.appointment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentJpaRepository extends JpaRepository<AppointmentEntity, Long> {

    List<AppointmentEntity> findByCustomerId(Long customerId);
    List<AppointmentEntity> findByStylistId(Long stylistId);
    List<AppointmentEntity> findByStylistIdAndStartsAtLessThanAndEndsAtGreaterThan(Long stylistId, LocalDateTime startsAt, LocalDateTime endsAt);
}
