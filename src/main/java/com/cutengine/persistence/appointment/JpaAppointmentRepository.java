package com.cutengine.persistence.appointment;

import com.cutengine.domain.appointment.Appointment;
import com.cutengine.domain.appointment.AppointmentPeriod;
import com.cutengine.domain.appointment.AppointmentRepository;
import com.cutengine.domain.appointment.AppointmentStatus;
import com.cutengine.exception.ResourceNotFoundException;
import com.cutengine.repository.StylistRepository;
import com.cutengine.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaAppointmentRepository implements AppointmentRepository {

    private final AppointmentJpaRepository appointmentJpaRepository;
    private final UserRepository userRepository;
    private final StylistRepository stylistRepository;

    JpaAppointmentRepository(AppointmentJpaRepository appointmentJpaRepository, UserRepository userRepository, StylistRepository stylistRepository) {
        this.appointmentJpaRepository = appointmentJpaRepository;
        this.userRepository = userRepository;
        this.stylistRepository = stylistRepository;
    }

    @Override
    public Appointment save(Appointment appointment) {
        AppointmentEntity entity;

        if (appointment.getId() == null) {
            entity = new AppointmentEntity(
                    userRepository.getReferenceById(appointment.getCustomerId()),
                    stylistRepository.getReferenceById(appointment.getStylistId()),
                    appointment.getPeriod().startsAt(),
                    appointment.getPeriod().endsAt(),
                    appointment.getNotes(),
                    AppointmentEntity.Status.valueOf(appointment.getStatus().name())
            );
        } else {
            entity = appointmentJpaRepository.findById(appointment.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono wizyty o ID: " + appointment.getId()));

            entity.update(
                    appointment.getPeriod().startsAt(),
                    appointment.getPeriod().endsAt(),
                    appointment.getNotes(),
                    AppointmentEntity.Status.valueOf(appointment.getStatus().name())
            );
        }

        AppointmentEntity savedEntity = appointmentJpaRepository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Appointment> findById(Long id) {
        return appointmentJpaRepository.findById(id)
                .map(this::toDomain);
    }

    private Appointment toDomain(AppointmentEntity appointmentEntity) {
        return Appointment.restore(
                appointmentEntity.getId(),
                appointmentEntity.getCustomer().getId(),
                appointmentEntity.getStylist().getId(),
                new AppointmentPeriod(appointmentEntity.getStartsAt(), appointmentEntity.getEndsAt()),
                appointmentEntity.getNotes(),
                AppointmentStatus.valueOf(appointmentEntity.getStatus().name())
        );
    }
}
