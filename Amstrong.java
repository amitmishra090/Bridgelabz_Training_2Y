package Methods;

public class Amstrong {
    public static int count(int n){
        int count=0;
        while(n>0){
            count++;
            n=n/10;
        }
        return count;
    }
    public static boolean armstrong(int n){
        int orig = n;
        int digs = count(n);
        int sum = 0;

        while (n > 0) {
            int dig = n % 10;
            sum += (int) Math.pow(dig, digs);
            n = n / 10;
        }

        return sum == orig;
    }
    public static void main(String[] args){
        int n = 153;
        System.out.println(armstrong(n));
    }
}
