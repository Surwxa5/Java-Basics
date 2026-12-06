package Methods.methodWithArrays;

public class largestMethod {
    static int findLargest(int[]numbers){
        int largest = numbers[0];
        for (int i =1;i<numbers.length;i++){
            if(numbers[i]>largest){
                largest = numbers[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
    int [] numbers = {10,45,20,80,30};
    int result = findLargest(numbers);
        System.out.println(result);
    }
}
