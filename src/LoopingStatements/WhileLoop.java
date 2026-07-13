package LoopingStatements;

import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the Range Start number: ");
        int a= scanner.nextInt();
//        System.out.println("Enter the range of last number: ");
//        int b= scanner.nextInt();
        while (a<=200){
            System.out.println("The values are: "+a);
            a++;
        }
    }
}
