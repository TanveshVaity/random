public class UpiPayment implements Payment{
    public void pay(double amount){
        System.out.println("Parking fees paid through upi: " + amount);
    }
}
