import java.util.Scanner;

public class enhanced_switch {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        String Day;
        
        System.out.println("What is today's day?: ");
        Day = scanner.nextLine();

        switch(Day) { 
            case "Monday" -> System.out.println("It is a weekday");
            case "Tuesday" -> System.out.println("It is a weekday");
            case "Wednesday" -> System.out.println("It is a weekday");
            case "Thursday" -> System.out.println("It is a weekday");
            case "Friday" -> System.out.println("It is a weekday");
            case "Saturday" -> System.out.println("It is the weekend");
            case "Sunday" -> System.out.println("It is the weekend");

            default -> System.out.println(Day + " is not a day"); //Works as else statement


            /*Also can do this:
            case "Monday", "Tuesday", "Wednesday", "Thrusday", "Friday" -> 
                    System.out.println("It is a weekday");
            case "Saturday", "Sunday" ->
                    System.out.println("It is the weekday");
            default -> System.out.println(Day + " is not a day");
            */

            
        }
    }
}
