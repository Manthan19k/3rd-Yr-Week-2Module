import java.util.Scanner;

public class P04_InsertionSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of response times
        int n = sc.nextInt();

        // Create array
        int[] responseTime = new int[n];

        // Read response times
        for (int i = 0; i < n; i++) {
            responseTime[i] = sc.nextInt();
        }

        // Insertion Sort
        for (int i = 1; i < n; i++) {

            int key = responseTime[i];
            int j = i - 1;

            while (j >= 0 && responseTime[j] > key) {
                responseTime[j + 1] = responseTime[j];
                j--;
            }

            responseTime[j + 1] = key;
        }

        // Display sorted response times
        for (int i = 0; i < n; i++) {
            System.out.print(responseTime[i] + " ");
        }

        sc.close();
    }
}