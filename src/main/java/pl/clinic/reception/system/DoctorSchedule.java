package pl.clinic.reception.system;

import pl.clinic.reception.model.Doctor;

public class DoctorSchedule {

    public Doctor find(String id) {
        System.out.println("grafik lekarzy: " + Thread.currentThread().getName());
        Slow.pause();
        return new Doctor(id, "Jan Kowalski", "kardiolog");
    }
}