import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Menu extends Eatery{
    // static ArrayList<Menu> akornoMenu = new ArrayList<>();
    // static ArrayList<Menu> hallmarkMenu = new ArrayList<>();
    // static ArrayList<Menu> munchiesMenu = new ArrayList<>();
    // static ArrayList<Menu> perkishMenu = new ArrayList<>();
    // static ArrayList<Menu> theGrillMenu = new ArrayList<>();
    // static ArrayList<Menu> kingKeleweleMenu = new ArrayList<>();
    // static ArrayList<Menu> eatHealthyMenu = new ArrayList<>();
    // static ArrayList<Menu> highFiveMenu = new ArrayList<>();
    // static ArrayList<Menu> casaBellaMenu = new ArrayList<>();

    static HashMap<Integer, Menu> menuItems = new HashMap<>();
    private static final AtomicInteger menuCounter = new AtomicInteger(0);

    public Menu() {
    }

    private String menuId;
    private boolean active;
    // private String eatery;
    private String content;
    private double price;
    

    public String getMenuId() {
        return menuId;
    }


    public boolean isActive() {
        return active;
    }


    // public String getEatery() {
    //     return eatery;
    // }


    public String getContent() {
        return content;
    }


    public double getPrice() {
        return price;
    }


    public Menu(String menuId, boolean active, String content, double price) {
        this.menuId = menuId;
        this.active = active;
        // this.eatery = eatery;
        this.content = content;
        this.price = price;
        menuItems.put(menuCounter.incrementAndGet(), this);
    }

    
    
    
}

