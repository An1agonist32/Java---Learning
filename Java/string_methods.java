public class string_methods {
    public static void main(String [] args) {

        String name = "Daksh Verma";
        char letter = name.charAt(0);
        int index = name.indexOf("e");  //It is case sensitive
        int lastIndex = name.lastIndexOf("o");

        //For upper case: name = name.toUpperCase();
        //For lower case: name = name.toLowerCase();
        //Remove white space: name.trim();
        //To replace: name = name.replace("o", "a");

        int length = name.length();
        
        System.out.println(length);
        System.out.println(letter);
        System.out.println(index);
        System.out.println(lastIndex);
        System.out.println(name.isEmpty());
    }
}
