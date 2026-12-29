public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        // Composition: owned exclusively by Appointment
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayAppointment() {
        System.out.println("Appointment: " + details);
        if (patient != null) {
            System.out.println("  Patient: " + patient.formatBasicLabel() + " | Diagnosis: " + patient.getDiagnosis());
        }
        if (doctor != null) {
            System.out.println("  Doctor : " + doctor.formatBasicLabel() + " | Specialization: " + doctor.getSpecialization());
        }
    }
}