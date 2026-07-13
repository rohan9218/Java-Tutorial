package Methods;

class Employee{
    private int id;
    private String name;

    public int getid(int n){
        return n;
    }
    public int setId(){
        System.out.println();
        return setId();
    }


}

public class Chapter_9_QuickQuiz {
    public static void main(String[] args) {
        Employee em= new Employee();
        em.getid(9218);
        System.out.println(em.setId());

    }
}
