package pl.clinic.reception.system;

import pl.clinic.reception.model.Patient;

public class PatientRegistry {

    public Patient find(String id) {
        System.out.println("rejestracja pacjentów: " + Thread.currentThread().getName());
        Slow.pause();
        return new Patient(id, "Anna Nowak", "600100200");
    }
}