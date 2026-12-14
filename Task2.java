import java.util.Scanner;
public class Task2 {
    static int callCount = 0;

    public static int findMax(int[] arr, int n) {
        callCount++;
        if (n == 1) {
            return arr[0];
        }
        int biggest = findMax(arr, n - 1);

        if (arr[n - 1] > biggest) {
            return arr[n - 1];
        } else {
            return biggest;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int result = findMax(arr, n);
        System.out.println("Result: " + result);
        System.out.println("Calls: " + callCount);
    }
}
