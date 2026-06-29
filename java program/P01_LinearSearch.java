import java.util.Scanner;

public class P01_LinearSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of transaction IDs
        int n = sc.nextInt();

        // Create array
        int[] transaction = new int[n];

        // Read transaction IDs
        for (int i = 0; i < n; i++) {
            transaction[i] = sc.nextInt();
        }

        // Read suspicious transaction ID
        int suspiciousID = sc.nextInt();

        // Linear Search
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (transaction[i] == suspiciousID) {
                found = true;
                break;
            }
        }

        // Display result
        if (found) {
            System.out.println("Fraud Transaction Found");
        } else {
            System.out.println("Transaction Not Found");
        }

        sc.close();
    }
}