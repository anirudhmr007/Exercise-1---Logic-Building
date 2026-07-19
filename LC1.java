import java.util.Scanner;
//ANIRUDH M R URK23CS1274
public class LC1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of X: ");
        int X = sc.nextInt();

        System.out.print("Enter value of Y: ");
        int Y = sc.nextInt();

        int T;

        System.out.println("\nBefore swapping:");
        System.out.println("X = " + X);
        System.out.println("Y = " + Y);

        T = Y;

        Y = X;

        X = T;

        System.out.println("\nAfter swapping:");
        System.out.println("X = " + X);
        System.out.println("Y = " + Y);

        sc.close();
    }
}