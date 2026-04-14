public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("--- UC20: Exception Handling During Search ---");

        String[] bogieIds = {}; // Empty collection for defensive check demonstration.
        String searchKey = "BG-310";

        try {
            int index = searchWithValidation(bogieIds, searchKey);
            if (index != -1) {
                System.out.println("Bogie ID " + searchKey + " found at index " + index + ".");
            } else {
                System.out.println("Bogie ID " + searchKey + " not found.");
            }
        } catch (IllegalStateException e) {
            System.out.println("Search stopped: " + e.getMessage());
            return;
        }
    }

    private static int searchWithValidation(String[] bogieIds, String searchKey) {
        if (bogieIds == null || bogieIds.length == 0) {
            throw new IllegalStateException("Cannot perform search: bogie collection is empty.");
        }

        for (int i = 0; i < bogieIds.length; i++) {
            if (bogieIds[i].equals(searchKey)) {
                return i;
            }
        }

        return -1;
    }
}
