package Methods.Recursion;

public class factorial {
    static int factorialNum(int num) {
        if (num == 1) {
            return 1;
        }
        return num*factorialNum(num -1);
    }
    public static void main(String[] args) {
        int result = factorialNum(5);
        System.out.println(result);
    }
}
