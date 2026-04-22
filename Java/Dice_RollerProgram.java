import java.util.Random;
import java.util.Scanner;

public class Dice_RollerProgram {
    public static void main(String[] args) {
        
       Scanner scanner = new Scanner(System.in);
       Random random = new Random();
       
       int NumOfDice;
       int total = 0;

       System.out.print("Enter the # of dice to roll: ");
       NumOfDice = scanner.nextInt();

       if(NumOfDice > 0) {
        System.out.println("You roll the dice");

            for(int i = 0; i < NumOfDice; i++){
                int roll = random.nextInt(1,7);
                printDie(roll);
                System.out.println("You rolled: " + roll);
                total += roll;
            }
            System.out.println("Total: " + total);
       }
       else {
        System.out.println("# of dice must be greather than 0");
       }
       scanner.close();
          // Display ASCII of Dice
    }
    static void printDie(int roll) {

        String dice1 = """
                 ---------
                |         |
                |    ●    |
                |         |
                 ---------
                """;

        String dice2 = """
                 ---------
                |  ●      |
                |         |
                |      ●  |
                 ---------
                """;

        String dice3= """
                 ---------
                |  ●      |
                |    ●    |
                |      ●  |
                 ---------
                """;

         String dice4 = """
                 ---------
                |  ●   ●  |
                |         |
                |  ●   ●  |
                 ---------
                """;

        String dice5 = """
                 ---------
                |  ●   ●  |
                |    ●    |
                |  ●   ●  |
                 ---------
                """;

        String dice6 = """
                 ---------
                |  ●   ●  |
                |  ●   ●  |
                |  ●   ●  |
                 ---------
                """;

        switch(roll){
            case 1 -> System.out.println(dice1);
            case 2 -> System.out.println(dice2);
            case 3 -> System.out.println(dice3);
            case 4 -> System.out.println(dice4);
            case 5 -> System.out.println(dice5);
            case 6 -> System.out.println(dice6);
            default -> System.out.println("Invalid Roll / Error Occured");
        }
    }
}