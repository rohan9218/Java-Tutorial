package conditionStatements;

import java.util.Scanner;

public class IfCondition {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the Number of A: ");
        int a= scanner.nextInt();
        if (a > 18) {
            System.out.println("Student Age is valid for admissions");
        }
    }
}
