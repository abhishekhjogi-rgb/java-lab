class VitalSignsMonitor extends Thread {
    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Checking Heart Rate...");
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Vital Signs Monitor stopped.");
        }
    }
}

class MedicineReminder extends Thread {
    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Time to Administer Medicine");
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.out.println("Medicine Reminder stopped.");
        }
    }
}

class EmergencyAlertSystem extends Thread {
    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Monitoring Emergency Status");
                Thread.sleep(3000);
            }
        } catch (InterruptedException e) {
            System.out.println("Emergency Alert System stopped.");
        }
    }
}

public class PatientMonitoringDemo {
    public static void main(String[] args) {
        VitalSignsMonitor vitalSigns = new VitalSignsMonitor();
        MedicineReminder medicineReminder = new MedicineReminder();
        EmergencyAlertSystem emergencyAlert = new EmergencyAlertSystem();

        vitalSigns.start();
        medicineReminder.start();
        emergencyAlert.start();

        // Let the monitoring services run for 10 seconds before stopping
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        vitalSigns.interrupt();
        medicineReminder.interrupt();
        emergencyAlert.interrupt();
    }
}
