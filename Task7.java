import java.util.Scanner;

public class Task7 {
    static int callCount = 0;

    public static void permute(String remaining, String current) {
        callCount++;
        if (remaining.isEmpty()) {
            System.out.print(current + " ");
            return;
        }
        pickEachChar(remaining, current, 0);
    }

    public static void pickEachChar(String remaining, String current, int index) {
        if (index == remaining.length()) {
            return;
        }
        char chosen = remaining.charAt(index);
        String nextRemaining = remaining.substring(0, index) + remaining.substring(index + 1);
        permute(nextRemaining, current + chosen);
        pickEachChar(remaining, current, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        permute(s, "");
        System.out.println();
        System.out.println("Calls: " + callCount);
    }
}