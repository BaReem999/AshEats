public interface PaymentMethod {
    String getName();
    boolean charge(double amount);
}

class MobileMoney implements PaymentMethod{

    private final String phoneNum;
    private final String network;

    public MobileMoney(String phoneNum, String network){
        this.phoneNum = phoneNum;
        this.network = network;
    }

    @Override 
    public String getName(){
        return network + " Mobile Money";
    }
    @Override 
    public boolean charge(double amount){
        System.out.println("Approval prompt sent to " + phoneNum + " for GHC " + amount);
        return true;
    }
}

class CashOnDeliveryPayment implements PaymentMethod {
    
    public CashOnDeliveryPayment() {
    }

    @Override
    public String getName() { return "Cash on Delivery"; }

    @Override
    public boolean charge(double amount) {
        return true;
    }
}

class MealPlan implements PaymentMethod{
    private Student stu;

    public Student getStudent(){
        return stu;
    }

    public MealPlan(Student stu){
        this.stu = stu;
    }

    @Override 
    public String getName(){
        return stu.getName() + " - " + stu.getId();
    }

    @Override 
    public boolean charge(double amount){
        if(amount > stu.getBalance()){
            System.out.println("Insufficient balance.");
            return false;
        }
        stu.subtractFromBalance(amount);
        System.out.println("Paid successfully.");
        return true;
    }
}
