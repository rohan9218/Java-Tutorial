package conditionStatements;

import java.util.Scanner;

public class Positive_Negative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int a= scanner.nextInt();
        if (a > 0){
            System.out.println("Number is Positive : "+a);
        } else if (a < 0) {
            System.out.println("Number is Negative: "+a);

        } else {
            System.out.println("Number is Zero: "+a);
        }
    }
}
