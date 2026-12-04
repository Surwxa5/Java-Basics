package Methods.methodWithArrays;

public class sumOfNumber {
    static int calculateSum(int[]number){
        int sum =0;
        for(int i = 1;i<number.length;i++){
            sum=sum+number[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] number = {10,20,30,40,50};
        System.out.println(calculateSum(number));
    }
}
