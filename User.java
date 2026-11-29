import java.util.Scanner;

public abstract class User extends CentralEatsPlatform {

    private String id;
    private String pin;
    private String name;
    private String email;

    public User() {
    }

    public User(String id, String pin, String name, String email) {
        this.id = id;
        this.pin = pin;
        this.name = name;
        this.email = email;
    }

    

    public abstract boolean verifyIdentity();

    // ── Role selection & login ──

    public static User login(Scanner scanner) {
        System.out.println("=============================================");
        System.out.println("         AshEats Login Portal");
        System.out.println("==============================================");
        System.out.println("1. Student");
        System.out.println("2. Eatery Staff");
        System.out.print("Select your role (1 or 2): ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                return loginAsStudent(scanner);
            case "2":
                return loginAsEateryStaff(scanner);
            default:
                System.out.println("Invalid choice.");
                return null;
        }
    }

    private static User loginAsStudent(Scanner scanner) {
        System.out.println("\n Student Verification ");

        System.out.print("Enter your Student ID (8 digits): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter your email (firstname.surname@ashesi.edu.gh): ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Create a PIN: ");
        String pin = scanner.nextLine().trim();

        Student student = new Student(id, pin, name, email);

        if (student.verifyIdentity()) {
            System.out.println("Identity verified. Welcome, " + name + "!");
            return student;
        } else {
            System.out.println("Verification failed. Access denied.");
            return null;
        }
    }

    private static User loginAsEateryStaff(Scanner scanner) {
        System.out.println("\n Eatery Staff Verification");

        System.out.print("Enter your Staff ID (ES-XXXXX): ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter your email (firstname.surname@ashesi.staff.gh): ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Create a PIN: ");
        String pin = scanner.nextLine().trim();

        EateryStaff staff = new EateryStaff(id, pin, name, email, null);

        if (staff.verifyIdentity()) {
            System.out.println("Identity verified. Welcome, " + name + "!");
            return staff;
        } else {
            System.out.println("Verification failed. Access denied.");
            return null;
        }
    }

    // ── Getters and Setters ──

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{id='" + id + "', name='" + name + "', email='" + email + "'}";
    }
}
