import java.util.Scanner;
//ANIRUDH M R URK23CS1274
public class LC3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];
        int sum = 0;
        int count = 0;
        double average;

        System.out.println("Enter 10 integers:");
        for (int i = 0; i < 10; i++) {
            numbers[i] = sc.nextInt();
            sum += numbers[i];
        }

        average = (double) sum / 10;

        for (int i = 0; i < 10; i++) {
            if (numbers[i] < average) {
                count++;
            }
        }

        System.out.println("Average = " + average);
        System.out.println("Numbers less than average = " + count);

        sc.close();
    }
}