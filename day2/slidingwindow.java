
//Problem statement: Given an array and an integer K, find the maximum sum of a contiguous subarray of size K.

import java.util.*;

public class slidingwindow {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Invalid K");
            return;
        }

        int sum = 0;

        // Calculate first window
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int maxSum = sum;

        // Slide the window
        for (int i = k; i < n; i++) {

            sum = sum + arr[i] - arr[i - k];

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println(maxSum);
    }
}
