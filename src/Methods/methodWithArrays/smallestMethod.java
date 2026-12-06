package Methods.methodWithArrays;

public class smallestMethod {
    static int findSmallest(int[]numbers){
        int smallest = numbers[0];
        for(int i =1;i<numbers.length;i++){
            if(numbers[i]<smallest)
            {
                smallest= numbers[i];
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int [] numbers = {10,45,20,80,30};
        int result = findSmallest(numbers);
        System.out.println(result);
    }
}
