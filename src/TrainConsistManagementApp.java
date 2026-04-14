import java.util.LinkedList;
import java.util.List;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<String> bogies = new LinkedList<>();
        bogies.add("Engine");
        bogies.add("Sleeper");
        bogies.add("AC");
        bogies.add("Cargo");
        bogies.add("Guard");

        bogies.add(2, "Pantry Car");
        bogies.remove(0);
        bogies.remove(bogies.size() - 1);

        System.out.println("Final ordered bogies: " + bogies);
    }
}
