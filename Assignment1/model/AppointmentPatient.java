package model;

public final class AppointmentPatient extends Patient {
    public AppointmentPatient(String id, int age) {
        this(id, age, false);
    }
    public AppointmentPatient(String id, int age, boolean eligible) {
        super(id, age, eligible);
    }
    @Override public int calculatePriority() { return age() >= 60 ? 1 : 2; }
}
