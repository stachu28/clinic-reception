package pl.clinic.reception.model;

public record Doctor(String id, String fullName, String specialization) {

    public static Doctor unavailable(String id) {
        return new Doctor(id, "dane lekarza niedostępne", "-");
    }
}