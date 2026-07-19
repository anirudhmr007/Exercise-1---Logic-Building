import java.util.Scanner;
//ANIRUDH M R URK23CS1274
public class LC5_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] array = new int[5];

        System.out.println("Enter 5 integers:");
        for (int i = 0; i < 5; i++) {
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4 - i; j++) {
                if (array[j] > array[j + 1]) {                   
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

        System.out.println("Array in Ascending Order:");
        for (int i = 0; i < 5; i++) {
            System.out.print(array[i] + " ");
        }

        sc.close();
    }
}