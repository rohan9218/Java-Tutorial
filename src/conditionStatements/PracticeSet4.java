package conditionStatements;

import java.util.Scanner;

public class PracticeSet4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Question 1
       // System.out.print("Enter The Value of A: ");
//        int A= scanner.nextInt();
//        // we can not use "=" operator in condition either use "==" for equals if you are use
//        if (A = 11){
//            System.out.println("I am 11");
//        }
//        else {
//            System.out.println("I am not 11");
//        }

        // Question 2
        System.out.print("Enter the first Subject Marks: ");
        int sub1= scanner.nextInt();

        System.out.print("Enter the Second Subject Marks: ");
        int sub2= scanner.nextInt();

        System.out.print("Enter the Third Subject Marks: ");
        int sub3= scanner.nextInt();

        int Marks = (sub2 + sub1 + sub3) / 3;
        System.out.println("Percentage is: "+Marks);

        if (Marks > 35){
            System.out.println("You are Passed");
        } else if (Marks < 35) {
            System.out.println("You are not passed");

        }
//        else {
//            System.out.println("");
//        }
    }
}
