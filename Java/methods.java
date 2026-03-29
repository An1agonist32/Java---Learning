public class methods {
    public static void main(String[] args) {

    String name = "An1agonist";
    int age = 25;

    happyBirthday(name, age);

    }
    static void happyBirthday(String name, int age) {    //Not necessary that name assigned here to be same as before it can be different.
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dear %s!", name);
        System.out.printf("You are %d years old!", age);
        System.out.println("Happy Brithday to you!\n");
    }
}