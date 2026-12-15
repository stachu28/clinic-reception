package pl.clinic.reception.system;

import pl.clinic.reception.model.Doctor;

import java.util.concurrent.atomic.AtomicInteger;

public class DoctorSchedule {

    private final AtomicInteger calls = new AtomicInteger();

    public Doctor find(String id) {
        System.out.println("grafik lekarzy: " + Thread.currentThread().getName());
        Slow.pause();
        if (calls.incrementAndGet() % 2 == 0) {
            throw new IllegalStateException("system lekarzy nie odpowiada");
        }
        return new Doctor(id, "Jan Kowalski", "kardiolog");
    }
}