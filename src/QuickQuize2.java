import java.util.Scanner;

public class QuickQuize2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // First Quick Quiz Example
      /*  System.out.print("Enter The value of X: ");
        int X= scanner.nextInt();

        System.out.print("Enter the value of Y: ");
        int Y= scanner.nextInt();

        int expression= (X-Y)/2;

        System.out.println("The Expression are display like (X - Y ) / 2 ");
        System.out.print("The Expression result is: "+expression);

       */
        // Second Quick Quiz Example

//        System.out.print("Enter the value of A: ");
//        float A=scanner.nextFloat();
//
//        System.out.print("Enter the value of B: ");
//        float B=scanner.nextFloat();
//
//        System.out.print("Enter the value of C: ");
//        float C=scanner.nextFloat();
//
//        float ExpressionSecond = B * 2 - (4 * A * C )/ 2 * A;
//        System.out.println("Expression Value is : "+ExpressionSecond);

        // Third Quick Quiz Example

        System.out.print("Enter the Value of V: ");
        int V= scanner.nextInt();

        System.out.print("Enter the Value of U: ");
        int U= scanner.nextInt();

        int ExpressionThird = (V * V ) - (U * U);

        System.out.println("The Third Expression is : "+ ExpressionThird);

        int EXP= ExpressionThird * ExpressionThird;
        System.out.println("Square of Expression: "+ EXP);



    }
}
