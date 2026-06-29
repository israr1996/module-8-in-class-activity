import java.util.Scanner;

public class EvenOdd {

    // TODO 3: returns true when n is even, otherwise false
    public static boolean isEven(int n) {
        return (n % 2 == 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TODO 1: Prompt the user
        System.out.print("Enter an integer: ");

        // TODO 2: Read the integer
        int num = sc.nextInt();

        // TODO 4: Display whether even or odd
        if (isEven(num)) {
            System.out.println(num + " is even.");
        } else {
            System.out.println(num + " is odd.");
        }

        sc.close();
    }
}
