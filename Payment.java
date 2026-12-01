import java.util.Scanner;

import app.Student;

public class Payment {
    private String paymentMethod;
    private String referenceId;
    private double amount;
    private Student student;
    private boolean paymentStatus;

    Scanner input = new Scanner(System.in);

    public Payment(String paymentMethod, String referenceId,
                   double amount, Student student) {
        this.paymentMethod = paymentMethod;
        this.referenceId = referenceId;
        this.amount = amount;
        this.student = student;
        this.paymentStatus = false;
    }

    public boolean paymentWithMealPlan(Student s) {
        if (s == null) {
            return false;
        }

        System.out.print("Enter your ID: ");
        String id = input.nextLine();

        if (!student.getId().equals(id)) {
            System.out.println("Invalid ID.");
            return false;
        }

        System.out.print("Enter your pin: ");
        String pin = input.nextLine();

        if (!s.getPin().equals(pin)) {
            System.out.println("Invalid pin.");
            return false;
        }

        paymentStatus = true;
        System.out.println("Payment made.");
        return true;
    }

    public boolean authorize() {
        return amount > 0
                && referenceId != null
                && !referenceId.isBlank()
                && paymentMethod != null
                && !paymentMethod.isBlank();
    }

    public void capture() {
        if (authorize()) {
            paymentStatus = true;
        }
    }

    public void refund() {
        paymentStatus = false;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public double getAmount() {
        return amount;
    }

    public Student getStudent() {
        return student;
    }

    public boolean isPaymentStatus() {
        return paymentStatus;
    }
}
