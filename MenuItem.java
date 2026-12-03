public class MenuItem {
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
