import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 60));
        bogies.add(new Bogie("First Class", 48));
        bogies.add(new Bogie("Guard", 30));
        bogies.add(new Bogie("Dining", 40));

        System.out.println("\nBogies sorted by capacity:");
        bogies.sort(Comparator.comparingInt(Bogie::getCapacity).reversed());
        for (Bogie bogie : bogies) {
            System.out.println("  " + bogie);
        }

        System.out.println("\nFiltered bogies with capacity > 50:");
        List<Bogie> filteredBogies = bogies.stream()
            .filter(b -> b.getCapacity() > 50)
            .collect(Collectors.toList());
        for (Bogie bogie : filteredBogies) {
            System.out.println("  " + bogie);
        }
    }
}
