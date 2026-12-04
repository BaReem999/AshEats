import java.util.ArrayList;
import java.util.List;
 
public class Menu {
    private ArrayList<MenuItem> menuList;
 
    public Menu() {
        menuList = new ArrayList<>();
    }
 
    // Interactive version (asks for the details)
    public void addMenuItem(){
        System.out.print("Name of the menu: ");
        String name = Input.readLine();
        System.out.print("Input the price: ");
        double price = Input.readDouble();
        addMenuItem(name, price);
        System.out.println("Successful.");
    }
 
    // Non-interactive version (handy for setting up eateries in code)
    public void addMenuItem(String name, double price){
        if(price <= 0){
            System.out.println("Invalid price.");
            return;
        }
        menuList.add(new MenuItem(name, price));
        
    }
 
    public MenuItem getMenuItem(int num){
        return menuList.get(num);
    }
 
    public ArrayList<MenuItem> getEntireMenuList(){
        return menuList;
    }
 
    public void removeItem(String menuName){
        for(MenuItem m : menuList){
            if(m.getName().equals(menuName)){
                menuList.remove(m);
                return;
            }
        }
        System.out.println("Menu item not found.");
    }
 
    public void showMenu(){
        if(menuList.isEmpty()){
            System.out.println("The menu is empty.");
            return;
        }
        for(int i = 0; i<menuList.size(); i++){
            MenuItem m = menuList.get(i);
            String tag = m.isActive() ? "" : "  (unavailable)";
            System.out.println((i+1) + ".   " + m.getName() + " - GHS " + String.format("%.2f", m.getPrice()) + tag);
        }
    }
 
    public void addMenuItems(List<MenuItem> items) {
        if (items == null) {
            System.out.println("Menu items cannot be null.");
            return;
        }
        for (MenuItem item : items) {
            if (item == null) {
                System.out.println("Invalid menu item.");
                continue;
            }
            addMenuItem(item.getName(), item.getPrice());
        }
    }
}
 
 
class MenuItem {
 
    private double price;
    private String name;
    private boolean active = true;
 
    public double getPrice() {
        return price;
    }
 
    public String getName() {
        return name;
    }
 
    public boolean isActive() {
        return active;
    }
 
    public void setActive(boolean active) {
        this.active = active;
    }
 
    public void setPrice(double price){
        if(price <= 0){
            System.out.println("Invalid price.");
            return;
        }
        this.price = price;
    }
    
    public MenuItem(String name, double price){
        this.name = name;
        this.price = price;
    }
}


class mainLife{
    public static void main(String[] args){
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

        Eatery eatery = new Eatery("Hallmark", "0285938372");
        eatery.getMenu().addMenuItems(food);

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

        eatery.getDrinkMenu().addMenuItems(drinks);
    }
}
