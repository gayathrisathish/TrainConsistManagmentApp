import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("\n--- Safety Compliance Check for Goods Bogies ---");
        
        // Test case 1: Compliant bogies
        System.out.println("\nTest Case 1: Fully Compliant Goods Bogies");
        List<GoodsBogie> compliantBogies = new ArrayList<>();
        compliantBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        compliantBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        compliantBogies.add(new GoodsBogie("Boxcar", "Grain"));
        compliantBogies.add(new GoodsBogie("Flatbed", "Steel"));
        
        displayBogies(compliantBogies);
        boolean isCompliant1 = validateSafety(compliantBogies);
        System.out.println("Safety Status: " + (isCompliant1 ? "COMPLIANT ✓" : "NON-COMPLIANT ✗"));
        
        // Test case 2: Non-compliant bogies
        System.out.println("\nTest Case 2: Non-Compliant Goods Bogies");
        List<GoodsBogie> nonCompliantBogies = new ArrayList<>();
        nonCompliantBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        nonCompliantBogies.add(new GoodsBogie("Cylindrical", "Grain"));
        nonCompliantBogies.add(new GoodsBogie("Boxcar", "Chemicals"));
        
        displayBogies(nonCompliantBogies);
        boolean isCompliant2 = validateSafety(nonCompliantBogies);
        System.out.println("Safety Status: " + (isCompliant2 ? "COMPLIANT ✓" : "NON-COMPLIANT ✗"));
    }
    
    private static void displayBogies(List<GoodsBogie> bogies) {
        bogies.forEach(b -> System.out.println("  " + b));
    }
    
    private static boolean validateSafety(List<GoodsBogie> bogies) {
        return bogies.stream()
            .allMatch(bogie -> {
                if ("Cylindrical".equals(bogie.getType())) {
                    return "Petroleum".equals(bogie.getCargo());
                }
                return true;
            });
    }
}

