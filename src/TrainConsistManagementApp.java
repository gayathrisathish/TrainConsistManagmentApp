public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- UC18: Linear Search for Bogie ID ---");

        String[] bogieIds = {"BG-101", "BG-205", "BG-310", "BG-412", "BG-509"};
        String searchKey = "BG-310";

        int foundIndex = linearSearch(bogieIds, searchKey);

        if (foundIndex != -1) {
            System.out.println("Bogie ID " + searchKey + " found at index " + foundIndex + ".");
        } else {
            System.out.println("Bogie ID " + searchKey + " not found.");
        }
    }

    private static int linearSearch(String[] bogieIds, String searchKey) {
        for (int i = 0; i < bogieIds.length; i++) {
            if (bogieIds[i].equals(searchKey)) {
                return i; // Early termination when match is found.
            }
        }
        return -1;
    }
}
