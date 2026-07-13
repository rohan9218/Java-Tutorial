package conditionStatements;

import java.util.Scanner;

public class MaximumNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first Number: ");
        int a= scanner.nextInt();

        System.out.println("Enter the Second Number: ");
        int b = scanner.nextInt();

        if (a > b){
            System.out.println("Maximum Number is: "+a);

        }
        else {
            System.out.println("Maximum Number is: "+b);
        }
    }
}
