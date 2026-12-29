public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidNonNegative(outstandingBalance) ? outstandingBalance : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidNonNegative(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    private boolean isValidPositive(double value) {
        return Double.isFinite(value) && value > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositive(amount)) {
            return false;
        }
        double updated = outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        outstandingBalance = updated;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositive(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Patient [ID: %d] | Name: %s | Age: %d | Diagnosis: %s | Balance: %.2f%n",
                id, getName(), getAge(), diagnosis, outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + getName() + "', age=" + getAge()
                + ", diagnosis='" + diagnosis + "', outstandingBalance=" + outstandingBalance + "}";
    }
}