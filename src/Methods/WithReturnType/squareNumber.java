package Methods.WithReturnType;

public class squareNumber {
    static int square(int num){
        int result = num*num;
        return result;
    }
    public static void main(String[] args) {
        int squareNum = square(12);
        System.out.println(squareNum);
    }
}
