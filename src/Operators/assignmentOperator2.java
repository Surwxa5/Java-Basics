package Operators;

public class assignmentOperator2 {
    public static void main(String[] args) {
    int number = 20;
    int subtraction = number-=10;
        System.out.println("The subtraction is : "+ subtraction);
        int multiplication = number *=10;
        System.out.println("The multiplication is: " + multiplication);
        int divide = number /= 10;
        System.out.println("The divide is:" + divide);
    }
}
