/*
 * file: ContiguousSumDP.java
 * author:Pavani
 * course: CMPT 435
 * assignment: Assignment 7
 *Date:-13-11-2024
 * This file contains the skeleton code of
 * ContiguousSumDP.
 */
public class ContiguousSumDP {

    public static int MaximumSumContSubsequence(int[] A) {
        if (A.length == 0) return 0;

        // Initialize the Local_maximum array to store the max sum at each index
        int[] Local_maximum = new int[A.length];
        Local_maximum[0] = A[0];
        int maxSum = A[0]; // Start with the first element as the max sum
        // Complete the function from here
        // Feel free to change the return type and parameters
        // Implement the dynamic programming Maximum Sum Contiguous Subsequence Algorithm
        // Return the maximum sum of contiguous subsequence in A[]

        // Fill the Local_maximum array based on the recurrence relation
        for (int i = 1; i < A.length; i++) {
            Local_maximum[i] = Math.max(A[i], A[i] + Local_maximum[i - 1]);
            maxSum = Math.max(maxSum, Local_maximum[i]); // Track the maximum sum
        }

        // Return the maximum value in the Local_maximum array
        return maxSum;
    }

    public static void main(String[] args) {
        int[] A = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("The maximum sum of contiguous subsequence in A[] = " + MaximumSumContSubsequence(A));
        // Expected output: 6, from the subarray [4, -1, 2, 1]
    }
}
