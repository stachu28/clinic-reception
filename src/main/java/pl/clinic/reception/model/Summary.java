package pl.clinic.reception.model;

public record Summary(Patient patient, Doctor doctor) {

    public String toLine() {
        return patient.fullName() + ", tel. " + patient.phone()
                + " | lekarz: " + doctor.fullName() + " (" + doctor.specialization() + ")";
    }
}