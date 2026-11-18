import java.util.concurrent.atomic.AtomicInteger;

public class Order{
    private static final AtomicInteger idCounter = new AtomicInteger(0);

    private String orderId;
    private boolean status;
    private double total;
    private String eatery;
    private String notes;
    String pre;


    public String getOrderId() {
        return orderId;
    }
    public boolean isStatus() {
        return status;
    }
    public double getTotal() {
        return total;
    }


    
    public void addItem(){}

    public Order(String eatery){
        this.eatery = eatery;

        this.orderId = "ORD" + String.format("%04d", idCounter.incrementAndGet());
    }
    
}
