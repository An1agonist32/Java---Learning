import java.util.Scanner;

public class substrings {
    public static void main(String[] args) {
        //Use to extract a portion of a string.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your email id: ");
        String email = scanner.nextLine();

        if(email.contains("@")) {

            String username = email.substring(0,email.indexOf("@"));
            String domain = email.substring(email.indexOf("@") + 1);

            System.out.println("Your username is: " + username);
            System.out.println("Your domain is: " + domain);
        }

        else{
            System.out.println("Emails must contain '@'' ");
        }

        scanner.close();
    }
}