import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", "Passenger", 72));
        bogies.add(new Bogie("AC Chair", "Passenger", 60));
        bogies.add(new Bogie("First Class", "Passenger", 48));
        bogies.add(new Bogie("Guard", "Guard", 30));
        bogies.add(new Bogie("Dining", "Passenger", 40));
        bogies.add(new Bogie("Cargo", "Freight", 0));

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

        System.out.println("\nBogies grouped by type:");
        Map<String, List<Bogie>> groupedBogies = bogies.stream()
            .collect(Collectors.groupingBy(Bogie::getType));
        groupedBogies.forEach((type, bogieList) -> {
            System.out.println("  " + type + ":");
            bogieList.forEach(b -> System.out.println("    " + b));
        });

        System.out.println("\nTotal seating capacity:");
        int totalCapacity = bogies.stream()
            .map(Bogie::getCapacity)
            .reduce(0, Integer::sum);
        System.out.println("  Total seats: " + totalCapacity);
    }
}
