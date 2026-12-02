package Methods.withParameter;

public class studentDetail {

    static void students(String name,int age,char grade){
        System.out.println("My name is :" + name);
        System.out.println("age " + age);
        System.out.println("Grade" + grade);
    }

    public static void main(String[] args) {
        students("Shya",20,'A');
    }
}
