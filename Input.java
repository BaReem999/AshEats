import java.util.Scanner;
 
// One shared Scanner for the whole program, so classes don't fight over System.in.
public class Input {
    public static final Scanner SCANNER = new Scanner(System.in);
 
    public static String readLine() {
        return SCANNER.nextLine().trim();
    }
 
    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a whole number: ");
            }
        }
    }
 
    public static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number: ");
            }
        }
    }
}