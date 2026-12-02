package DecisionMaking;

import java.util.Scanner;

public class if_else_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a username:");
        String userName = sc.nextLine();

        System.out.println("Enter a password");
        String password = sc.nextLine();

    if(!userName.equals("admin")){
        System.out.println("username is incorrect");
    }

    else if (userName.equals("admin") && !password.equals("java123")){
        System.out.println("password is incorrect");
    }

    else{
        System.out.println("login successfully");
    }

    }
 }

