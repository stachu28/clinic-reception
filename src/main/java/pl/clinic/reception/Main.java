package pl.clinic.reception;

import pl.clinic.reception.model.Doctor;
import pl.clinic.reception.model.Patient;
import pl.clinic.reception.model.Summary;
import pl.clinic.reception.system.DoctorSchedule;
import pl.clinic.reception.system.PatientRegistry;

public class Main {

    private static final PatientRegistry patients = new PatientRegistry();
    private static final DoctorSchedule doctors = new DoctorSchedule();

    public static void main(String[] args) {
        long start = System.nanoTime();
        String line = sequential("P1", "D1");
        System.out.println("PO KOLEI: " + line + " | " + millisSince(start) + " ms");
    }

    static String sequential(String patientId, String doctorId) {
        Patient patient = patients.find(patientId);
        Doctor doctor = doctors.find(doctorId);
        return new Summary(patient, doctor).toLine();
    }

    private static long millisSince(long start) {
        return (System.nanoTime() - start) / 1_000_000;
    }
}