package Methods.methodWithArrays;

import java.util.Arrays;

public class evenNumbersCount {
    static int findEvenNumbers(int[]numbers){
        int[]evenNumbers;
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]%2==0){
                 Arrays.stream(numbers).count();
            }
        }
        return numbers;
    }
    public static void main(String[] args) {
        int[] numbers = {2,3,4,5,6,7,8,9,10};
        int total = findEvenNumbers(numbers);
        System.out.println(total);
    }
}
