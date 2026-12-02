
// print from 1 to 20 and calculate the sum of all the even numbers.
package Loops;

public class forLoop_2 {
    public static void main(String[] args) {
        int sum = 0;
    int num=20;
    for(int i = 1;i<=20;i++){
        if(i%2==0){
            sum = sum +i;

        }

    }
        System.out.println("The sum fo all the even number is "+sum);

    }
}
