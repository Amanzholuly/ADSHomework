import java.util.Scanner;

public class Task3 {
    static int callCount1 = 0;
    static int callCount2 = 0;
    public static long modFunctionFirst(long a, long n, long m) {
        callCount1++;
        if (n == 0) {
            return 1 % m;
        }
        return ((a % m) * modFunctionFirst(a, n - 1, m)) % m;
    }
    public static long modFunctionSecond(long a, long n, long m) {
        callCount2++;
        if (n == 0) {
            return 1 % m;
        }

        long half = modFunctionSecond(a, n / 2, m);
        long halfSquared = (half * half) % m;

        if (n % 2 == 0) {
            return halfSquared;
        } else {
            return (halfSquared * (a % m)) % m;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        long result1 = modFunctionFirst(a, n, m);
        System.out.println("First result: " + result1);
        System.out.println("First calls: " + callCount1);

        long result2 = modFunctionSecond(a, n, m);
        System.out.println("Second result: " + result2);
        System.out.println("Second calls: " + callCount2);
    }
}