public class CurrentAccount extends Account{
    @Override
    public CurrentAccount(int balance) {
        super(balance, AccountType.CURRENT);
    }

    public double monthlyFee(){
        return 100.0;
    }
}
