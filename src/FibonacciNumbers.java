import java.util.Arrays;

public class FibonacciNumbers {
    public static long[] numb = new long[105];
    public static long output;
    static void main(String[] args) {
        Arrays.fill(numb, -1);
        int n = 10;
        System.out.println(fibonacciRec(n));
        System.out.println(fibonacciIter(n));
    }


   public static long fibonacciRec(int n) {
        if (numb[n] != -1 ) return numb[n];
        if (n == 0) return 0;
        if (n == 1) return 1;
        output = fibonacciRec(n-1) + fibonacciRec(n-2);
        numb[n] = output;
        return output;
   }

   public static long fibonacciIter(int n) {
        long holder1 = 0;
        long holder2 = 1;
        for(int i = 0; i < n; i++) {
            long foo = holder2;
            holder2 = holder1 + holder2;
            holder1 = foo;
        }
        return holder1;
   }
}
