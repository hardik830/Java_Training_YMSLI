public class Fibonacci {
    public static void main(String[] args) {
         int N = 20;
        long[] fib = new long[N];
        fib[0] = 1;
        fib[1] = 1;
        for (int i = 2; i < N; i++) {
            fib[i] = fib[i-1] + fib[i-2];
        }
        System.out.print("The 20 Fibonacci numbers are:\n");
        long sum = 0;
        for (int i = 0; i < N; i++) {
            System.out.print(fib[i] + " ");
            sum += fib[i];
        }
        System.out.println("\nAverage: " + (sum / 20.0));
    }
}