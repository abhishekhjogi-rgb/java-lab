import java.util.Scanner;

class Employee {
    String empId;
    String name;
    long phone;
    double salary;
    Scanner sc = new Scanner(System.in);

    void accept() {
        System.out.print("Enter Employee ID: ");
        empId = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        phone = sc.nextLong();
        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
        sc.nextLine();
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Salary: " + salary);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int publications;

    @Override
    void accept() {
        super.accept();
        System.out.print("Enter Subject: ");
        subject = sc.nextLine();
        System.out.print("Enter Number of Publications: ");
        publications = sc.nextInt();
        sc.nextLine();
    }

    @Override
    void display() {
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Number of Publications: " + publications);
    }
}

class TechnicalStaff extends Employee {
    String skills;

    @Override
    void accept() {
        super.accept();
        System.out.print("Enter Technical Skills: ");
        skills = sc.nextLine();
    }

    @Override
    void display() {
        super.display();
        System.out.println("Technical Skills: " + skills);
    }
}

class AdministrativeStaff extends Employee {
    String department;
    String designation;

    @Override
    void accept() {
        super.accept();
        System.out.print("Enter Department: ");
        department = sc.nextLine();
        System.out.print("Enter Designation: ");
        designation = sc.nextLine();
    }

    @Override
    void display() {
        super.display();
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        System.out.println("----- Teaching Staff -----");
        TeachingStaff t = new TeachingStaff();
        t.accept();

        System.out.println("\n----- Technical Staff -----");
        TechnicalStaff tech = new TechnicalStaff();
        tech.accept();

        System.out.println("\n----- Administrative Staff -----");
        AdministrativeStaff admin = new AdministrativeStaff();
        admin.accept();

        System.out.println("\n========== TEACHING STAFF DETAILS ==========");
        t.display();

        System.out.println("\n========== TECHNICAL STAFF DETAILS ==========");
        tech.display();

        System.out.println("\n========== ADMINISTRATIVE STAFF DETAILS ==========");
        admin.display();
    }
}
