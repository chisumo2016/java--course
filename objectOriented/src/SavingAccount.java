import Encapsulation.Account;

public class SavingAccount extends Account {
    public static void main(String[] args) {
        SavingAccount savingAccount = new SavingAccount();
        savingAccount.balance = 1000.0;
        savingAccount.name = "John";
        System.out.println(savingAccount.balance);
        System.out.println(savingAccount.name);
    }
}
