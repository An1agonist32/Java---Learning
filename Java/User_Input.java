import java.util.Scanner;

public class User_Input {
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        scanner.nextLine();

        System.out.println("Enter you age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Hello " + name + "!");
        System.out.println("Your age is " + age);

        scanner.close();
    }
}