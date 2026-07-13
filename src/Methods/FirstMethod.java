package Methods;

public class FirstMethod {
    static  int sum(int a,int b){
        int c;
        c= a + b;
        return  c;
    }
    public static void main(String[] args) {
        int z;
//        z = sum(2,5);
//        System.out.println(z);


        // Method Calling
        FirstMethod fm = new FirstMethod();
        z= fm.sum(5,4);
        System.out.println(z);

    }
}
