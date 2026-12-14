import java.util.Scanner;
public class Task6 {
    static int callCount = 0;
    public static void hanoi(int n, char from, char to, char aux) {
        if (n <= 0) {
            return;
        }

        callCount++;
        hanoi(n - 1, from, aux, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        hanoi(n - 1, aux, to, from);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        hanoi(n, 'A', 'C', 'B');
        System.out.println("Calls: " + callCount);
    }
}