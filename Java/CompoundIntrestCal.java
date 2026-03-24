import java.util.Scanner;

public class CompoundIntrestCal {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double principle;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter. the principle: ");
        principle = scanner.nextDouble();

        System.out.print("Enter the intrest rate: ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter the number of times: ");
        timesCompounded = scanner.nextInt();

        System.out.print("Enter the # of years: ");
        years = scanner.nextInt();

        amount = principle * Math.pow(1 + rate / timesCompounded, timesCompounded * years);
        System.out.println("The amount after " + years + " is: ₹" + amount);
        System.out.printf("The amount after %d years is ₹%.2f", years, amount);
        scanner.close();
    }
}
