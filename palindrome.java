package Methods;

import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = n;
        int count = 0;

        while (n > 0) {
            int rem = n % 10;
            n = n / 10;
            count = count * 10 + rem;
        }
        System.out.println(count);

        if (count == t) {
            System.out.println("number is palindrome");
        } else {
            System.out.println("number is not a palindrome");
        }
    }
}
