public class BreakAndContinue {
    public static void main(String[] args) {
       
        //Break = Breaks the loop
        //Continue = Skip the current iteration of a loop

        for(int i = 0; i < 10; i++){

            if(i == 5){
                break;
            }
            System.out.println(i + " ");
        }
    }
}
