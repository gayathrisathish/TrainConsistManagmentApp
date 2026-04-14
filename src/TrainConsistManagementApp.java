import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<Bogie> validBogies = new ArrayList<>();

        try {
            validBogies.add(new Bogie("Sleeper", 72));
            validBogies.add(new Bogie("AC Chair", 60));
            validBogies.add(new Bogie("First Class", 48));
            System.out.println("Valid bogies created successfully: " + validBogies);
        } catch (InvalidCapacityException e) {
            System.out.println("Unexpected error while creating valid bogies: " + e.getMessage());
        }

        try {
            Bogie invalidBogie = new Bogie("Cargo", 0);
            System.out.println("Created: " + invalidBogie);
        } catch (InvalidCapacityException e) {
            System.out.println("Validation failed: " + e.getMessage());
        }
    }
}
