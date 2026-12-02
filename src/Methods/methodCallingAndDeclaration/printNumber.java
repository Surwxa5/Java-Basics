package Methods.methodCallingAndDeclaration;

public class printNumber {
    static void printNumber(){
        for(int i =1;i<=5;i++){
            System.out.println(i);
        }
    }
    static  void printEvenNumber(){
        for(int i = 1;i<=10;i++) {
            if(i%2==0){
                System.out.println("even number"+i);
            }
        }
    }
    public static void main(String[] args) {
        printNumber();
        printEvenNumber();
    }
}
