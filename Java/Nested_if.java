public class Nested_if {
    public static void main(String[] args) {
        
        //Discount calculator 
        boolean isStudent = true;
        boolean isSenior = true;
        double price = 9.99;

        if(isStudent) {  //By default it is true
            if(isSenior){
                System.out.println("You get a senior discount of 20%");
                System.out.println("You get a student discount of 10% ");
                price *= 0.7;
            }
            else{
                System.out.println("You get a student discount of 10%");
                price = 0.9;
            }
        }
        else {
            if(isSenior) {
                System.out.println("You get a senior discount 20%");
                price *= 0.8;
            }
            else{
                price *= 1;
            }
            price *= 1;
        }

        System.out.printf("The price of a ticket is: ₹%.2f", price);

    }
}
