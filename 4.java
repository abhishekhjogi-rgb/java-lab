import java.util.Scanner;

class Patient {
    String patientId;
    String patientName;

    Patient(String patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
    }

    void displayPatient() {
        System.out.println("Patient ID   : " + patientId);
        System.out.println("Patient Name : " + patientName);
    }
}

class Admission extends Patient {
    int numberOfDays;
    double dailyCharge;

    Admission(String patientId, String patientName, int numberOfDays, double dailyCharge) {
        super(patientId, patientName);
        this.numberOfDays = numberOfDays;
        this.dailyCharge = dailyCharge;
    }

    double calculateTotalBill() {
        return numberOfDays * dailyCharge;
    }

    void displayAdmission() {
        displayPatient();
        System.out.println("Days Admitted: " + numberOfDays);
        System.out.println("Daily Charge : Rs. " + dailyCharge);
    }
}

class InsuranceBilling extends Admission {
    double claimAmount;

    InsuranceBilling(String patientId, String patientName, int numberOfDays, double dailyCharge, double claimAmount) {
        super(patientId, patientName, numberOfDays, dailyCharge);
        this.claimAmount = claimAmount;
    }

    void displayBill() {
        double totalBill = calculateTotalBill();
        double finalPayable = Math.max(0, totalBill - claimAmount);

        System.out.println("\n===== HOSPITAL BILLING DETAILS =====");
        displayAdmission();
        System.out.println("Total Bill   : Rs. " + totalBill);
        System.out.println("Insurance Claim: Rs. " + claimAmount);
        System.out.println("Final Payable: Rs. " + finalPayable);
    }
}

public class HospitalBillingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Patient ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Number of Days Admitted: ");
        int days = sc.nextInt();
        System.out.print("Enter Daily Charge: ");
        double charge = sc.nextDouble();
        System.out.print("Enter Insurance Claim Amount: ");
        double claim = sc.nextDouble();

        InsuranceBilling bill = new InsuranceBilling(id, name, days, charge, claim);
        bill.displayBill();

        sc.close();
    }
}
