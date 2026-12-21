package com.cutengine.domain.appointment;

import java.time.LocalDateTime;
import java.util.Objects;

public record AppointmentPeriod(LocalDateTime startsAt, LocalDateTime endsAt) {

    public AppointmentPeriod {
        Objects.requireNonNull(startsAt, "startsAt must not be null");
        Objects.requireNonNull(endsAt, "endsAt must not be null");

        if (!endsAt.isAfter(startsAt)) {
            throw new IllegalArgumentException("Koniec wizyty musi być po jej początku");
        }
    }
}
