import java.util.ArrayList;
import java.util.Scanner;

public class Student extends User {

    private ArrayList<Order> orderHistory;


    public Student() {
        this.orderHistory = new ArrayList<>();
    }

    
    public Student(String id, String pin, String name, String email) {
        super(id, pin, name, email);
        this.orderHistory = new ArrayList<>();
    }

    public ArrayList<Order> getOrderHistory() {
        return orderHistory;
    }

    // ── Identity Verification ──

    @Override
    public boolean verifyIdentity() {
        return isValidStudentId(getId()) && isValidStudentEmail(getEmail());
    }

    
    private boolean isValidStudentId(String id) {
        if (id == null || id.length() != 8) {
            System.out.println("Student ID must be exactly 8 digits.");
            return false;
        }

        
        for (char c : id.toCharArray()) {
            if (!Character.isDigit(c)) {
                System.out.println("Student ID must contain only digits.");
                return false;
            }
        }


        String yearPart = id.substring(4);
        if (!yearPart.equals("2027") && !yearPart.equals("2028")
                && !yearPart.equals("2029") && !yearPart.equals("2030")) {
            System.out.println("Student ID must end with a valid year (2027-2030).");
            return false;
        }

        return true;
    }

    
    private boolean isValidStudentEmail(String email) {
        if (email == null || !email.endsWith("@ashesi.edu.gh")) {
            System.out.println("Email must end with @ashesi.edu.gh");
            return false;
        }

        String localPart = email.substring(0, email.indexOf("@"));
        String[] parts = localPart.split("\\.");

        if (parts.length != 2 || parts[0].isEmpty() || parts[1].isEmpty()) {
            System.out.println("Email must be in the format firstname.surname@ashesi.edu.gh");
            return false;
        }

        return true;
    }

    // ── Authentication ──

    public boolean authenticate(Scanner scanner) {
        System.out.print("Enter your Student ID: ");
        String inputId = scanner.nextLine().trim();

        if (!getId().equals(inputId)) {
            System.out.println("Invalid Student ID.");
            return false;
        }

        System.out.print("Enter your PIN: ");
        String inputPin = scanner.nextLine().trim();

        if (!getPin().equals(inputPin)) {
            System.out.println("Invalid PIN.");
            return false;
        }

        System.out.println("Welcome, " + getName() + "!");
        return true;
    }

    // ── Ordering ──

    
    public Order placeOrder(Eatery eatery, Scanner scanner) {
        // Show the menu so the student knows what's available
        eatery.showMenu();

        ArrayList<MenuItem> menuItems = eatery.getMenu().getMenuItem();
        if (menuItems == null || menuItems.isEmpty()) {
            System.out.println("This eatery has no menu items available.");
            return null;
        }

        System.out.print("Any special notes for your order? (press Enter to skip): ");
        String notes = scanner.nextLine().trim();
        if (notes.isEmpty()) {
            notes = "None";
        }

        // Create the order
        Order order = new Order(eatery, notes, this);

        boolean ordering = true;
        while (ordering) {
            System.out.print("\nEnter menu item number to add (or 0 to finalize order): ");
            int itemNumber;
            try {
                itemNumber = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            if (itemNumber == 0) {
                ordering = false;
                continue;
            }

            if (itemNumber < 0 || itemNumber > menuItems.size()) {
                System.out.println("Invalid item number. Please choose between 1 and " + menuItems.size() + ".");
                continue;
            }

            System.out.print("Enter quantity: ");
            int qty;
            try {
                qty = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid quantity.");
                continue;
            }

            if (qty <= 0) {
                System.out.println("Quantity must be at least 1.");
                continue;
            }

            // Add the item to the order
            order.addItem(itemNumber, qty);
            MenuItem addedItem = menuItems.get(itemNumber - 1);
            System.out.printf("Added %dx %s (GHS %.2f each) to your order.%n",
                    qty, addedItem.getName(), addedItem.getPrice());
        }

        // Finalize
        orderHistory.add(order);
        System.out.println("\n── Order Finalized ──");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Status:   " + order.getStatus());
        System.out.println("Eatery:   " + eatery.getName());
        System.out.println("Notes:    " + order.getNotes());

        return order;
    }

    /**
     * Cancels an existing order by its ID.
     */
    public boolean cancelOrder(String orderId) {
        return OrderProcessing.cancelOrder(orderId);
    }

    /**
     * Looks up an existing order by its ID.
     */
    public void checkOrderStatus(String orderId) {
        OrderProcessing.searchOrder(orderId);
    }

    @Override
    public String toString() {
        return "Student{id='" + getId() + "', name='" + getName() + "', email='" + getEmail() + "'}";
    }
}
