import java.util.Scanner;
//ANIRUDH M R URK23CS1274
public class LC5_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in Array 1: ");
        int m = sc.nextInt();
        int[] array1 = new int[m];
        System.out.println("Enter the elements of Array 1 (in ascending order):");
        for (int i = 0; i < m; i++) {
            array1[i] = sc.nextInt();
        }
        System.out.print("Enter the number of elements in Array 2: ");
        int n = sc.nextInt();
        int[] array2 = new int[n];
        System.out.println("Enter the elements of Array 2 (in ascending order):");
        for (int i = 0; i < n; i++) {
            array2[i] = sc.nextInt();
        }
        int[] array3 = new int[m + n];

        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {
            if (array1[i] <= array2[j]) {
                array3[k] = array1[i];
                i++;
            } else {
                array3[k] = array2[j];
                j++;
            }
            k++;
        }

        while (i < m) {
            array3[k] = array1[i];
            i++;
            k++;
        }

        while (j < n) {
            array3[k] = array2[j];
            j++;
            k++;
        }

        System.out.println("Merged Array:");
        for (i = 0; i < array3.length; i++) {
            System.out.print(array3[i] + " ");
        }

        sc.close();
    }
}