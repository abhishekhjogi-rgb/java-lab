import java.util.Scanner;

abstract class WaterTank {
    abstract double surfaceArea();
    abstract double volume();
}

class CylindricalTank extends WaterTank {
    double radius, height;

    CylindricalTank(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    double surfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    @Override
    double volume() {
        return Math.PI * radius * radius * height;
    }
}

class ConicalTank extends WaterTank {
    double radius, height;

    ConicalTank(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    double surfaceArea() {
        double slantHeight = Math.sqrt((radius * radius) + (height * height));
        return Math.PI * radius * (radius + slantHeight);
    }

    @Override
    double volume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }
}

class SphericalTank extends WaterTank {
    double radius;

    SphericalTank(double radius) {
        this.radius = radius;
    }

    @Override
    double surfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    @Override
    double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }
}

public class WaterStorageDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        WaterTank tank = null;

        System.out.println("Select Tank Type:");
        System.out.println("1. Cylindrical Tank");
        System.out.println("2. Conical Tank");
        System.out.println("3. Spherical Tank");
        System.out.print("Enter choice (1-3): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter radius: ");
                double r1 = sc.nextDouble();
                System.out.print("Enter height: ");
                double h1 = sc.nextDouble();
                tank = new CylindricalTank(r1, h1);
                break;
            case 2:
                System.out.print("Enter radius: ");
                double r2 = sc.nextDouble();
                System.out.print("Enter height: ");
                double h2 = sc.nextDouble();
                tank = new ConicalTank(r2, h2);
                break;
            case 3:
                System.out.print("Enter radius: ");
                double r3 = sc.nextDouble();
                tank = new SphericalTank(r3);
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        System.out.printf("Surface Area: %.2f sq. units%n", tank.surfaceArea());
        System.out.printf("Volume      : %.2f cubic units%n", tank.volume());
        sc.close();
    }
}
