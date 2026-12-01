import java.util.ArrayList;
 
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
    }
 
    // Non-interactive version (handy for setting up eateries in code)
    public void addMenuItem(String name, double price){
        if(price <= 0){
            System.out.println("Invalid price.");
            return;
        }
        menuList.add(new MenuItem(name, price));
        System.out.println("Successful.");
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
 