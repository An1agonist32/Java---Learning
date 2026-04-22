import java.util.Scanner;

public class BankingProgram {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        
        double balance = 0;
        boolean isRunning = true;
        int choice;

        while(isRunning) {
            System.out.println("***************");
            System.out.println("BANKING PROGRAM");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("***************");

            System.out.println("Enter your choice (1-4): ");
            
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            }
            else{
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue;
            }
        
            switch(choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance - withdraw(balance);
                case 4 -> isRunning = false;
                default   -> System.out.println("INVALID CHOICE");
            }
        }

        System.out.println("---------------------------");
        System.out.println("Thank you! Have a nice day!");
        System.out.println("---------------------------");

        scanner.close();
    }
    
    static void showBalance(double balance) { 
        System.out.printf("₹%.2f\n", balance);

    }
    static double deposit() {
        
        double amount;

        System.out.println("Enter the deposit amount: ");
        if (scanner.hasNextDouble()) {
            amount = scanner.nextDouble();
        } else {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // clear invalid input
            return 0;
        }
        
        if(amount < 0) {
            System.out.println("Amount cannot be negative");
            return 0;
        }
        else {
            return amount;
        }
    }

    static double withdraw(double balance) {

        double amount;

        System.out.println("Enter amount to be withdrawn");
        if (scanner.hasNextDouble()) {
            amount = scanner.nextDouble();
        } else {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // clear invalid input
            return 0;
        }

        if(amount > balance) {
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        }
        else if(amount < 0) {
            System.out.println("Amount can't be negative");
            return 0;
        }
        else {
            return amount;
        }
    }
}
