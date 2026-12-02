import java.util.ArrayList;
import java.util.List;

public class Eatery extends CentralEatsPlatform {

    private String name;
    private String phoneNo;
    private Menu menu;
    private Menu drinkMenu;
    private ArrayList<Order> orderList;
    public static final ArrayList<Eatery> EATERIES_LIST = new ArrayList<>();

    public Eatery() {
    }

    public Eatery(String name, String phoneNo) {
        this.name = name;
        this.phoneNo = phoneNo;
        this.menu = new Menu();
        this.drinkMenu = new Menu();
        this.orderList = new ArrayList<>();
        EATERIES_LIST.add(this);
    }

    public String getName() {
        return name;
    }
    public Menu getMenu(){
        return menu;
    }
    public String getPhoneNo() {
        return phoneNo;
    }

    public ArrayList<Order> getOrderList() {
        return orderList;
    }

    public Menu getDrinkMenu() {
        return drinkMenu;
    }

    // Used by Student.placeOrder and EateryStaff
    public void showMenu(){
        menu.showMenu();
    }

    public void showDrinkMenu() {
        drinkMenu.showMenu();
    }

    // Menu numbers start at 1 (as shown on the menu). Returns null if not found.
    public MenuItem getMenuItemByNumber(int number){
        if(number < 1 || number > menu.getEntireMenuList().size()){
            return null;
        }
        return menu.getMenuItem(number - 1);
    }

    protected void addOrder(Order o){
        if(o != null){
            orderList.add(o);
        }
    }

    protected void removeOrder(Order o){
        if(o != null){
            orderList.remove(o);
        }
    }


    public void showOrders() {
        if (orderList.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }
        for (Order o : orderList) {
            System.out.println(o.getId() + " - " + o.getStudent().getName() + " - GHS " + String.format("%.2f", o.calculateTotal()) + " - " + o.getStatus());
        }
    }

    public boolean updateOrderStatus(String orderId, Order.Status newStatus) {
        for (Order o : orderList) {
            if (o.getId().equals(orderId)) {
                // Cancelling goes through cancel() so the refund happens
                if (newStatus == Order.Status.CANCELLED) {
                    return o.cancel();
                }
                try {
                    o.setStatus(newStatus);
                    return true;
                } catch (IllegalStateException e) {
                    System.out.println(e.getMessage());
                    return false;
                }
            }
        }
        System.out.println("Order not found.");
        return false;
    }
    static {
        Eatery hallmark = new Eatery("Hallmark Cafe", "");

        List<MenuItem> food = new ArrayList<>();
        food.add(new MenuItem("Jollof Rice", 30.00));
        food.add(new MenuItem("Fried Rice", 30.00));
        food.add(new MenuItem("Chicken Wings", 30.00));
        food.add(new MenuItem("Potato Salad", 40.00));
        food.add(new MenuItem("Beef Burger", 30.00)); 
        food.add(new MenuItem("Chicken Burger", 30.00));
        food.add(new MenuItem("Chicken Sub", 30.00));
        food.add(new MenuItem("Chicken Sandwich", 30.00));
        food.add(new MenuItem("Tuna Sandwich", 30.00));
        food.add(new MenuItem("Egg Sandwich", 30.00));

        // Add the rest of the food items here
        hallmark.getMenu().addMenuItems(food);

        List<MenuItem> drinks = new ArrayList<>();
        drinks.add(new MenuItem("Water", 3.00));
        drinks.add(new MenuItem("Orange Juice", 12.00));
        drinks.add(new MenuItem("Coca-Cola", 10.00));
        drinks.add(new MenuItem("Fanta", 10.00));
        drinks.add(new MenuItem("Sprite", 10.00));
        drinks.add(new MenuItem("Ice tea", 15.00));
        drinks.add(new MenuItem("Mixed Berry Yogurt", 20.00));
        drinks.add(new MenuItem("Pineapple Yogurt", 20.00));
        drinks.add(new MenuItem("Iced Latter", 25.00));
        drinks.add(new MenuItem("Coffee", 20.00));
        drinks.add(new MenuItem("Hot Chocolate", 20.00));
        drinks.add(new MenuItem("Hot Tea", 15.00));
        drinks.add(new MenuItem("Banana Milkshake", 25.00));
        drinks.add(new MenuItem("Caramel Milkshake", 25.00));

        // Add the rest of the drinks here
        hallmark.getDrinkMenu().addMenuItems(drinks);
    }
}
