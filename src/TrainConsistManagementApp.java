import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 60));
        bogies.add(new Bogie("First Class", 48));
        bogies.add(new Bogie("Guard", 30));

        System.out.println("\nBogies sorted by capacity:");
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity).reversed());
        for (Bogie bogie : bogies) {
            System.out.println("  " + bogie);
        }
    }
}
