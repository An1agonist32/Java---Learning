import java.util.Scanner;

public class while_loops {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        String response = "";

        while(!response.equals("Q")) {
            System.out.print("You are currently playing a game: ");
            System.out.println("If you want to quit the game press Q");
            response = scanner.next().toUpperCase();
        }

        System.out.println("You have quit the game");

        scanner.close();
    }
}
