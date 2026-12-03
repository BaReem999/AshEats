public class CentralEatsPlatform {
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=============================================");
            System.out.println("               AshEats Platform");
            System.out.println("=============================================");
            System.out.println("1. Log in");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = Input.readInt();

            if (choice == 0) {
                System.out.println("Goodbye.");
                return;
            }

            if (choice != 1) {
                System.out.println("Please choose 1 or 0.");
                continue;
            }

            User user = User.login();

            if (user instanceof Student) {
                runStudentMenu((Student) user);
            } else if (user instanceof EateryStaff) {
                runStaffMenu((EateryStaff) user);
            }
        }
    }

    private static void runStudentMenu(Student student) {
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Place an order");
            System.out.println("2. Check order status");
            System.out.println("3. Cancel an order");
            System.out.println("0. Log out");
            System.out.print("Choose an option: ");

            switch (Input.readInt()) {
                case 1 -> student.chooseEateryAndPlaceOrder();
                case 2 -> {
                    System.out.print("Enter order ID: ");
                    student.checkOrderStatus(Input.readLine());
                }
                case 3 -> {
                    System.out.print("Enter order ID: ");
                    student.cancelOrder(Input.readLine());
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void runStaffMenu(EateryStaff staff) {
        if (staff.getEatery() == null && !Eatery.EATERIES_LIST.isEmpty()) {
            staff.setEatery(Eatery.EATERIES_LIST.get(0));
        }

        while (true) {
            System.out.println("\n--- Eatery Staff Menu ---");
            System.out.println("1. Add menu item");
            System.out.println("2. Remove menu item");
            System.out.println("3. Update menu item price");
            System.out.println("4. Activate/deactivate menu item");
            System.out.println("5. View menu");
            System.out.println("6. View eatery orders");
            System.out.println("7. Update Oder Status.");
            System.out.println("0. Log out");
            System.out.print("Choose an option: ");

            switch (Input.readInt()) {
                case 1 -> staff.addMenuItem();
                case 2 -> {
                    System.out.print("Enter menu item number: ");
                    staff.removeMenuItem(Input.readInt());
                }
                case 3 -> {
                    System.out.print("Enter menu item number: ");
                    int itemNumber = Input.readInt();
                    System.out.print("Enter new price: ");
                    staff.updateMenuItemPrice(itemNumber, Input.readDouble());
                }
                case 4 -> {
                    System.out.print("Enter menu item number: ");
                    staff.toggleMenuItemActive(Input.readInt());
                }
                case 5 -> {
                    if (staff.getEatery() != null)
                        staff.getEatery().showMenu();
                }
                case 6 -> {
                    if (staff.getEatery() != null)
                        staff.getEatery().showOrders();
                }
                case 7 -> {
                    Eatery eatery = staff.getEatery();
                    if (eatery == null) {
                        System.out.println("You are not assigned to an eatery.");
                    } else {
                        System.out.print("Enter Order ID: ");
                        String id = Input.readLine();

                        Order o = null;
                        for (Order p : eatery.getOrderList()) {
                            if (p.getId().equalsIgnoreCase(id)) {
                                o = p;
                                break;               // stop searching once found
                            }
                        }

                        if (o == null) {
                            System.out.println("Order not found.");
                        } else {
                            System.out.print("Enter new status (e.g. accepted, preparing, ready, picked up, cancel): ");
                            Order.Status newStatus = getNewStatus(Input.readLine());

                            if (newStatus == null) {
                                System.out.println("Status unrecognised.");
                            } else if (eatery.updateOrderStatus(o.getId(), newStatus)) {   // o.getId(), not id
                                System.out.println("Order " + o.getId() + " is now " + o.getStatus() + ".");
                            }
                        }
                    }
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }


    private static Order.Status getNewStatus(String text) {
    text = text.toLowerCase();
    if (text.contains("cancel")) return Order.Status.CANCELLED;
    if (text.contains("picked up") || text.contains("delivered") || text.contains("collected"))
        return Order.Status.PICKED_UP;
    if (text.contains("preparing") || text.contains("getting ready")) return Order.Status.PREPARING;
    if (text.contains("accept")) return Order.Status.ACCEPTED;
    if (text.contains("ready") || text.contains("done")) return Order.Status.READY;
    return null;
}
}




