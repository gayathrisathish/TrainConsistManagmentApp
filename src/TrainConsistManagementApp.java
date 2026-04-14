import java.util.Arrays;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- UC17: Sort Bogie Names with Arrays.sort() ---");

        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "Cargo", "Guard"};

        Arrays.sort(bogieNames);

        System.out.println("Sorted bogie names: " + Arrays.toString(bogieNames));
    }
}
