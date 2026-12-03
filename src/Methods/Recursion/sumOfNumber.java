package Methods.Recursion;

public class sumOfNumber {
    static int sumNumber(int number){

    if(number>10)
    {
        return 0;
    }

        return number+sumNumber(number+1);

    }
    public static void main(String[] args) {
        int finalResult = sumNumber(1);
        System.out.println(finalResult);
    }
}
