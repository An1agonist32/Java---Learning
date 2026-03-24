import java.util.Scanner;
public class Shopping_Cart {
    public static void main(String[] args) {
        
        //Shopping Cart Program

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '₹';
        double total;
    
        System.out.print("What item would you like to buy: ");
        item = scanner.nextLine();

        System.out.print("What is the price for the each?: ");
        price = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("How many would you like: ");
        quantity = scanner.nextInt();
        scanner.nextLine();

        total = price * quantity;

        System.out.println("\n You have bought " + quantity + " " + item + "/s" );
        System.out.println("Your total is " + currency + total);

        scanner.close();

    }
}