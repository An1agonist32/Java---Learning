import java.util.Scanner;

public class while_loop_do {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int age;

        System.out.println("Enter your age: ");
        age = scanner.nextInt();

        do { 
            System.out.println("Your age cant't be negative or empty");
            System.out.println("Enter your age: ");
        } while (age < 0);

        System.out.println("You are " + age + " years old");

        scanner.close();
    }
}

//Some issue with the code but you get the basic idea!