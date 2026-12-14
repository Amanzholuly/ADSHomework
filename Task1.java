import java.util.Scanner;
public class Task1 {
    static int callCount = 0;
    public static int sumDigits(long n, int b) {
        callCount++;
        if (n < 0) {
            n = -n;
        }
        if (n < b) {
            return (int) n;
        }
        return (int) (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int b = sc.nextInt();
        callCount = 0;
        int result = sumDigits(n, b);

        System.out.println("Result: " + result);
        System.out.println("Calls: " + callCount);
    }
}