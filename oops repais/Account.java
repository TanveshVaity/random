public abstract class Account {
    private int balance;
    private AccountType accountType;

    public Account(int balance, AccountType accountType) {
        this.balance = balance;
        this.accountType = accountType;
    }

    public enum AccountType {
        SAVINGS,
        CURRENT
    }

    public int getBalance() {
        return balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void deposit(int amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }

    public void withdraw(int amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if(amount > balance){
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
    }

    public abstract double monthlyFee();
}
