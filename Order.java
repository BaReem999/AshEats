import java.util.concurrent.atomic.AtomicInteger;

import app.Student;

import java.util.ArrayList;
import java.util.HashMap;

public class Order extends Student{

    private String orderId;
    private OrderStatus status;
    private double total;
    private Eatery eatery;
    private String notes;
    private String pre;
    private Student student;
    private double grandTotal;

    private ArrayList<HashMap<MenuItem, Integer>> item;
    private ArrayList<Double> totals;
    private HashMap<MenuItem, Integer> itemAdded;

    static ArrayList<Order> orderList = new ArrayList<>(); 
    private static final AtomicInteger idCounter = new AtomicInteger(0);


    public String getOrderId() {
        return orderId;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public double getTotal() {
        return total;
    }
    public Eatery getEatery() {
        return eatery;
    }
    public String getNotes() {
        return notes;
    }

    private void setPre(Eatery eatery){
        String pre = switch(eatery.getName().trim().toLowerCase()){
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

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Order(){}

    public Order(Eatery eatery, String notes, Student student){
        this.student = student;
        this.item = new ArrayList<>();
        this.totals = new ArrayList<>();
        this.eatery = eatery;
        this.notes = notes;
        this.setPre(eatery);
        this.orderId = pre + String.format("%03d", idCounter.incrementAndGet());
        this.status = OrderStatus.PENDING;
        orderList.add(this);
        
    }

    public void addItem(int menuItem, int qty){
        itemAdded = new HashMap<>();
        if(menuItem > 0){
            if(qty > 0){
                itemAdded.put(eatery.getMenu().getMenuItem().get(menuItem-1), qty);
                item.add(itemAdded);
            } else{
                System.out.println("Invalid quantity.");
            } 
        } else{
            System.out.println("Invalid menu item.");
        }
    }

    private void calculateTotal(){
        this.totals = new ArrayList<>();
        for(HashMap<MenuItem, Integer> map : item){
            for(MenuItem key : map.keySet()){
                totals.add(key.getPrice()*map.get(key));
            }
        }
        for(double t : totals){
            this.grandTotal += t;
        }
    }


    public static void main(String[] args){
        //For testing only.
        

    }
    
}

class OrderProcessing extends Order{
    static ArrayList<Order> akornoOrders = new ArrayList<>();
    static ArrayList<Order> hallmarkOrders = new ArrayList<>();
    static ArrayList<Order> munchiesOrders = new ArrayList<>();
    static ArrayList<Order> grillOrders = new ArrayList<>();
    static ArrayList<Order> perkishOrders = new ArrayList<>();
    static ArrayList<Order> kingKeleweleOrders = new ArrayList<>();
    static ArrayList<Order> eatHealthyOrders = new ArrayList<>();
    static ArrayList<Order> highFiveOrders = new ArrayList<>();
    static ArrayList<Order> cassaBellaOrders = new ArrayList<>();

    public static void addOrder(Order order){
        switch(order.getEatery().getName().trim().toLowerCase()){
            case "akorno" -> akornoOrders.add(order);
            case "hallmark" -> hallmarkOrders.add(order);
            case "munchies" -> munchiesOrders.add(order);
            case "the grill" -> grillOrders.add(order);
            case "perkish" -> perkishOrders.add(order);
            case "king kelewele" -> kingKeleweleOrders.add(order);
            case "eat healthy" -> eatHealthyOrders.add(order);
            case "high five" -> highFiveOrders.add(order);
            case "cassa bella" -> cassaBellaOrders.add(order);
        }
    }

    private static void separateOrdersByEatery(){
        for(Order order : orderList){
            addOrder(order);
        }
    }

    public static ArrayList<Order> getOrdersByEatery(Eatery eatery){
        return switch(eatery.getName().trim().toLowerCase()){
            case "akorno" -> akornoOrders;
            case "hallmark" -> hallmarkOrders;
            case "munchies" -> munchiesOrders;
            case "the grill" -> grillOrders;
            case "perkish" -> perkishOrders;
            case "king kelewele" -> kingKeleweleOrders;
            case "eat healthy" -> eatHealthyOrders;
            case "high five" -> highFiveOrders;
            case "cassa bella" -> cassaBellaOrders;
            default -> new ArrayList<>();
        };
    }

    public static void removeOrder(Order order){
        switch(order.getEatery().getName().trim().toLowerCase()){
            case "akorno" -> akornoOrders.remove(order);
            case "hallmark" -> hallmarkOrders.remove(order);
            case "munchies" -> munchiesOrders.remove(order);
            case "the grill" -> grillOrders.remove(order);
            case "perkish" -> perkishOrders.remove(order);
            case "king kelewele" -> kingKeleweleOrders.remove(order);
            case "eat healthy" -> eatHealthyOrders.remove(order);
            case "high five" -> highFiveOrders.remove(order);
            case "cassa bella" -> cassaBellaOrders.remove(order);
        }
    }

    public static void deleteOrder(String orderId){
        for(Order order : orderList){
            if(order.getOrderId().equals(orderId)){
                removeOrder(order);
                orderList.remove(order);
                System.out.println("Order " + orderId + " has been deleted.");
                return;
            }
        }
        System.out.println("Order " + orderId + " not found.");
    }

    public static boolean cancelOrder(String orderId){
        for(Order order : orderList){
            if(order.getOrderId().equals(orderId)){
                if(order.getStatus() != OrderStatus.PICKED_UP && order.getStatus() != OrderStatus.CANCELLED){
                    order.setStatus(OrderStatus.CANCELLED);
                    removeOrder(order);
                    System.out.println("Order " + orderId + " has been cancelled.");
                    return true;
                }
            }
        }
        return false;
    }

    public boolean updateStatus(String id, OrderStatus newStatus){
        for(Order order : orderList){
            if(order.getOrderId().equals(id)){
                order.setStatus(newStatus);
                System.out.println("Order " + id + " status updated to " + newStatus);
                return true;
            }
        }
        return false;
    }

    public static void searchOrder(String orderId){
        for(Order order : orderList){
            if(order.getOrderId().equals(orderId)){
                System.out.println("Order found: " + order.getOrderId() + ",\nStatus: " + order.getStatus() + ",\nTotal: " + order.getTotal() + ",\nEatery: " + order.getEatery() + ",\nNotes: " + order.getNotes());
                return;
            }
        }
        System.out.println("Order " + orderId + " not found.");
    }

}
