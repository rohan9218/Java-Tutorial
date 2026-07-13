package string;

import java.util.Scanner;

public class MethodsOfString {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
       // System.out.print("Enter The String: ");
        String name = "Rohan";
       // String name= scanner.nextLine();
        System.out.println("Entered string is: "+name);

        // Finding the Length of the Entered String
        System.out.println("Length of the string: "+name.length());


//
//        // Entered string converted in to the Lower Case
//        System.out.println("String converted into Lover Case: "+name.toLowerCase());
//
//        // Entered string converted in to the Upper Case
//        System.out.println("String converted into Lover Case: "+name.toUpperCase());
//
//
//        // trim method are here
//        String TrimName = "        Rohan              ";
//        System.out.println(TrimName.trim());
//
//
//        // Sub String method are here
//        System.out.println(name.substring(2));
//
//        // Replace Method are here
//        System.out.println(name.replace("o","e"));
//
//        System.out.println(name.concat(" Desai"));
    }
}
