package Methods;

import java.util.Scanner;

public class MethodOverloading {
    static void foo(){
        System.out.println("Without any Passing Parameters");
    }

    static  void foo(int a){
        System.out.println("With one Parameter Passing: "+a);

    }

    static  void foo(int x,int y){
        int c;

        c= x  * y;
        System.out.println("With Multiple Parameters Passing: "+ c);


    }


    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

//        foo();
//        System.out.print("Pass the one parameter: ");
//        int a = scanner.nextInt();
//        foo(a);

        System.out.print("Pass the First Parameters: ");
        int x = scanner.nextInt();
        System.out.print("Pass the Second parameter: ");
        int y = scanner.nextInt();
        foo(x,y);

    }
}
