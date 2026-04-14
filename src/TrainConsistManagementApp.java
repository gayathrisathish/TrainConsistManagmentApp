public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- UC15: Safe Cargo Assignment ---");

        CargoBogie rectangular = new CargoBogie("BG-101", "rectangular");
        CargoBogie cylindrical = new CargoBogie("BG-102", "cylindrical");

        try {
            rectangular.assignCargo("petroleum");
            System.out.println("Assigned cargo to rectangular bogie.");
        } catch (CargoSafetyException e) {
            System.out.println("Handled safety exception: " + e.getMessage());
        } finally {
            System.out.println("Final status after rectangular attempt: " + rectangular);
        }

        try {
            cylindrical.assignCargo("petroleum");
            System.out.println("Assigned cargo safely to cylindrical bogie.");
        } catch (CargoSafetyException e) {
            System.out.println("Handled safety exception: " + e.getMessage());
        } finally {
            System.out.println("Final status after cylindrical attempt: " + cylindrical);
        }

        System.out.println("Program continues after exception handling.");
    }
}
