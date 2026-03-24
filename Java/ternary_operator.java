public class ternary_operator {
    public static void main(String[] args) {

        int income = 60000;

        //Varialbe = (condition) ? ifTrue : ifFalse
        double taxRate = (income >= 40000) ? 0.25 : 0.15;

        System.out.println(taxRate);
    }
}
