import java.util.ArrayList;
import java.util.Scanner;

public class Student extends User {

    private double mealPlanBalance = 100;

    public void resetBalance(){
        mealPlanBalance = 100;
    }

    public void subtractFromBalance(double amt){
        this.mealPlanBalance -= amt;
    }
    public void addToBalance(double amt){
        this.mealPlanBalance += amt;
    }

    public double getBalance(){
        return mealPlanBalance;
    }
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

    // Shows the menu, asks for notes, then hands over to Order.placeOrder,
    // which handles the cart, payment and adding to orderHistory.
    public Order placeOrder(Eatery eatery, Scanner scanner) {
        if (eatery.getMenu().getEntireMenuList().isEmpty()) {
            System.out.println("This eatery has no menu items available.");
            return null;
        }

        // Show the menu so the student knows what's available
        eatery.showMenu();

        System.out.print("Any special notes for your order? (press Enter to skip): ");
        String notes = scanner.nextLine().trim();
        if (notes.isEmpty()) {
            notes = "None";
        }

        Order order = Order.placeOrder(this, eatery, notes);
        if (order == null) {
            return null;   // cancelled or never paid for
        }

        System.out.println("\n── Order Finalized ──");
        System.out.println("Order ID: " + order.getId());
        System.out.println("Status:   " + order.getStatus());
        System.out.println("Eatery:   " + eatery.getName());
        System.out.println("Notes:    " + order.getNotes());

        return order;
    }

    
    public boolean cancelOrder(String orderId) {
        for (Order o : orderHistory) {
            if (o.getId().equals(orderId)) {
                return o.cancel();
            }
        }
        System.out.println("Order not found in your history.");
        return false;
    }

    
    public void checkOrderStatus(String orderId) {
        OrderProcessing.searchOrder(orderId);
    }

    public Order chooseEateryAndPlaceOrder(Scanner scanner) {
        ArrayList<Eatery> eateries = Eatery.EATERIES_LIST;

        if (eateries.isEmpty()) {
            System.out.println("No eateries are available.");
            return null;
        }

        while (true) {
            System.out.println("\nChoose an eatery:");
            for (int i = 0; i < eateries.size(); i++) {
                System.out.println((i + 1) + ". " + eateries.get(i).getName());
            }
            System.out.println("0. Cancel");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from the list.");
                continue;
            }

            if (choice == 0) {
                return null;
            }
            if (choice < 1 || choice > eateries.size()) {
                System.out.println("That eatery number isn't on the list.");
                continue;
            }

            return placeOrder(eateries.get(choice - 1), scanner);
        }
    }

    @Override
    public String toString() {
        return "Student{id='" + getId() + "', name='" + getName() + "', email='" + getEmail() + "'}";
    }
}
