import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Menu extends Eatery {
    // This map keeps a simple record of all menu items created in the program.
    static HashMap<Integer, Menu> menuItems = new HashMap<>();
    private static final AtomicInteger menuCounter = new AtomicInteger(0);

    private String menuId;
    private boolean active;
    private String content;
    private String category;
    private double price;

    public Menu() {
    }

    // Keeps the original four-argument constructor available.
    public Menu(String menuId, boolean active, String content, double price) {
        this(menuId, active, content, "Other", price);
    }

    public Menu(String menuId, boolean active, String content, String category, double price) {
        this.menuId = menuId;
        this.active = active;
        this.content = content;
        this.category = category;
        this.price = price;
        menuItems.put(menuCounter.incrementAndGet(), this);
    }

    public String getMenuId() {
        return menuId;
    }

    public boolean isActive() {
        return active;
    }

    public String getContent() {
        return content;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
