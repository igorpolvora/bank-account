package application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int number = sc.nextInt();
        System.out.print("Enter account holder: ");
        sc.nextLine();
        String holder = sc.nextLine();
        System.out.print("Is there an initial deposit (y/n)? ");
        char response = sc.next().charAt(0);
        entities.Account account;
        if (response == 'y' || response == 'Y') {
            System.out.print("Enter initial deposit value: ");
            double initialDeposit = sc.nextDouble();
            account = new entities.Account(number, holder, initialDeposit);
            System.out.println();
            System.out.println("Account data:");
            System.out.printf("Account %d, Holder: %s, Balance: $ %.2f%n", 
                              account.getNumber(), account.getHolder(), account.getBalance());
        } else {
            account = new entities.Account(number, holder);
            System.out.println();
            System.out.println("Account data:");
            System.out.printf("Account %d, Holder: %s, Balance: $ %.2f%n", 
                              account.getNumber(), account.getHolder(), account.getBalance());
        }

        System.out.println();
        System.out.println("Account data: ");
        System.out.println(account);


        System.out.println();
        System.out.print("Enter a deposit value: ");
        double depositValue = sc.nextDouble();
        account.deposit(depositValue);

        System.out.println("Updated account data: ");
        System.out.println(account);

        System.out.println();
        System.out.print("Enter a withdraw value: ");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);
        System.out.println("Updated account data: ");
        System.out.println(account);
        sc.close();
    }
}
