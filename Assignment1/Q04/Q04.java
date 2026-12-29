package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        AppointmentPatient p = new AppointmentPatient(in.next(), in.nextInt());
        Appointment a = c.allocate(p, 0).orElseThrow();
        Bill b = c.serve().orElseThrow();
        System.out.println(a.patient().id() + " " + a.doctor().specialty() + " " + a.time());
        System.out.println(b.amount() + " paid=" + b.paid());
        b.pay();
        System.out.println("paid=" + b.paid());
    }
}
