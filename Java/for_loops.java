import java.util.Scanner;

public class for_loops {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter how many times you want to loop: ");
        int max = scanner.nextInt();

        for(int i = 0; i < max; i++) {
            System.out.println(i);
        }

        scanner.close();
    }
}