package conditionStatements;

import java.util.Scanner;

public class IfElseCondition {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Value of A is: ");
        int A= scanner.nextInt();
        System.out.println("Entered Value is: "+A);
        if(A > 18 ){
            System.out.println("Age is valid");
        }
        else {
            System.out.println("Age is not valid");
        }
    }
}
