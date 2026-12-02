package Loops;

import java.util.Scanner;

public class doWhileLoop_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String correctPassword = "java123";
        String password = "";
        int i=0;
        do{
            System.out.println("Enter a password");
             password = sc.nextLine();
            if(password.equals(correctPassword)){
                System.out.println("login successfully !");
                break;
            }
            else{
                System.out.println("wrong again");
            }

        }  while (!password.equals(correctPassword));
    }
}
