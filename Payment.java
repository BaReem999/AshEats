
public class Payment extends Order{
    
}

public class Payment {
    private String paymentMethod;
    private String referenceId;
    private double amount;
    private Student student;
    private boolean paymentStatus;

    public Payment(String paymentMethod, String referenceId,
                   double amount, Student student) {
        this.paymentMethod = paymentMethod;
        this.referenceId = referenceId;
        this.amount = amount;
        this.student = student;
        this.paymentStatus = false;
    }

    public boolean paymentPlan(Student s) {
        if (s == null || student == null) {
            return false;
        }

        if (!student.getId().equals(s.getId())) {
            return false;
        }

        if (s.getPlan() == null || s.getPlan().isEmpty()) {
            return false;
        }

        paymentStatus = true;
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
