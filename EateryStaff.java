public class EateryStaff extends User {

    private Eatery eatery;

    
    public EateryStaff() {
    }

    
    public EateryStaff(String id, String pin, String name, String email, Eatery eatery) {
        super(id, pin, name, email);
        this.eatery = eatery;
    }

    public Eatery getEatery() {
        return eatery;
    }

    public void setEatery(Eatery eatery) {
        this.eatery = eatery;
    }

    // ── Identity Verification ──

    
    @Override
    public boolean verifyIdentity() {
        return isValidStaffId(getId()) && isValidStaffEmail(getEmail());
    }

   
    private boolean isValidStaffId(String id) {
        if (id == null || id.length() != 8) {
            System.out.println("Staff ID must be in the format ES-XXXXX (8 characters total).");
            return false;
        }

        if (!id.startsWith("ES-")) {
            System.out.println("Staff ID must start with 'ES-'.");
            return false;
        }

        String numberPart = id.substring(3);
        if (numberPart.length() != 5) {
            System.out.println("Staff ID must have exactly 5 digits after 'ES-'.");
            return false;
        }

        for (char c : numberPart.toCharArray()) {
            if (!Character.isDigit(c)) {
                System.out.println("Staff ID must have only digits after 'ES-'.");
                return false;
            }
        }

        return true;
    }

    
    private boolean isValidStaffEmail(String email) {
        if (email == null || !email.endsWith("@ashesi.staff.gh")) {
            System.out.println("Email must end with @ashesi.staff.gh");
            return false;
        }

        String localPart = email.substring(0, email.indexOf("@"));
        String[] parts = localPart.split("\\.");

        if (parts.length != 2 || parts[0].isEmpty() || parts[1].isEmpty()) {
            System.out.println("Email must be in the format firstname.surname@ashesi.staff.gh");
            return false;
        }

        return true;
    }

    // ── Menu Item Management ──

    public void addMenuItem(String menuId, String content, String category, double price) {
        Menu item = new Menu(menuId, true, content, category, price);
        eatery.addMenuItem(item);
        System.out.println(getName() + " added \"" + content + "\" to the menu.");
    }

   
    public boolean removeMenuItem(int itemNumber) {
        Menu item = eatery.getMenuItemByNumber(itemNumber);
        if (item != null) {
            eatery.getMenuItems().remove(item);
            System.out.println(getName() + " removed \"" + item.getContent() + "\" from the menu.");
            return true;
        }
        System.out.println("Item number " + itemNumber + " not found on the menu.");
        return false;
    }

    // ── Price Manipulation ──

    
    public boolean updateMenuItemPrice(int itemNumber, double newPrice) {
        Menu item = eatery.getMenuItemByNumber(itemNumber);
        if (item != null) {
            double oldPrice = item.getPrice();
            item.setPrice(newPrice);
            System.out.printf("%s updated \"%s\" price: GHS %.2f -> GHS %.2f%n",
                    getName(), item.getContent(), oldPrice, newPrice);
            return true;
        }
        System.out.println("Item number " + itemNumber + " not found on the menu.");
        return false;
    }

    // ── Menu Item Activation ──
    public boolean toggleMenuItemActive(int itemNumber) {
        Menu item = eatery.getMenuItemByNumber(itemNumber);
        if (item != null) {
            item.setActive(!item.isActive());
            String status = item.isActive() ? "active" : "inactive";
            System.out.println(getName() + " set \"" + item.getContent() + "\" to " + status + ".");
            return true;
        }
        System.out.println("Item number " + itemNumber + " not found on the menu.");
        return false;
    }

    @Override
    public String toString() {
        return "EateryStaff{name='" + getName() + "', eatery='" +
                (eatery != null ? eatery.getName() : "unassigned") + "'}";
    }
}
