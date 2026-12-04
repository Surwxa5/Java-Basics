package Methods.methodWithArrays;


//using a for loop
public class main {
    static void printArray(int[] number){
        for (int i = 0;i<number.length;i++){
            System.out.println(number[i]);
        }

    }
    public static void main(String[] args) {
        int [] number = {10,20,30,40,50};
        printArray(number);
    }
}


//using a for each loop
/*
public class main{
        static void printArray(int[] number){
        for(int num:numbers)
            System.out.println(num);
        }
    public static void main (String[] args){
    int [] number = {10,20,30,40,50};
    printArray(number);
}


 */