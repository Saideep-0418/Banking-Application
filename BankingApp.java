package BankingApplication;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); 

                switch (choice) {

                    case 1:
                        System.out.print("Account Number: ");
                        String accNo = scanner.nextLine();

                        System.out.print("Account Holder: ");
                        String holder = scanner.nextLine();

                        System.out.print("Initial Balance: ");
                        double balance = scanner.nextDouble();
                        scanner.nextLine();

                        bank.createAccount(accNo, holder, balance);
                        System.out.println("Account created successfully!");
                        break;

                    case 2:
                        System.out.print("Account Number: ");
                        accNo = scanner.nextLine();

                        System.out.print("Deposit Amount: ");
                        double depositAmount = scanner.nextDouble();
                        scanner.nextLine();

                        BankAccount account = bank.getAccount(accNo);
                        account.deposit(depositAmount);
                        bank.updateFile();

                        System.out.println("Deposit successful!");
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        accNo = scanner.nextLine();

                        System.out.print("Withdraw Amount: ");
                        double withdrawAmount = scanner.nextDouble();
                        scanner.nextLine();

                        account = bank.getAccount(accNo);
                        account.withdraw(withdrawAmount);
                        bank.updateFile();

                        System.out.println("Withdrawal successful!");
                        break;

                    case 4:
                        System.out.println("Thank you for using the Banking System!");
                        scanner.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter correct data type.");
                scanner.nextLine(); // clear invalid input
            } catch (InvalidAmountException |
                     InsufficientFundsException |
                     AccountNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}