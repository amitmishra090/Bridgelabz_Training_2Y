package Methods;

import java.util.*;
public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = 0;

        for(int i=2; i<n/2; i++){
            if(n%i == 0){
                 s=1;
                break;
            }}
            if(s==0){
                System.out.println("prime");
            }
            else if(s==1){
                System.out.println("not prime");
            }
        }
    }

