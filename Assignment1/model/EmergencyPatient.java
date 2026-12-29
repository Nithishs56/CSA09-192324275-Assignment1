package model;

public final class EmergencyPatient extends Patient {
    public EmergencyPatient(String id, int age) {
        this(id, age, false);
    }
    public EmergencyPatient(String id, int age, boolean eligible) {
        super(id, age, eligible);
    }
    @Override public int calculatePriority() { return 0; }
}
