
import java.util.ArrayList;
import java.util.Scanner;

public class asheats {

    // These are the menu sections. Items can be placed in one of these sections.
    static final String[] MENU_CATEGORIES = {
            "Meals", "Snacks", "Sides", "Drinks", "Desserts", "Other"
    };

    // A menu item stores its name, description, category, and price.
    static class MenuItem {
        String name;
        String description;
        String category;
        double price;

        MenuItem(String name, String description, String category, double price) {
            this.name = name;
            this.description = description;
            this.category = category;
            this.price = price;
        }
    }

    // An eatery stores its name, whether its menu changes often, and its items.
    static class Eatery {
        String name;
        boolean menuChangesOften;
        ArrayList<MenuItem> menuItems = new ArrayList<>();

        Eatery(String name, boolean menuChangesOften) {
            this.name = name;
            this.menuChangesOften = menuChangesOften;
        }

        void showMenu() {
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

                for (MenuItem item : menuItems) {
                    if (item.category.equals(category)) {
                        if (!categoryHasItems) {
                            System.out.println("\n" + category + ":");
                            categoryHasItems = true;
                        }
                        System.out.print(itemNumber + ". " + item.name);
                        if (!item.description.isEmpty()) {
                            System.out.print(" - " + item.description);
                        }
                        if (item.price >= 0) {
                            System.out.printf(" (GHS %.2f)", item.price);
                        } else {
                            System.out.print(" (Price not provided)");
                        }
                        System.out.println();
                        itemNumber++;
                    }
                }
            }
        }

        void addMenuItem(MenuItem item) {
            menuItems.add(item);
        }

        // Finds an item using the number shown when the menu is displayed.
        MenuItem getMenuItem(int itemNumber) {
            int currentNumber = 1;
            for (String category : MENU_CATEGORIES) {
                for (MenuItem item : menuItems) {
                    if (item.category.equals(category)) {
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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Eatery> eateries = createEateries();

        System.out.println("Welcome to AshEats");

        while (true) {
            System.out.println("\n1. View eateries");
            System.out.println("2. View an eatery's menu");
            System.out.println("3. Add a menu item");
            System.out.println("4. Edit a menu item");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = readNumber(scanner);

            if (choice == 1) {
                showEateries(eateries);
            } else if (choice == 2) {
                Eatery eatery = chooseEatery(scanner, eateries);
                if (eatery != null) {
                    eatery.showMenu();
                }
            } else if (choice == 3) {
                Eatery eatery = chooseEatery(scanner, eateries);
                if (eatery != null) {
                    addMenuItem(scanner, eatery);
                }
            } else if (choice == 4) {
                Eatery eatery = chooseEatery(scanner, eateries);
                if (eatery != null) {
                    editMenuItem(scanner, eatery);
                }
            } else if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Please enter 1, 2, 3, 4, or 0.");
            }
        }

        scanner.close();
    }

    // Reads a whole-number choice and keeps the program running for invalid text.
    static int readNumber(Scanner scanner) {
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException error) {
            return -1;
        }
    }

    static double readPrice(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine();
            if (input.trim().isEmpty()) {
                return -1; // -1 means the menu price has not been provided.
            }
            try {
                double price = Double.parseDouble(input);
                if (price >= 0) {
                    return price;
                }
            } catch (NumberFormatException error) {
                // Ask again below if the input is not a valid price.
            }
            System.out.print("Enter a valid price of 0 or more, or press Enter if unknown: ");
        }
    }

    static void showEateries(ArrayList<Eatery> eateries) {
        System.out.println("\nAvailable eateries:");
        for (int i = 0; i < eateries.size(); i++) {
            Eatery eatery = eateries.get(i);
            String menuNote = eatery.menuChangesOften ? " (menu changes often)" : "";
            System.out.println((i + 1) + ". " + eatery.name + menuNote);
        }
    }

    static Eatery chooseEatery(Scanner scanner, ArrayList<Eatery> eateries) {
        showEateries(eateries);
        System.out.print("Enter the eatery number: ");
        int eateryNumber = readNumber(scanner);

        if (eateryNumber >= 1 && eateryNumber <= eateries.size()) {
            return eateries.get(eateryNumber - 1);
        }

        System.out.println("That eatery number is not on the list.");
        return null;
    }

    static void addMenuItem(Scanner scanner, Eatery eatery) {
        System.out.print("Item name: ");
        String name = scanner.nextLine();

        System.out.print("Short description: ");
        String description = scanner.nextLine();

        String category = chooseCategory(scanner);

        System.out.print("Price in GHS (press Enter if unknown): ");
        double price = readPrice(scanner);

        eatery.addMenuItem(new MenuItem(name, description, category, price));
        System.out.println("Menu item added.");
    }

    static void editMenuItem(Scanner scanner, Eatery eatery) {
        eatery.showMenu();
        if (eatery.menuItems.isEmpty()) {
            return;
        }

        System.out.print("Enter the number of the item to edit: ");
        int itemNumber = readNumber(scanner);
        MenuItem item = eatery.getMenuItem(itemNumber);

        if (item == null) {
            System.out.println("That menu item number is not on the list.");
            return;
        }

        System.out.print("New item name: ");
        item.name = scanner.nextLine();

        System.out.print("New short description: ");
        item.description = scanner.nextLine();

        item.category = chooseCategory(scanner);

        System.out.print("New price in GHS (press Enter if unknown): ");
        item.price = readPrice(scanner);

        System.out.println("Menu item updated.");
    }

    static String chooseCategory(Scanner scanner) {
        System.out.println("Choose a category:");
        for (int i = 0; i < MENU_CATEGORIES.length; i++) {
            System.out.println((i + 1) + ". " + MENU_CATEGORIES[i]);
        }

        while (true) {
            System.out.print("Category number: ");
            int categoryNumber = readNumber(scanner);
            if (categoryNumber >= 1 && categoryNumber <= MENU_CATEGORIES.length) {
                return MENU_CATEGORIES[categoryNumber - 1];
            }
            System.out.println("Please choose a category from the list.");
        }
    }

    // The five eateries with changing menus are marked true.
    // Menu items can be added or edited from the program menu.
    static ArrayList<Eatery> createEateries() {
        ArrayList<Eatery> eateries = new ArrayList<>();

        Eatery hallmarkCafe = new Eatery("Hallmark Cafe", true);
        hallmarkCafe.addMenuItem(new MenuItem("Jollof", "", "Meals", 30.00));
        hallmarkCafe.addMenuItem(new MenuItem("Plain rice", "", "Meals", 30.00));
        hallmarkCafe.addMenuItem(new MenuItem("Fried rice", "", "Meals", 30.00));
        hallmarkCafe.addMenuItem(new MenuItem("Wings", "", "Meals", 30.00));
        hallmarkCafe.addMenuItem(new MenuItem("Chicken thigh", "", "Meals", -1));
        hallmarkCafe.addMenuItem(new MenuItem("Potato salad", "", "Sides", -1));
        hallmarkCafe.addMenuItem(new MenuItem("Fries", "", "Sides", 30.00));
        hallmarkCafe.addMenuItem(new MenuItem("BBQ sauce", "", "Sides", 5.00));

        eateries.add(new Eatery("Akonor Restaurant", true));
        eateries.add(new Eatery("Munchies", true));
        eateries.add(new Eatery("Eat Health", false));
        eateries.add(new Eatery("Hi5ive", false));
        Eatery perkish = new Eatery("Perkish Pen", false);
        perkish.addMenuItem(new MenuItem("Waffle combo", "", "Other", 50.00));
        perkish.addMenuItem(new MenuItem("Wings (6 pcs)",
                "Flavours: BBQ, sweet chilli, spicy, or honey glazed", "Snacks", -1));
        perkish.addMenuItem(new MenuItem("Wings (8 pcs)",
                "Flavours: BBQ, sweet chilli, spicy, or honey glazed", "Snacks", -1));
        eateries.add(new Eatery("Hakuna Matata", true));
        eateries.add(new Eatery("Yummy Yum", false));
        eateries.add(new Eatery("Casa Bella", true));

        // Keep Hallmark Cafe and Perkish in the catalogue with the other eateries.
        eateries.add(0, hallmarkCafe);
        eateries.add(5, perkish);

        return eateries;
    }
}
