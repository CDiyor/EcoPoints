import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class EcoPointsRecyclingTracker {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, Household> households = new HashMap<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Eco-Points Recycling Tracker ===");
            System.out.println("1. Register Household");
            System.out.println("2. Log Recycling Event");
            System.out.println("3. Display Households");
            System.out.println("4. Display Household Recycling Events");
            System.out.println("5. Generate Reports");
            System.out.println("6. Save and Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

        }
    }

    // method to add an household to the HashMap
    private static void addHousehold() {
        System.out.println("What is the household ID?");
        String idInput = scanner.nextLine().trim();
        // check to see if the idInput is already used in another house
        if (households.containsKey(idInput)) {
            System.out.println("This id is already being used");
            return;
        }
        // prompt the user to enter a name for the household
        System.out.println("What is the name of this household?");
        String houseName = scanner.nextLine();
        // prompt the user to enter an adresse for the household
        System.out.println("What is the adresse?");
        String houseAdresse = scanner.nextLine();
        // creating an household object
        Household household = new Household(idInput, houseName, houseAdresse);
        // adding the household object to the hashmap
        households.put(idInput, household);

        System.out.println("Household registred succesfully on " + household.getJoiningDate());
    }

    // method to log recycling event to a house using its id
    private static void logRecyclingEvent() {
        // prompt the user to retrieve the ID
        System.out.println("Whats the id of the house?");
        String houseId = scanner.nextLine();
        Household chosenHousehold = households.get(houseId);
        if (chosenHousehold == null) {
            System.out.println("ID not found in any household");
            return;
        }

        // prompt for the type of material;
        System.out.println("Enter the type of material(metal/plastic/glass/paper");
        String materialType = scanner.nextLine();
        double weight = 0.0;
        // prompt for the weight of material thrown
        while (true) {
            try {
                System.out.println("Enter how much did u recycle in kg");
                weight = Double.parseDouble(scanner.nextLine());
                if (weight <= 0)
                    throw new IllegalArgumentException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid weight. Must be a positive number");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid weigth. Must be positive number");
            }

        }
        RecyclingEvent event = new RecyclingEvent(materialType, weight);
        chosenHousehold.addRecyclingEvent(event);

        System.out.println("Recycling event logged. Point earned: " + event.getEcoPoints());

    }

    // method to display all the household with their respective recycling events,
    // total weight recycled and eco points
    private static void displayAllHouseHold() {
        if (households.isEmpty()) {
            System.out.println("No household registred yet");
            return;
        }
        System.out.println("Registred household");
        for (Household i : households.values()) {
            System.out.println(i);
        }
    }

    // Method to generate reports with Household with highest total points and total
    // commmunity recycling weight
    private static void generateReports() {
        if (households.isEmpty()) {
            System.out.println("No household registred yet");
            return;
        }
        Household topHousehold = null;

        for (Household h : households.values()) {
            if (topHousehold == null || h.getTotalPoints() > topHousehold.getTotalPoints()) {
                topHousehold = h;
            }
        }
        System.out.println("the household with the most point: " + topHousehold.getName() + " with "
                + topHousehold.getTotalPoints());

        double weightRecycledTotal = 0.0;

        for (Household h : households.values()) {
            weightRecycledTotal += h.getTotalWeight();
        }
        System.out.println("The total weight of recycled materials in the community: " + weightRecycledTotal + " kg");
    }
}
