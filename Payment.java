public class Payment {
    public enum Status { PENDING, COMPLETED, FAILED, REFUNDED }

    private static int counter = 0;

    private final String id;
    private final Order order;
    private final double amount;
    private final PaymentMethod method;
    private Status status = Status.PENDING;

    public Payment(Order order, PaymentMethod method) {
        this.id = "PAY" + (++counter);
        this.order = order;
        this.amount = order.calculateTotal();   // snapshot at payment time
        this.method = method;
    }

    public boolean process() {
        if (status != Status.PENDING) return false;   // prevents double-charging
        boolean ok = method.charge(amount);
        status = ok ? Status.COMPLETED : Status.FAILED;
        if(ok){
            order.setStatus(Order.Status.PAID);
        }
        return ok;
    }

    public boolean refund() {
        if (status != Status.COMPLETED) return false;
        if(method instanceof MealPlan){
            ((MealPlan)method).getStudent().addToBalance(amount);
        }
        status = Status.REFUNDED;
        return true;
    }

    public String getId() { return id; }
    public double getAmount() { return amount; }
    public Status getStatus() { return status; }
    public PaymentMethod getMethod() { return method; }

    // Names from the earlier Payment class, kept so other code that uses them still compiles
    public String getReferenceId() { return id; }
    public String getPaymentMethod() { return method.getName(); }
    public Student getStudent() { return order.getStudent(); }
    public boolean isPaymentStatus() { return status == Status.COMPLETED; }
}
