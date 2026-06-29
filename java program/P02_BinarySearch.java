import java.util.Scanner;

public class P02_BinarySearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of log IDs
        int n = sc.nextInt();

        // Create array
        int[] logID = new int[n];

        // Read sorted log IDs
        for (int i = 0; i < n; i++) {
            logID[i] = sc.nextInt();
        }

        // Read target log ID
        int target = sc.nextInt();

        int low = 0;
        int high = n - 1;
        boolean found = false;

        // Binary Search
        while (low <= high) {

            int mid = (low + high) / 2;

            if (logID[mid] == target) {
                found = true;
                break;
            } else if (logID[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        // Display Result
        if (found) {
            System.out.println("Log Found");
        } else {
            System.out.println("Log Not Found");
        }

        sc.close();
    }
}