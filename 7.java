// Thread 1
class VitalMonitor extends Thread {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Checking Heart Rate...");
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

// Thread 2
class MedicineReminder extends Thread {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Time to Administer Medicine");
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

// Thread 3
class EmergencyAlert extends Thread {
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Monitoring Emergency Status");
                Thread.sleep(3000);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

// Main Class
public class HospitalMonitoringSystem {
    public static void main(String[] args) {
        VitalMonitor vm = new VitalMonitor();
        MedicineReminder mr = new MedicineReminder();
        EmergencyAlert ea = new EmergencyAlert();

        // Starting all threads
        vm.start();
        mr.start();
        ea.start();
    }
}
