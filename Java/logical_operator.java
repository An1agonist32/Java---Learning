import java.util.Scanner;

public class logical_operator {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double temp;
        boolean isSunny;

        System.out.println("Enter the temperature: ");
        temp = scanner.nextDouble();

        System.out.println("It is sunny or cloudy?: ");
        isSunny = scanner.nextBoolean();

        if(temp <= 30 && temp >=0 && isSunny) {
            System.out.println("The weather is good");
            System.out.println("It is sunny outside");
        }
        else if(temp <= 30 && temp >= 0 && !isSunny) {
            System.out.println("The wether is good");
            System.out.println("IT is cloudy outside");
        }
        else if(temp > 30 || temp < 0) {
            System.out.println("The weather is bad");

        }
    }
}
