public class printf {
    public static void main(String[] args) {
        String name = "Spongebob";
        char firstLetter = 'S';
        double height = 60.5;
        boolean isEmployed = true;

        System.out.println(); // <-- Different types of data types cannot be used in single print command
        System.out.printf("Hello %s", name); // <-- method used to format output
    }
}
