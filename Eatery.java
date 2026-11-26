import java.util.ArrayList;

public class Eatery extends CentralEatsPlatform {
    static final String[] MENU_CATEGORIES = {
        "Meals", "Snacks", "Sides", "Drinks", "Desserts", "Other"
    };

    private String name;
    private boolean menuChangesOften;
    private Menu menu;
    private ArrayList<Menu> menuItems = new ArrayList<>();

    public Eatery() {
    }

    public Eatery(String name, boolean menuChangesOften) {
        menu = new Menu();
        this.name = name;
        this.menuChangesOften = menuChangesOften;
    }

    public String getName() {
        return name;
    }
    public Menu getMenu(){
        return menu;
    }

    public boolean menuChangesOften() {
        return menuChangesOften;
    }

    public ArrayList<Menu> getMenuItems() {
        return menuItems;
    }

    public void addMenuItem(Menu item) {
        menuItems.add(item);
    }

    public void showMenu() {
        System.out.println("\nMenu for " + name + ":");
        if (menuChangesOften) {
            System.out.println("This eatery's menu changes often.");
        }

        if (menuItems.isEmpty()) {
            System.out.println("No menu items have been added yet.");
            return;
        }

        int itemNumber = 1;
        for (String category : MENU_CATEGORIES) {
            boolean categoryHasItems = false;
            for (Menu item : menuItems) {
                if (category.equals(item.getCategory())) {
                    if (!categoryHasItems) {
                        System.out.println("\n" + category + ":");
                        categoryHasItems = true;
                    }

                    System.out.print(itemNumber + ". " + item.getContent());
                    if (item.getPrice() >= 0) {
                        System.out.printf(" (GHS %.2f)", item.getPrice());
                    } else {
                        System.out.print(" (Price not provided)");
                    }
                    if (!item.isActive()) {
                        System.out.print(" [inactive]");
                    }
                    System.out.println();
                    itemNumber++;
                }
            }
        }
    }

    public Menu getMenuItemByNumber(int itemNumber) {
        int currentNumber = 1;
        for (String category : MENU_CATEGORIES) {
            for (Menu item : menuItems) {
                if (category.equals(item.getCategory())) {
                    if (currentNumber == itemNumber) {
                        return item;
                    }
                    currentNumber++;
                }
            }
        }
        return null;
    }
}
