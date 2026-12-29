package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q07 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        Patient[] list = {new WalkInPatient("W", in.nextInt()),
            new AppointmentPatient("A", in.nextInt()), new EmergencyPatient("E", in.nextInt())};
        for (Patient p : list) System.out.println(p.id() + " -> " + p.calculatePriority());
        System.out.println(c.allocate((AppointmentPatient)list[1], 0).get().mode());
        System.out.println(c.allocate(new AppointmentPatient("B", 21), 0, Mode.TELE).get().mode());
        System.out.println("Same identity=" + list[0].equals(new WalkInPatient("W", 32)));
    }
}
