public class Main {
    public static void main(String[] args){
        SavingsAccount savingsAccount = new SavingsAccount(1500);
        System.out.println("Savings Account Balance: " + savingsAccount.getBalance());
        System.out.println("Savings Account Type: " + savingsAccount.getAccountType());
        System.out.println("Savings Account Monthly Fee: " + savingsAccount.monthlyFee());

        CurrentAccount currentAccount = new CurrentAccount(500);
        System.out.println("Current Account Balance: " + currentAccount.getBalance());
        System.out.println("Current Account Type: " + currentAccount.getAccountType());
        System.out.println("Current Account Monthly Fee: " + currentAccount.monthlyFee());
    }
}
