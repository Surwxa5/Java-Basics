package Loops;

public class breakContinue {
    public static void main(String[] args) {
        for(int i =1;i<=20;i++){
            if(i==15){
                break;
            }
            else  if (i%3==0){
               continue;
            }
            else {
                System.out.println(i);
            }
        }
    }
}
