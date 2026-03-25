import java.util.ArrayList;
import java.util.List;

// Bogie class
class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class trainconsistmanagementapp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create list of bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 54));
        bogies.add(new Bogie("First Class", 24));

        // Calculate total seating capacity using Stream
        int totalCapacity = bogies.stream()
                .map(b -> b.capacity)       // Extract capacity
                .reduce(0, Integer::sum);   // Aggregate (sum)

        // Display total capacity
        System.out.println("\nTotal Seating Capacity: " + totalCapacity);

        // Program continues...
    }
}