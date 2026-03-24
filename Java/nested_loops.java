import java.util.Scanner;

public class nested_loops {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int rows;
        int columns;
        int symbol;

        System.out.println("Enter the # of rows: ");
        rows = scanner.nextInt();

        System.out.println("Enter the # of columns: ");
        columns = scanner.nextInt();

        System.out.println("Enter the symbol to use: ");
        symbol = scanner.next().charAt(0);

        for(int i = 0; i < rows; i++) {
            for(int i = 0; i < columns; i ++) {
            System.out.print(symbol);
            }
        }
        scanner.close();
    }
}
