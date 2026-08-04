package Methods;

import java.util.*;
public class sum_of_digits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        int count = 0;
        int c =0;

        while(x>0){
            int rem = x%10;
            x = x/10;
            count = count+rem;

            c++;
        }
        System.out.println(count);
        System.out.println(c);

    }


}
