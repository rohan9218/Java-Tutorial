import java.util.Scanner;

public class FirstPracticeSet {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Calculate the Student Percentage ");

        System.out.print("Enter The English Marks: ");
        int en= scanner.nextInt();

        System.out.print("Enter The Hindi Marks: ");
        int hn= scanner.nextInt();

        System.out.print("Enter The Marathi Marks: ");
        int mr= scanner.nextInt();

        System.out.print("Enter The Maths Marks: ");
        int ma= scanner.nextInt();

        System.out.print("Enter The Science: ");
        int sc= scanner.nextInt();

        int per=en + hn + mr + ma + sc;
        System.out.println("Total Percentage is: "+ per);

        int percent= per/5;
        System.out.println("Total Percentage is: "+ percent);

//        if (percent > 80) {
//            System.out.println("Student get A Grade");
//        } else if (percent < 60) {
//            System.out.println("Student are not capable for next year:");
//        }
//       else {
//            System.out.println("Student get good percentage");
//        }

    }
}
