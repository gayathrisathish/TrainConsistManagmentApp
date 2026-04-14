import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        Set<String> bogieIds = new HashSet<>();
        bogieIds.add("B1001");
        bogieIds.add("B1002");
        bogieIds.add("B1001");
        bogieIds.add("B1003");
        bogieIds.add("B1002");

        System.out.println("Unique bogie IDs: " + bogieIds);
    }
}
