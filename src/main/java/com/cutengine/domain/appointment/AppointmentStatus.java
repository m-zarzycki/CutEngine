package com.cutengine.domain.appointment;

public enum AppointmentStatus {

    SCHEDULED,
    COMPLETED,
    CANCELLED;

    public boolean canTransitionTo(AppointmentStatus target) {
        if (target == null) {
            return false;
        }

        return switch (this) {
            case SCHEDULED -> target == COMPLETED || target == CANCELLED;
            case COMPLETED, CANCELLED -> false;
        };
    }


    public AppointmentStatus transitionTo(AppointmentStatus target) {
        if (!canTransitionTo(target)) {
            throw new IllegalStateException("Nie można zmienić statusu wizyty z " + this + " na " + target);
        }
        return target;
    }

    public boolean isFinal() {
        return this == COMPLETED || this == CANCELLED;
    }
}

