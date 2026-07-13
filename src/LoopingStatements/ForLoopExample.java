package LoopingStatements;

import java.util.Scanner;

public class ForLoopExample {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
//        System.out.print("Enter the value of A: ");
//         int a = scanner.nextInt();
////        System.out.println("Enter multiplication number ");
////        int b = scanner.nextInt();
////        b = a * b ;
//        for ( a=1; a <=10;a++)
//        {
//            System.out.println("The table of Entered Number"+ a );
//        }

//        // Write a program to print first n odd number using a for loop
//        // odd number = 2 * n + 1 its formula
//        System.out.println("Enter the range of n: ");
//        int n= scanner.nextInt();
//        for (int i = 1; i <=n; i+=2){
//            System.out.println("The Odd Number is: "+ i );
//        }

        // Write a program to print first n natural number in reverse order
        // in this code some logical problem i am solve it letter
        System.out.println("Enter the range of n: ");
        int n= scanner.nextInt();
        for (int i = 0; i <=n; i++){
            System.out.println("The Odd Number is: "+ i  );
        }

    }
}
