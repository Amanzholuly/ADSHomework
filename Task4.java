// Write a recursive function G(n) with G(0) = p, G(1) = q,
//G(n) = G(n−1) + G(n−2), without storing results.
//Input Output
//p=0 q=1 n=10 55 (calls: 177)
//p=2 q=5 n=10 343 (calls: 177)

//Print G(20) for p = 0, q = 1 and for p = 2, q = 5. Draw by hand the tree of calls
//for G(5) (add a photo to the report). Measure the number of calls for n = 5, 10,
//15, 20. How does it grow, and why? How could the function be made faster?


import java.util.Scanner;
public class Task4 {
    static int callCount = 0;
    public static long G(int n, long p, long q) {
        callCount++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return G(n - 1, p, q) + G(n - 2, p, q);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();

        long result = G(n, p, q);
        System.out.println("Result: " + result);
        System.out.println("Calls: " + callCount);
    }
}
