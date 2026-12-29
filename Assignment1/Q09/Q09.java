package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q09 {
    static void reject(Runnable test) {
        try {
            test.run();
            throw new AssertionError("Invalid input accepted");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        for (int i = 0; i < 2; i++) {
            int age = in.nextInt();
            reject(() -> new WalkInPatient("X", age));
        }
        reject(() -> new WalkInPatient(" ", 25));
        BigDecimal fee = new BigDecimal(in.next());
        reject(() -> new Doctor("D", "ENT", fee));
        int index = in.nextInt();
        c.book(new AppointmentPatient("A", 30), index, Mode.CLINIC);
        reject(() -> c.book(new AppointmentPatient("B", 31), index, Mode.TELE));
        reject(() -> c.register(new WalkInPatient("A", 29)));
        System.out.println(c.summary());
    }
}
