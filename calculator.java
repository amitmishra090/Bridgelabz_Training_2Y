package Methods;

import java.util.*;

public class calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("a=");
        int a = sc.nextInt();
        System.out.print("b=");
        int b = sc.nextInt();
        System.out.print("symbol=");
        String c = sc.next();

        if(c.equals("+")){
            System.out.println(a+b);
        }
        else if(c.equals("-")){
            System.out.println(a-b);
        }
        else if(c.equals("*")){
            System.out.println(a*b);
        }
        else if(c.equals("/")){
            if(b == 0){
                System.out.println("Error: division by zero");
            }
            else{
                System.out.println(a/b);
            }
        }


        else{
            System.out.println("invalid operation");
        }

    }
}

