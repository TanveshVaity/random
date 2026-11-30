public class CashPayment implements Payment{
    public void pay(double amount){
        System.out.println("Parking fees paid through cash: " + amount);
    }
}
