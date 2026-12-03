import java.util.Scanner;

// Abstract Class
abstract class Solid {
    protected double radius;
    protected double height;

    // Constructor
    Solid(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Abstract Methods
    abstract void calculateSurfaceArea();
    abstract void calculateVolume();
}

// Cylinder Class
class Cylinder extends Solid {
    Cylinder(double radius, double height) {
        super(radius, height);
    }

    @Override
    void calculateSurfaceArea() {
        double sa = 2 * Math.PI * radius * (radius + height);
        System.out.printf("Surface Area of Cylinder = %.2f sq.units\n", sa);
    }

    @Override
    void calculateVolume() {
        double volume = Math.PI * radius * radius * height;
        System.out.printf("Volume of Cylinder = %.2f cubic units\n", volume);
    }
}

// Cone Class
class Cone extends Solid {
    Cone(double radius, double height) {
        super(radius, height);
    }

    @Override
    void calculateSurfaceArea() {
        double slant = Math.sqrt(radius * radius + height * height);
        double sa = Math.PI * radius * (radius + slant);
        System.out.printf("Surface Area of Cone = %.2f sq.units\n", sa);
    }

    @Override
    void calculateVolume() {
        double volume = (Math.PI * radius * radius * height) / 3;
        System.out.printf("Volume of Cone = %.2f cubic units\n", volume);
    }
}

// Sphere Class
class Sphere extends Solid {
    Sphere(double radius) {
        super(radius, 0);
    }

    @Override
    void calculateSurfaceArea() {
        double sa = 4 * Math.PI * radius * radius;
        System.out.printf("Surface Area of Sphere = %.2f sq.units\n", sa);
    }

    @Override
    void calculateVolume() {
        double volume = (4.0 / 3) * Math.PI * radius * radius * radius;
        System.out.printf("Volume of Sphere = %.2f cubic units\n", volume);
    }
}

// Main Class
public class WaterStorageSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Solid solid; // Runtime Polymorphism

        System.out.println("SMART WATER STORAGE MANAGEMENT SYSTEM");
        System.out.println("-------------------------------------");
        System.out.println("1. Cylindrical Tank");
        System.out.println("2. Conical Tank");
        System.out.println("3. Spherical Tank");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter Radius: ");
                double r1 = sc.nextDouble();
                System.out.print("Enter Height: ");
                double h1 = sc.nextDouble();
                solid = new Cylinder(r1, h1);
                break;

            case 2:
                System.out.print("Enter Radius: ");
                double r2 = sc.nextDouble();
                System.out.print("Enter Height: ");
                double h2 = sc.nextDouble();
                solid = new Cone(r2, h2);
                break;

            case 3:
                System.out.print("Enter Radius: ");
                double r3 = sc.nextDouble();
                solid = new Sphere(r3);
                break;

            default:
                System.out.println("Invalid Choice");
                sc.close();
                return;
        }

        System.out.println("\n------ ESTIMATION REPORT ------");
        solid.calculateSurfaceArea();
        solid.calculateVolume();
        sc.close();
    }
}
