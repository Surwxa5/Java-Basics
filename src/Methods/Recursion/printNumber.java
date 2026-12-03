package Methods.Recursion;

public class printNumber {
    static void number(int number){
        if(number>10){
            return;
        }
        System.out.println(number);
        number(number+1);
    }
    public static void main(String[] args) {
        number(1);
    }
}
