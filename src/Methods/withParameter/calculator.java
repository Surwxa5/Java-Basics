package Methods.withParameter;

public class calculator {
        // this is a parameter..
    static void Calculator(int num1 ,int num2){
        System.out.println("Addition: " + (num1+num2));
        System.out.println("Subtration: " +(num1-num2));
        System.out.println("Multiplication: " + (num1*num2));
        System.out.println("Division : " + (num1/num2));
    }
    public static void main(String[] args) {
        // this is a argument
        Calculator(20,10);
    }
}
