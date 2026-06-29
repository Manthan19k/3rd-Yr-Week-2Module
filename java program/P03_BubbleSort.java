import java.util.Scanner;

public class P03_BubbleSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of salaries
        int n = sc.nextInt();

        // Create array
        int[] salary = new int[n];

        // Read salaries
        for (int i = 0; i < n; i++) {
            salary[i] = sc.nextInt();
        }

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (salary[j] > salary[j + 1]) {

                    int temp = salary[j];
                    salary[j] = salary[j + 1];
                    salary[j + 1] = temp;
                }
            }
        }

        // Display sorted salaries
        for (int i = 0; i < n; i++) {
            System.out.print(salary[i] + " ");
        }

        sc.close();
    }
}