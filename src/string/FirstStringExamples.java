package string;

import java.util.Scanner;

public class FirstStringExamples {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter the First Name :");
//       String st= scanner.nextLine();
//        System.out.print("Enter the Last Name :");
//       String ts= scanner.nextLine();
//        System.out.println("First Name is: "+st);
//        System.out.println("Last Name is: "+ts);
        System.out.println("Enter the value of A: ");
        int a=scanner.nextInt();
        System.out.println("Enter the value of B: ");
        float b = scanner.nextFloat();
        System.out.printf("The value of %d is the not match to the value of %f",a,b);




    }
}
