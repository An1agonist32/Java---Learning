import java.util.Scanner;

public class If_statements {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        //GROUP 1
        if(name.isEmpty()) {
            System.out.println("You didn't enter your name");
        }
        else{
            System.out.println("Hello " + name + "!");
        }

        //GROUP 2
        if(age >= 65) {
            System.out.println("You are senior!");
        }
        else if(age >= 18) {
            System.out.println("You are adult");
        }
        else if(age < 0) {
        System.out.println("You haven't been born yet");
        }
        else if(age == 0) {
            System.out.println("You are a new born");
        }
        else {
            System.out.println("You are a child!");
        }

        scanner.close();
    }
}