package com.codegnan.OopProgram;

import java.util.*;

class Appointment {
    void schedule() {
        System.out.println("Scheduling an appointment");
    }
}

class DoctorAppointment extends Appointment {
    @Override
    void schedule() {
        Scanner sc = new Scanner(System.in);
        String specialization = sc.nextLine();
        System.out.println("Specialization: " + specialization);
        System.out.println("Doctor appointment scheduled for " + specialization);
    }
}

class DentistAppointment extends Appointment {
    @Override
    void schedule() {
        Scanner sc = new Scanner(System.in);
        String procedure = sc.nextLine();
        System.out.println("Dental procedure: " + procedure);
        System.out.println("Dentist appointment scheduled for " + procedure);
    }
}

 class Main {
    public static void main(String[] args) {

        Appointment base = new Appointment();
        base.schedule();

        DoctorAppointment da = new DoctorAppointment();
        da.schedule();

        DentistAppointment denta = new DentistAppointment();
        denta.schedule();
    }
}
