package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q06 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        Patient[] people = {new WalkInPatient("W", in.nextInt()),
            new AppointmentPatient("A", in.nextInt()), new EmergencyPatient("E", in.nextInt())};
        for (Patient p : people)
            System.out.println(p.getClass().getSimpleName() + " age=" + p.age()
                + " priority=" + p.calculatePriority());
    }
}
