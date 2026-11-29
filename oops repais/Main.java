import java.util.*;
public class Main {
    public static void main(String[] args){
        Notifier emailNotifier = new EmailNotifier();
        Notifier smsNotifier = new SmsNotifier();
        List<Account> accounts = new ArrayList<>();
        accounts.add(new SavingsAccount(1000));
        accounts.add(new CurrentAccount(500));

        for(Account account : accounts){
            double monthlyFee = account.monthlyFee();
            emailNotifier.send("Monthly fee for " + account.getAccountType() + " account: " + monthlyFee);
            smsNotifier.send("Monthly fee for " + account.getAccountType() + " account: " + monthlyFee);
        }
    }
}
