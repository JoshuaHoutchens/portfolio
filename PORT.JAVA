import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// --- HOME CLASS ---
class Home {
    private int square_feet;
    private String address;
    private String city;
    private String state;
    private String county;
    private int zip_code;
    private String model_name;
    private String sale_status;

    // Constructor with parameters
    public Home(int square_feet, String address, String city, String state, String county, int zip_code, String model_name, String sale_status) {
        try {
            this.square_feet = square_feet;
            this.address = address;
            this.city = city;
            this.state = state;
            this.county = county;
            this.zip_code = zip_code;
            this.model_name = model_name;
            this.sale_status = sale_status;
        } catch (Exception e) {
            System.out.println("Error initializing home: " + e.getMessage());
        }
    }

    // Clear variables (requested for removal process)
    public String clearHomeData() {
        try {
            this.square_feet = 0;
            this.address = "";
            this.city = "";
            this.state = "";
            this.county = "";
            this.zip_code = 0;
            this.model_name = "";
            this.sale_status = "";
            return "Success: Home attributes cleared.";
        } catch (Exception e) {
            return "Failure: Could not clear variables - " + e.getMessage();
        }
    }

    // Update status method
    public String updateStatus(String newStatus) {
        try {
            this.sale_status = newStatus;
            return "Success: Sale status updated to " + newStatus + ".";
        } catch (Exception e) {
            return "Failure: Could not update status - " + e.getMessage();
        }
    }

    // Formatted details for listing
    public String getHomeDetails() {
        try {
            return String.format("Model: %s | Address: %s, %s, %s, %s %d | SqFt: %d | Status: %s", 
                                 model_name, address, city, state, county, zip_code, square_feet, sale_status);
        } catch (Exception e) {
            return "Failure: Could not retrieve details.";
        }
    }

    // Getters for RemoveHome comparison
    public String getModelName() { return model_name; }
    public String getAddress() { return address; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getCounty() { return county; }
    public int getZipCode() { return zip_code; }
}

// --- MAIN CLASS ---
public class HomeInventory {
    private static ArrayList<Home> inventory = new ArrayList<>();

    // Add home method
    public static String addHome(Home home) {
        try {
            inventory.add(home);
            return "Success: New home added to inventory.";
        } catch (Exception e) {
            return "Failure: Could not add home - " + e.getMessage();
        }
    }

    // Specific RemoveHome method signature
    public static String RemoveHome(String homeConstructionModel, String address, String city, String state, String County, int zipCode) {
        try {
            for (int i = 0; i < inventory.size(); i++) {
                Home h = inventory.get(i);
                if (h.getModelName().equalsIgnoreCase(homeConstructionModel) &&
                    h.getAddress().equalsIgnoreCase(address) &&
                    h.getCity().equalsIgnoreCase(city) &&
                    h.getState().equalsIgnoreCase(state) &&
                    h.getCounty().equalsIgnoreCase(County) &&
                    h.getZipCode() == zipCode) {
                    
                    String clearMsg = h.clearHomeData();
                    inventory.remove(i);
                    return clearMsg + " Home removed from list.";
                }
            }
            return "Failure: Home not found in inventory.";
        } catch (Exception e) {
            return "Failure in RemoveHome: " + e.getMessage();
        }
    }

    // Method to list all inventory values
    public static void listValues() {
        try {
            System.out.println("\n--- Current Home Inventory ---");
            if (inventory.isEmpty()) {
                System.out.println("Inventory is currently empty.");
            } else {
                for (Home h : inventory) {
                    System.out.println(h.getHomeDetails());
                }
            }
        } catch (Exception e) {
            System.out.println("Failure: Could not list inventory - " + e.getMessage());
        }
    }

    // Method to print to file
    public static void printToFile(String path) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {
            for (Home h : inventory) {
                writer.println(h.getHomeDetails());
            }
            System.out.println("Success: Information printed to " + path);
        } catch (IOException e) {
            System.out.println("Failure: Could not write to file - " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 1. Initial call with parameterized constructor
            Home h1 = new Home(2400, "123 Aspen Way", "Denver", "CO", "Denver", 80201, "The Pine", "available");
            addHome(h1);

            // 2. List values
            listValues();

            // 3. Remove home and print return value
            System.out.println("\nRemoving Home...");
            String removeMsg = RemoveHome("The Pine", "123 Aspen Way", "Denver", "CO", "Denver", 80201);
            System.out.println(removeMsg);

            // 4. Add new home and print return value
            Home h2 = new Home(3100, "456 Oak Dr", "Austin", "TX", "Travis", 73301, "The Sequoia", "under contract");
            System.out.println(addHome(h2));

            // 5. List new home information
            listValues();

            // 6. Update status and print return value
            System.out.println("\nUpdating Status...");
            System.out.println(h2.updateStatus("sold"));

            // 7. List information again
            listValues();

            // 8. File prompt
            System.out.print("\nDo you want to print the information to a file? (Y/N): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("Y")) {
                printToFile("C:\\Temp\\Home.txt");
            } else {
                System.out.println("A file will not be printed.");
            }

        } catch (Exception e) {
            System.out.println("A critical error occurred: " + e.getMessage());
        }
    }
}
