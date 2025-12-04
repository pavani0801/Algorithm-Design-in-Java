/*
 * file: SubsetSumDP.java
 * author:Pavani
 * course: CMPT 435
 * assignment: Assignment 7
 *Date:-13-11-2024
 * This file contains the skeleton code of
 *SubsetSumDp.java
 */
public class SubsetSumDP {

    public static boolean subsetSum(int[] A, int x) {

        // Initialize the DP table with false
        boolean[][] Sum = new boolean[A.length + 1][x + 1];
        // Complete the function from here
        // Feel free to change the return type and parameters
        // Implement the dynamic programming Subset Sum Algorithm
        // Return true if there exists a subset in A with sum = x
        // Hint: Follow the pseudocode of subsetSum in the slides

        // Single loop for initializing base cases
        for (int i = 0; i <= A.length ;i++) {
                Sum[i][0] = true; // Sum[i][0] = true for all i, as a sum of 0 is achievable with an empty subset
            }
            for(int j=1;j<=x;j++){
                Sum[0][j]=true;
            }


        // Fill the DP table based on the pseudocode
        for (int i = 1; i <= A.length; i++) {
            for (int j = 1; j <= x; j++) {
                if (A[i - 1] > j) {
                    Sum[i][j] = Sum[i - 1][j];
                } else {
                    Sum[i][j] = Sum[i - 1][j - A[i - 1]] || Sum[i - 1][j];
                }
            }
        }

        // Return the final result which tells if we can make sum x with all elements
        return Sum[A.length][x];
    }

    public static void main(String[] args) {

        int[] A = {1, 3, 5, 2, 8};

        int x = 9;

        System.out.println("There exists a subset in A[] with sum = " + x + " : " + subsetSum(A, x));
        // Expected output: true
    }
}
