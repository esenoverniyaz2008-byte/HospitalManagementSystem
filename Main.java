import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Patients (both constructors)
        Patient p1 = new Patient("Aidos Nurlybekov", 34, "Hypertension", 5000.0);
        Patient p2 = new Patient("Madina Serikova", 27, "Migraine", 12000.0);
        Patient p3 = new Patient();
        p3.setName("Timur Akhmetov");
        p3.setAge(41);
        p3.setDiagnosis("Back pain");
        p3.addCharge(3500.0);

        Patient[] patients = {p1, p2, p3};

        // Doctors (both constructors)
        Doctor d1 = new Doctor("Dr. Alibek Tolegen", 45, "Cardiology", 850000.0);
        Doctor d2 = new Doctor("Dr. Elena Kim", 38, "Neurology", 790000.0);
        Doctor d3 = new Doctor();
        d3.setName("Dr. Daniyar Ospanov");
        d3.setAge(33);
        d3.setSpecialization("Therapist");
        d3.setSalary(620000.0);

        Doctor[] doctors = {d1, d2, d3};

        // Polymorphism via common Person[] reference
        Person[] allPeople = {p1, p2, p3, d1, d2, d3};

        // Departments (aggregation)
        Department cardiology = new Department("Cardiology & Therapy", new Doctor[]{d1, d3});
        Department neurology = new Department("Neurology", new Doctor[]{d2});
        Department[] departments = {cardiology, neurology};

        // Appointments (association + composition)
        Appointment a1 = new Appointment(p1, d1, "2026-12-30", "09:30", "204");
        Appointment a2 = new Appointment(p2, d2, "2026-12-30", "11:00", "310");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "14:15", "105");
        Appointment[] appointments = {a1, a2, a3};

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid integer menu option.");
                scanner.next();
                continue;
            }
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("\n--- All Patients ---");
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                }
                case 2 -> {
                    System.out.println("\n--- All Doctors ---");
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                }
                case 3 -> {
                    System.out.println("\n--- Departments ---");
                    for (Department dept : departments) {
                        dept.displayDepartmentInfo();
                    }
                }
                case 4 -> {
                    System.out.println("\n--- Appointments ---");
                    for (Appointment a : appointments) {
                        a.displayAppointment();
                    }
                }
                case 5 -> {
                    int id = readInt(scanner, "Enter person ID: ");
                    Person found = findPersonById(allPeople, id);
                    if (found == null) {
                        System.out.println("Error: Person with ID " + id + " not found.");
                    } else {
                        found.displayInfo();
                    }
                }
                case 6 -> {
                    int id = readInt(scanner, "Enter patient ID: ");
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    double amount = readDouble(scanner, "Enter charge amount: ");
                    if (patient.addCharge(amount)) {
                        System.out.printf("Success: Charge added. New balance: %.2f%n",
                                patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Invalid charge amount. Balance unchanged.");
                    }
                }
                case 7 -> {
                    int id = readInt(scanner, "Enter patient ID: ");
                    Patient patient = findPatientById(patients, id);
                    if (patient == null) {
                        System.out.println("Error: Patient with ID " + id + " not found.");
                        break;
                    }
                    double amount = readDouble(scanner, "Enter payment amount: ");
                    if (patient.payBill(amount)) {
                        System.out.printf("Success: Payment accepted. New balance: %.2f%n",
                                patient.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Payment rejected (invalid amount or exceeds balance).");
                    }
                }
                case 8 -> {
                    int id = readInt(scanner, "Enter doctor ID: ");
                    Doctor doctor = findDoctorById(doctors, id);
                    if (doctor == null) {
                        System.out.println("Error: Doctor with ID " + id + " not found.");
                        break;
                    }
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter new specialization: ");
                    String newSpec = scanner.nextLine();
                    if (doctor.setSpecialization(newSpec)) {
                        System.out.println("Success: Doctor specialization updated.");
                    } else {
                        System.out.println("Error: Specialization cannot be blank. Value unchanged.");
                    }
                }
                case 0 -> {
                    System.out.println("Exiting HospitalManagementSystem. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Error: Unknown option. Choose between 0 and 8.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Hospital Management System ===");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Select option: ");
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid integer. Try again: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid number. Try again: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}