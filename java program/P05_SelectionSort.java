import java.util.Scanner;

public class P05_SelectionSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of priority scores
        int n = sc.nextInt();

        // Create array
        int[] priority = new int[n];

        // Read priority scores
        for (int i = 0; i < n; i++) {
            priority[i] = sc.nextInt();
        }

        // Selection Sort
        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (priority[j] < priority[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = priority[i];
            priority[i] = priority[minIndex];
            priority[minIndex] = temp;
        }

        // Display sorted priority scores
        for (int i = 0; i < n; i++) {
            System.out.print(priority[i] + " ");
        }

        sc.close();
    }
}