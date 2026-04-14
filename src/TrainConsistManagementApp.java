public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("\n--- Train ID Validation ---");
        System.out.println("Pattern: " + TrainValidator.getTrainIdPattern());
        
        String[] trainIds = {"TRN-1234", "TRN-5678", "TRN-123", "XYZ-1234", "TRN-ABCD"};
        for (String trainId : trainIds) {
            boolean isValid = TrainValidator.validateTrainId(trainId);
            System.out.println("  " + trainId + " -> " + (isValid ? "VALID" : "INVALID"));
        }
        
        System.out.println("\n--- Cargo Code Validation ---");
        System.out.println("Pattern: " + TrainValidator.getCargoCodePattern());
        
        String[] cargoCodes = {"PET-AB", "PET-XY", "PET-AB1", "PET-ab", "ABC-XY", "PET-A"};
        for (String cargoCode : cargoCodes) {
            boolean isValid = TrainValidator.validateCargoCode(cargoCode);
            System.out.println("  " + cargoCode + " -> " + (isValid ? "VALID" : "INVALID"));
        }
    }
}

