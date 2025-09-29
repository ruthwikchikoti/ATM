package ATM;

import ATM.models.*;
import ATM.states.ATMContext;
import java.util.Scanner;

public class ATMDemo {
    private static ATMContext atm;
    private static Scanner scanner;
    private static ATMCard card1;
    private static ATMCard card2;
    
    public static void main(String[] args) {
        atm = new ATMContext();
        scanner = new Scanner(System.in);
        
        // Create sample cards
        card1 = new ATMCard("1111-2222-3333-4444", "1234567890");
        card2 = new ATMCard("5555-6666-7777-8888", "0987654321");
        
        System.out.println("=== Welcome to Simple ATM System ===\n");
        System.out.println("Available test cards:");
        System.out.println("Card 1: 1111-2222-3333-4444 (PIN: 1234, Balance: $5000)");
        System.out.println("Card 2: 5555-6666-7777-8888 (PIN: 4321, Balance: $3000)");
        
        boolean running = true;
        while (running) {
            running = showStateBasedMenu();
        }
        
        scanner.close();
        System.out.println("Thank you for using the ATM Demo!");
    }
    
    private static boolean showStateBasedMenu() {
        String currentStateName = atm.getCurrentStateName();
        
        System.out.println("\n=== ATM Status: " + currentStateName + " ===");
        
        switch (currentStateName) {
            case "Idle":
                return handleIdleState();
            case "Card Inserted":
                return handleCardInsertedState();
            case "PIN Validated":
                return handlePinValidatedState();
            case "Transaction":
                return handleTransactionState();
            default:
                return handleIdleState();
        }
    }
    
    private static boolean handleIdleState() {
        System.out.println("1. Insert Card 1");
        System.out.println("2. Insert Card 2");
        System.out.println("0. Exit Demo");
        System.out.print("Choose an option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1":
                System.out.println("\nInserting Card 1...");
                atm.insertCard(card1);
                break;
            case "2":
                System.out.println("\nInserting Card 2...");
                atm.insertCard(card2);
                break;
            case "0":
                System.out.println("Exiting demo...");
                return false;
            default:
                System.out.println("Invalid option. Please try again.");
        }
        return true;
    }
    
    private static boolean handleCardInsertedState() {
        System.out.println("1. Enter PIN");
        System.out.println("2. Cancel Transaction");
        System.out.println("3. Eject Card");
        System.out.println("0. Exit Demo");
        System.out.print("Choose an option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1":
                System.out.print("Enter PIN: ");
                String pin = scanner.nextLine();
                atm.enterPin(pin);
                break;
            case "2":
                atm.cancelTransaction();
                break;
            case "3":
                atm.ejectCard();
                break;
            case "0":
                System.out.println("Exiting demo...");
                return false;
            default:
                System.out.println("Invalid option. Please try again.");
        }
        return true;
    }
    
    private static boolean handlePinValidatedState() {
        System.out.println("Select a transaction:");
        System.out.println("1. Balance Inquiry");
        System.out.println("2. Cash Withdrawal");
        System.out.println("3. Cash Deposit");
        System.out.println("4. Cancel Transaction");
        System.out.println("5. Eject Card");
        System.out.println("0. Exit Demo");
        System.out.print("Choose an option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1":
                atm.selectTransaction("balance");
                break;
            case "2":
                atm.selectTransaction("withdraw");
                break;
            case "3":
                atm.selectTransaction("deposit");
                break;
            case "4":
                atm.cancelTransaction();
                break;
            case "5":
                atm.ejectCard();
                break;
            case "0":
                System.out.println("Exiting demo...");
                return false;
            default:
                System.out.println("Invalid option. Please try again.");
        }
        return true;
    }
    
    private static boolean handleTransactionState() {
        System.out.println("Transaction in progress. Please enter amount:");
        System.out.println("1. Enter Amount");
        System.out.println("2. Cancel Transaction");
        System.out.println("0. Exit Demo");
        System.out.print("Choose an option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "1":
                System.out.print("Enter amount: $");
                try {
                    double amount = Double.parseDouble(scanner.nextLine());
                    atm.enterAmount(amount);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid amount format. Please enter a valid number.");
                }
                break;
            case "2":
                atm.cancelTransaction();
                break;
            case "0":
                System.out.println("Exiting demo...");
                return false;
            default:
                System.out.println("Invalid option. Please try again.");
        }
        return true;
    }
}