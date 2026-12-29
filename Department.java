public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = (name != null && !name.isBlank()) ? name.trim() : "General";
        this.doctors = (doctors != null) ? doctors : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayDepartmentInfo() {
        System.out.println("Department: " + name);
        if (doctors.length == 0) {
            System.out.println("  (No doctors assigned)");
            return;
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                System.out.println("  - " + doctor.formatBasicLabel() + " | " + doctor.getSpecialization());
            }
        }
    }
}