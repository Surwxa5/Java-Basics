//multiplication of a number .....
package Loops;
import java.util.Scanner;
public class Multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int number = Integer.parseInt(sc.nextLine());
        for(int i=1;i<=10;i++){
            System.out.println(number+"*"+i +"="+number*i);
        }

    }
}
