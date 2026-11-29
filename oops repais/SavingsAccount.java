public class SavingsAccount extends Account {
    @Override 
    public SavingsAccount(int balance) {
        super(balance, AccountType.SAVINGS);
    }

    public double monthlyFee(){
        if(getBalance() >= 1000){
            return 0;
        }
        else{
            return 50;
        }
    }
}
