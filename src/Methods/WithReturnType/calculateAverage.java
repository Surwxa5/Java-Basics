package Methods.WithReturnType;

public class calculateAverage {
    static int Average(int num1,int num2,int num3,int num4,int num5){
        int result = num1+num2+num3+num4+num5;
        return result;
    }

    public static void main(String[] args) {
        int averageNum = Average(10,20,30,40,50);
        System.out.println(averageNum);
    }
}
