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

    private void setPre(String eatery){
        String pre = switch(eatery.trim().toLowerCase()){
            case "akorno" -> "AK";
            case "hallmark" -> "HA";
            case "munchies" -> "MU";
            case "the grill" -> "TG";
            case "perkish" -> "PE";
            case "king kelewele" -> "KK";
            case "eat healthy" -> "EH";
            case "high five" -> "HF";
            case "cassa bella" -> "CB";
            default -> "ORD";
        };
        this.pre = pre;
    }

    
    public void addItem(){}

    public Order(String eatery, String notes){
        this.eatery = eatery;
        this.notes = notes;
        this.setPre(eatery);
        this.orderId = pre + String.format("%04d", idCounter.incrementAndGet());
    }

    public static void main(String[] args){
        //For testing only.
        Order me = new Order("Akorno","Nothing to say" );

    }
    
}
