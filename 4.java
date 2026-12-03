import java.util.Scanner;

// Base Class
class Patient {
    int patientId;
    String patientName;

    // Default Constructor
    Patient() {
        patientId = 0;
        patientName = "Unknown";
    }

    // Parameterized Constructor
    Patient(int id, String name) {
        patientId = id;
        patientName = name;
    }
}

// Derived Class
class AdmittedPatient extends Patient {
    int daysAdmitted;
    double dailyCharge;

    // Default Constructor
    AdmittedPatient() {
        super();
        daysAdmitted = 0;
        dailyCharge = 2000;
    }

    // Parameterized Constructor
    AdmittedPatient(int id, String name, int days, double charge) {
        super(id, name);
        daysAdmitted = days;
        dailyCharge = charge;
    }

    // Method to calculate total hospital bill
    double calculateBill() {
        return daysAdmitted * dailyCharge;
    }
}

// Derived Class
class InsuredPatient extends AdmittedPatient {
    double insuranceClaim;

    // Default Constructor
    InsuredPatient() {
        super();
        insuranceClaim = 0;
    }

    // Parameterized Constructor
    InsuredPatient(int id, String name, int days, double charge, double claim) {
        super(id, name, days, charge);
        insuranceClaim = claim;
    }

    // Method to calculate final payable amount
    double calculatePayableAmount() {
        return calculateBill() - insuranceClaim;
    }

    // Method to display patient details
    void display() {
        System.out.println("\n========= Patient Billing Details =========");
        System.out.println("Patient ID             : " + patientId);
        System.out.println("Patient Name           : " + patientName);
        System.out.println("Days Admitted          : " + daysAdmitted);
        System.out.println("Daily Charge           : " + dailyCharge);
        System.out.println("Total Hospital Bill    : " + calculateBill());
        System.out.println("Insurance Claim Amount : " + insuranceClaim);
        System.out.println("Final Payable Amount   : " + calculatePayableAmount());
    }
}

// Main Class
public class HospitalBilling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Days Admitted: ");
        int days = sc.nextInt();

        System.out.print("Enter Daily Hospital Charge: ");
        double charge = sc.nextDouble();

        System.out.print("Enter Insurance Claim Amount: ");
        double claim = sc.nextDouble();

        // Object Creation using Parameterized Constructor
        InsuredPatient patient = new InsuredPatient(id, name, days, charge, claim);

        // Display Details
        patient.display();
        sc.close();
    }
}
