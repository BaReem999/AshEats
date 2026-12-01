import java.util.concurrent.atomic.AtomicInteger;
import java.util.ArrayList;

public class Order{

    private String orderId;
    private Status status = Status.PENDING_PAYMENT;
    private Eatery eatery;
    private Payment payment;
    private String pre;
    private Student student;
    private String notes = "None";
    private ArrayList<OrderItem> cartList;
    static ArrayList<Order> orderList = new ArrayList<>(); 
    private static final AtomicInteger idCounter = new AtomicInteger(0);

    public enum Status{PENDING_PAYMENT, PAID, ACCEPTED, PREPARING, READY, PICKED_UP, CANCELLED}


    private void setPre(Eatery eatery){
        String pre = switch(eatery.getName().trim().toLowerCase()){
            case "akorno" -> "AK";
            case "hallmark" -> "HA";
            case "munchies" -> "MU";
            case "the grill" -> "TG";
            case "perkish" -> "PE";
            case "king kelewele" -> "KK";
            case "eat healthy" -> "EH";
            case "high five" -> "HF";
            case "cassa bella" -> "CB";
            default -> "ORD";
        };
        this.pre = pre;
    }

    public Order(){}

    public Order(Student student, Eatery eatery){
        this.student = student;
        this.eatery = eatery;
        this.cartList = new ArrayList<>();
        this.setPre(eatery);
        this.orderId = pre + String.format("%03d", idCounter.incrementAndGet());
        orderList.add(this);
        
    }

    public String getId() {
        return orderId;
    }
    // Alias, because OrderProcessing (and maybe other files) call getOrderId()
    public String getOrderId() {
        return orderId;
    }
    public Student getStudent() {
        return student;
    }
    public Eatery getEatery() {
        return eatery;
    }
    public Status getStatus(){
        return status;
    }
    public Payment getPayment() {
        return payment;
    }
    public ArrayList<OrderItem> getCart(){
        return cartList;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setStatus(Status newStatus) {
        if (!isValidTransition(status, newStatus)) {
            throw new IllegalStateException("Cannot change order from " + status + " to " + newStatus);
        }
        this.status = newStatus;
    }

    private boolean isValidTransition(Status from, Status to) {
        switch (from) {
            case PENDING_PAYMENT: 
                return to == Status.PAID || to == Status.CANCELLED;
            case PAID:            
                return to == Status.ACCEPTED || to == Status.CANCELLED;
            case ACCEPTED:        
                return to == Status.PREPARING || to == Status.CANCELLED;
            case PREPARING:       
                return to == Status.READY;
            case READY:           
                return to == Status.PICKED_UP;
            default:              
                return false;   // PICKED_UP and CANCELLED are final
        }
    }

    public void setPayment(Payment payment){
        this.payment = payment;
    }


    public double calculateTotal(){
        double sum = 0;
        for(OrderItem oI : cartList){
            sum += oI.getSubtotal();
        }
        return sum;
    }
    // Alias, because OrderProcessing calls getTotal()
    public double getTotal(){
        return calculateTotal();
    }

    // An order that was never paid for: mark it cancelled and forget it
    private void discard(){
        setStatus(Status.CANCELLED);
        orderList.remove(this);
    }

    // Old signature kept so existing calls still work
    public static boolean placeOrder(Student s, Eatery eat) {
        return placeOrder(s, eat, "None") != null;
    }

    // Returns the placed Order, or null if nothing was placed
    public static Order placeOrder(Student s, Eatery eat, String notes) {
        if (s == null) {
            System.out.println("Student is not logged in.");
            return null;
        }
        if (eat.getMenu().getEntireMenuList().isEmpty()) {
            System.out.println("This eatery has no menu items yet.");
            return null;
        }

        Order o = new Order(s, eat);
        o.setNotes(notes);
        System.out.println("What do you want to order today?\nPress '0' when you are done.");
        while (o.addToCart() != 0) { }

        if (o.getCart().isEmpty()) {
            System.out.println("Cart is empty. Order cancelled.");
            o.discard();
            return null;
        }
        o.printOrder();

        while (true) {
            PaymentMethod method = choosePaymentMethod(s);
            if (method == null) {
                o.discard();
                System.out.println("Order cancelled.");
                return null;
            }

            Payment payment = new Payment(o, method);   // new Payment per attempt
            if (payment.process()) {                    // process() also sets the order to PAID
                o.setPayment(payment);
                eat.addOrder(o);
                OrderProcessing.addOrder(o);
                s.getOrderHistory().add(o);
                System.out.println("Order " + o.getId() + " sent to " + eat.getName());
                return o;
            }
            System.out.println("Payment failed. Try another method, or choose 0 to cancel.");
        }
    }

    private static PaymentMethod choosePaymentMethod(Student s) {
        while (true) {
            System.out.print("\nChoose payment method\n1. Mobile money\n2. Cash on delivery\n3. Student meal plan\n0. Cancel\nChoose (numbers only): ");
            int num = Input.readInt();
            switch (num) {
                case 0:
                    return null;
                case 1:
                    System.out.print("Phone Number: ");
                    String phone = Input.readLine();
                    System.out.print("Network: ");
                    String network = Input.readLine();
                    return new MobileMoney(phone, network);
                case 2:
                    System.out.println("You selected cash on delivery.");
                    return new CashOnDeliveryPayment();
                case 3:
                    System.out.print("Enter your PIN: ");
                    String pin = s.getPin();
                    if (pin == null || !pin.equals(Input.readLine())) {
                        System.out.println("Invalid PIN.");
                        break;   // back to the payment menu
                    }
                    System.out.println("Meal plan balance: GHS " + String.format("%.2f", s.getBalance()));
                    return new MealPlan(s);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }


    public void printOrder(){
        System.out.println("===== " + eatery.getName() + " =====");
        System.out.println("Order ID: " + orderId);
        System.out.println("Student Name: " + student.getName() + "  ID: " + student.getId());
        
        for(OrderItem oI : cartList){
            System.out.println(oI.getItem().getName() + "     Quantity - " + oI.getQuantity() + "       Price: GHS " + String.format("%.2f", oI.getSubtotal()));
        }
        if(!notes.equals("None")){
            System.out.println("Notes: " + notes);
        }
        
        System.out.println("Grand Total:    GHS " + String.format("%.2f", calculateTotal()));
    }

    public void printPayment(){
        if(payment == null){
            System.out.println("No payment yet.");
            return;
        }
        System.out.println("=== PAYMENT ===");
        System.out.println("ID: " + payment.getId());
        System.out.println("Amount: GHS " + String.format("%.2f", payment.getAmount()));
        System.out.println("Status: " + payment.getStatus());
        System.out.println("Method: " + payment.getMethod().getName());
    }

    public int addToCart(){
        System.out.print("Enter menu item (Numbers only, the number you see on the menu.): ");
        int num = Input.readInt();
        if(num == 0){
            return 0;
        }
        ArrayList<MenuItem> items = eatery.getMenu().getEntireMenuList();
        if(num < 0 || num > items.size()){
            System.out.println("Invalid menu number.");
            return 1;
        }
        MenuItem item = items.get(num - 1);
        if(!item.isActive()){
            System.out.println("Sorry, " + item.getName() + " is unavailable right now.");
            return 1;
        }

        System.out.print("Quantity: ");
        int qty = Input.readInt();
        if(qty <= 0){
            System.out.println("Quantity must be at least 1.");
            return 1;
        }

        cartList.add(new OrderItem(item, qty));
        System.out.println("Added.");
        return 1;
    }

    public boolean cancel() {
        if (status == Status.PENDING_PAYMENT) {
            setStatus(Status.CANCELLED);
            return true;
        }
        if (status == Status.PAID || status == Status.ACCEPTED) {
            if (payment != null) {
                payment.refund();
            }
            setStatus(Status.CANCELLED);
            return true;
        }
        System.out.println("Too late to cancel this order.");
        return false;
    }

    
}





class OrderItem {
    private final MenuItem item;
    private final int quantity;
    private String notes;

    public OrderItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem getItem() { return item; }
    public int getQuantity() { return quantity; }
    public double getSubtotal() { return item.getPrice() * quantity; }
}






class OrderProcessing extends Order{
    static ArrayList<Order> akornoOrders = new ArrayList<>();
    static ArrayList<Order> hallmarkOrders = new ArrayList<>();
    static ArrayList<Order> munchiesOrders = new ArrayList<>();
    static ArrayList<Order> grillOrders = new ArrayList<>();
    static ArrayList<Order> perkishOrders = new ArrayList<>();
    static ArrayList<Order> kingKeleweleOrders = new ArrayList<>();
    static ArrayList<Order> eatHealthyOrders = new ArrayList<>();
    static ArrayList<Order> highFiveOrders = new ArrayList<>();
    static ArrayList<Order> cassaBellaOrders = new ArrayList<>();

    public static void addOrder(Order order){
        switch(order.getEatery().getName().trim().toLowerCase()){
            case "akorno" -> akornoOrders.add(order);
            case "hallmark" -> hallmarkOrders.add(order);
            case "munchies" -> munchiesOrders.add(order);
            case "the grill" -> grillOrders.add(order);
            case "perkish" -> perkishOrders.add(order);
            case "king kelewele" -> kingKeleweleOrders.add(order);
            case "eat healthy" -> eatHealthyOrders.add(order);
            case "high five" -> highFiveOrders.add(order);
            case "cassa bella" -> cassaBellaOrders.add(order);
        }
    }

    private static void separateOrdersByEatery(){
        for(Order order : orderList){
            addOrder(order);
        }
    }

    public static ArrayList<Order> getOrdersByEatery(Eatery eatery){
        return switch(eatery.getName().trim().toLowerCase()){
            case "akorno" -> akornoOrders;
            case "hallmark" -> hallmarkOrders;
            case "munchies" -> munchiesOrders;
            case "the grill" -> grillOrders;
            case "perkish" -> perkishOrders;
            case "king kelewele" -> kingKeleweleOrders;
            case "eat healthy" -> eatHealthyOrders;
            case "high five" -> highFiveOrders;
            case "cassa bella" -> cassaBellaOrders;
            default -> new ArrayList<>();
        };
    }

    public static void removeOrder(Order order){
        switch(order.getEatery().getName().trim().toLowerCase()){
            case "akorno" -> akornoOrders.remove(order);
            case "hallmark" -> hallmarkOrders.remove(order);
            case "munchies" -> munchiesOrders.remove(order);
            case "the grill" -> grillOrders.remove(order);
            case "perkish" -> perkishOrders.remove(order);
            case "king kelewele" -> kingKeleweleOrders.remove(order);
            case "eat healthy" -> eatHealthyOrders.remove(order);
            case "high five" -> highFiveOrders.remove(order);
            case "cassa bella" -> cassaBellaOrders.remove(order);
        }
    }

    public static void deleteOrder(String orderId){
        for(Order order : orderList){
            if(order.getOrderId().equals(orderId)){
                removeOrder(order);
                orderList.remove(order);
                System.out.println("Order " + orderId + " has been deleted.");
                return;
            }
        }
        System.out.println("Order " + orderId + " not found.");
    }

    // Now static, and uses Order.cancel() so refunds and the status rules are respected
    public static boolean cancelOrder(String orderId){
        for(Order order : orderList){
            if(order.getOrderId().equals(orderId)){
                if(order.cancel()){
                    removeOrder(order);
                    System.out.println("Order " + orderId + " has been cancelled.");
                    return true;
                }
                return false;
            }
        }
        System.out.println("Order " + orderId + " not found.");
        return false;
    }

    // Now static, and catches invalid status changes instead of crashing
    public static boolean updateStatus(String id, Order.Status newStatus){
        for(Order order : orderList){
            if(order.getOrderId().equals(id)){
                try{
                    order.setStatus(newStatus);
                } catch(IllegalStateException e){
                    System.out.println(e.getMessage());
                    return false;
                }
                System.out.println("Order " + id + " status updated to " + newStatus);
                return true;
            }
        }
        return false;
    }

    public static void searchOrder(String orderId){
        for(Order order : orderList){
            if(order.getOrderId().equals(orderId)){
                System.out.println("Order found: " + order.getOrderId() + ",\nStatus: " + order.getStatus() + ",\nTotal: GHS " + String.format("%.2f", order.getTotal()) + ",\nEatery: " + order.getEatery().getName() + ",\nNotes: " + order.getNotes());
                return;
            }
        }
        System.out.println("Order " + orderId + " not found.");
    }

}
