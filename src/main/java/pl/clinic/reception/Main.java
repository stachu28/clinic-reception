package pl.clinic.reception;

import pl.clinic.reception.model.Doctor;
import pl.clinic.reception.model.Patient;
import pl.clinic.reception.model.Summary;
import pl.clinic.reception.system.DoctorSchedule;
import pl.clinic.reception.system.PatientRegistry;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    private static final PatientRegistry patients = new PatientRegistry();
    private static final DoctorSchedule doctors = new DoctorSchedule();

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            showSequential();
            showParallel(pool);
            showOverload(pool);
        } finally {
            pool.shutdown();
        }
    }

    private static void showSequential() {
        long start = System.nanoTime();
        String line = sequential("P1", "D1");
        System.out.println("PO KOLEI: " + line + " | " + millisSince(start) + " ms");
    }

    private static void showParallel(ExecutorService pool) {
        long start = System.nanoTime();
        String line = parallel("P1", "D1", pool).join();
        System.out.println("RÓWNOLEGLE: " + line + " | " + millisSince(start) + " ms");
    }

    private static void showOverload(ExecutorService pool) {
        for (int i = 1; i <= 2; i++) {
            long start = System.nanoTime();
            String line = parallel("P1", "D1", pool).join();
            System.out.println("AWARIA " + i + ": " + line + " | " + millisSince(start) + " ms");
        }
    }

    static String sequential(String patientId, String doctorId) {
        Patient patient = patients.find(patientId);
        Doctor doctor = doctors.find(doctorId);
        return new Summary(patient, doctor).toLine();
    }

    static CompletableFuture<String> parallel(String patientId, String doctorId, ExecutorService pool) {
        CompletableFuture<Patient> patient = CompletableFuture.supplyAsync(() -> patients.find(patientId), pool);
        CompletableFuture<Doctor> doctor = CompletableFuture.supplyAsync(() -> doctors.find(doctorId), pool)
                .exceptionally(e -> Doctor.unavailable(doctorId));
        return patient.thenCombine(doctor, Summary::new)
                .thenApply(Summary::toLine);
    }

    private static long millisSince(long start) {
        return (System.nanoTime() - start) / 1_000_000;
    }
}