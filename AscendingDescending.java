import java.util.Scanner;

public class AscendingDescending {

    // TODO 4: sort 3 integers ascending using swapping logic
    public static int[] sort3Ascending(int a, int b, int c) {
        if (a > b) { int t = a; a = b; b = t; }
        if (b > c) { int t = b; b = c; c = t; }
        if (a > b) { int t = a; a = b; b = t; }
        return new int[]{a, b, c};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TODO 1: Prompt
        System.out.print("Enter three integers separated by spaces: ");

        // TODO 2: Read three integers
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // TODO 3: Sort
        int[] sorted = sort3Ascending(a, b, c);

        // TODO 5: Ascending
        System.out.println("Ascending: " + sorted[0] + " " + sorted[1] + " " + sorted[2]);

        // TODO 6: Descending
        System.out.println("Descending: " + sorted[2] + " " + sorted[1] + " " + sorted[0]);

        sc.close();
    }
}
