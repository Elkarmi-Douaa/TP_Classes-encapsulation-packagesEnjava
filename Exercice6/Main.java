package Exercice6;

public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("GA123456789", 55000); 

        account.deposit(20000);  
        account.withdraw(1000); 

        System.out.println("Votre Solde final en cents est  : " + account.getBalanceInCents());
        System.out.println(" le Solde formaté est  : " + account.getFormattedBalance());
    }
}

