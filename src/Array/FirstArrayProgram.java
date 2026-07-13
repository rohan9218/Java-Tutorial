package Array;

import java.util.Scanner;

public class FirstArrayProgram {
    public static void main(String[] args) {
        // First step to array Declare and then initialization
//        int [] marks;
//        marks = new int[5];
//        marks[0] = 100;
//        marks[1] = 90;
//        marks[2] = 80;
//        marks[3] = 70;
//        marks[4] = 60;
//        // when we display without any methods array index number type is compulsory
//        System.out.println(marks[3]);

        // Second step to array Declare and initialization in one line
//        int [] marks = new int[5];
//
//        marks[0] = 100;
//        marks[1] = 90;
//        marks[2] = 80;
//        marks[3] = 70;
//        marks[4] = 60;
//        System.out.println(marks[2]);

        // Third step to array Declare and initialization value direct
//        int [] marks = {100,20,30,40,50};
//        System.out.println(marks[4]);

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter Elements in array: ");
        //int [] arr = new int[5] ;
        int [] arr= {10,20 ,30,40,50} ;
        // finding length of an array
//        System.out.println("The Length of an array: "+arr.length);
//
//        System.out.println("Array Display using for loop");
//        for (int i = 0; i < arr.length;i++){
//            System.out.print(" "+arr[i]);
//        }


        // Array display using for each loop
        for (int element: arr){
            System.out.println(element);
        }

    }
}
