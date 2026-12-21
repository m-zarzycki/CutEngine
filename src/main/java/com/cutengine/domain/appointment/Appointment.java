package com.cutengine.domain.appointment;

import java.util.Objects;

public class Appointment {

    private final Long id;
    private final Long customerId;
    private final Long stylistId;
    private AppointmentPeriod period;
    private String notes;
    private AppointmentStatus status;

    private Appointment(Long id, Long customerId, Long stylistId, AppointmentPeriod period, String notes, AppointmentStatus status) {
        this.id = id;
        this.customerId = Objects.requireNonNull(customerId, "customerId must not be null");
        this.stylistId = Objects.requireNonNull(stylistId, "stylistId must not be null");
        this.period = Objects.requireNonNull(period, "period must not be null");
        this.notes = notes;
        this.status = Objects.requireNonNull(status, "status must not be null");
    }

    public static Appointment schedule(Long customerId, Long stylistId, AppointmentPeriod period, String notes) {
        return new Appointment(null, customerId, stylistId, period, notes, AppointmentStatus.SCHEDULED);
    }

    public static Appointment restore(Long id, Long customerId, Long stylistId, AppointmentPeriod period, String notes, AppointmentStatus status) {
        Objects.requireNonNull(id, "id must not be null");
        return new Appointment(id, customerId, stylistId, period, notes, status);
    }

    public void cancel() {
        this.status = status.transitionTo(AppointmentStatus.CANCELLED);
    }

    public void complete() {
        this.status = status.transitionTo(AppointmentStatus.COMPLETED);
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getStylistId() {
        return stylistId;
    }

    public AppointmentPeriod getPeriod() {
        return period;
    }

    public String getNotes() {
        return notes;
    }

    public AppointmentStatus getStatus() {
        return status;
    }
}
