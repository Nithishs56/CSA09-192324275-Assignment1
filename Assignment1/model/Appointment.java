package model;

import java.time.LocalDateTime;
import java.util.Objects;

public record Appointment(Patient patient, Doctor doctor, LocalDateTime time, Mode mode) {
    public enum Mode { CLINIC, TELE }
    public Appointment {
        if (!(patient instanceof AppointmentPatient))
            throw new IllegalArgumentException("appointment patient required");
        Objects.requireNonNull(doctor);
        Objects.requireNonNull(time);
        Objects.requireNonNull(mode);
    }
}
