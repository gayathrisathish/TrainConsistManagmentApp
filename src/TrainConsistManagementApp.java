import java.util.Arrays;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- UC19: Binary Search for Bogie ID ---");

        String[] bogieIds = {"BG-412", "BG-101", "BG-509", "BG-205", "BG-310"};
        String searchKey = "BG-310";

        Arrays.sort(bogieIds);
        System.out.println("Sorted IDs: " + Arrays.toString(bogieIds));

        int foundIndex = binarySearch(bogieIds, searchKey);

        if (foundIndex != -1) {
            System.out.println("Bogie ID " + searchKey + " found at sorted index " + foundIndex + ".");
        } else {
            System.out.println("Bogie ID " + searchKey + " not found.");
        }
    }

    private static int binarySearch(String[] bogieIds, String searchKey) {
        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = bogieIds[mid].compareTo(searchKey);

            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }
}
