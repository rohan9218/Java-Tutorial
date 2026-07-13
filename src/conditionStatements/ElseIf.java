package conditionStatements;

import java.util.Scanner;

public class ElseIf {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.print("Enter the value of A: ");
        int A=scanner.nextInt();
        System.out.println("Entered Value is: "+A);
        if (A < 1) {
            System.out.println("Your age is teenage");
        } else if (A >= 18) {
            System.out.println("Your age is Adult");
                    }
        else {
            System.out.println("Please enter correct age");
        }
    }
}
