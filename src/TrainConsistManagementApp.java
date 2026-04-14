import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");
        System.out.println("\n--- Performance Comparison: Loops vs Streams ---");
        
        // Create a large collection of bogies for benchmarking
        List<Bogie> bogies = createBogies(100000);
        System.out.println("\nData set: " + bogies.size() + " bogies");
        System.out.println("Filter condition: capacity > 50");
        
        // Warm-up runs to stabilize JIT compilation
        filterWithLoop(bogies);
        filterWithStream(bogies);
        
        // Performance test: Loop-based filtering
        System.out.println("\n--- Loop-Based Filtering ---");
        long loopStartTime = System.nanoTime();
        List<Bogie> loopResult = filterWithLoop(bogies);
        long loopEndTime = System.nanoTime();
        long loopElapsedTime = loopEndTime - loopStartTime;
        System.out.println("Execution time: " + loopElapsedTime + " ns");
        System.out.println("Execution time: " + (loopElapsedTime / 1_000_000.0) + " ms");
        System.out.println("Filtered results: " + loopResult.size() + " bogies");
        
        // Performance test: Stream-based filtering
        System.out.println("\n--- Stream-Based Filtering ---");
        long streamStartTime = System.nanoTime();
        List<Bogie> streamResult = filterWithStream(bogies);
        long streamEndTime = System.nanoTime();
        long streamElapsedTime = streamEndTime - streamStartTime;
        System.out.println("Execution time: " + streamElapsedTime + " ns");
        System.out.println("Execution time: " + (streamElapsedTime / 1_000_000.0) + " ms");
        System.out.println("Filtered results: " + streamResult.size() + " bogies");
        
        // Performance comparison
        System.out.println("\n--- Performance Comparison ---");
        long difference = Math.abs(loopElapsedTime - streamElapsedTime);
        if (loopElapsedTime < streamElapsedTime) {
            double percentageFaster = ((streamElapsedTime - loopElapsedTime) * 100.0) / streamElapsedTime;
            System.out.println("Loops are " + String.format("%.2f", percentageFaster) + "% faster than streams");
        } else {
            double percentageFaster = ((loopElapsedTime - streamElapsedTime) * 100.0) / loopElapsedTime;
            System.out.println("Streams are " + String.format("%.2f", percentageFaster) + "% faster than loops");
        }
    }
    
    private static List<Bogie> createBogies(int count) {
        List<Bogie> bogies = new ArrayList<>();
        String[] types = {"Sleeper", "AC Chair", "First Class", "Guard", "Dining", "Cargo"};
        int[] capacities = {72, 60, 48, 30, 40, 0};
        
        for (int i = 0; i < count; i++) {
            int index = i % types.length;
            bogies.add(new Bogie(types[index] + "-" + i, capacities[index]));
        }
        return bogies;
    }
    
    private static List<Bogie> filterWithLoop(List<Bogie> bogies) {
        List<Bogie> result = new ArrayList<>();
        for (Bogie bogie : bogies) {
            if (bogie.getCapacity() > 50) {
                result.add(bogie);
            }
        }
        return result;
    }
    
    private static List<Bogie> filterWithStream(List<Bogie> bogies) {
        return bogies.stream()
            .filter(b -> b.getCapacity() > 50)
            .collect(Collectors.toList());
    }
}

