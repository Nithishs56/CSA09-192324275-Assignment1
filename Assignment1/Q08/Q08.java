package application;

import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;
import model.*;
import model.Appointment.Mode;
import service.*;

public class Q08 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Doctor d = new Doctor("D1", "General", new BigDecimal("500.00"));
        LocalDate day = LocalDate.of(2026, 12, 22);
        Centre c = new Centre(d, day, 2, FeePolicy.SUBSIDY);
        EmergencyPatient p = new EmergencyPatient(in.next(), in.nextInt());
        Identified record = p;
        QueueEligible entry = p;
        System.out.println(record.id() + " urgent=" + entry.urgent());
    }
}
