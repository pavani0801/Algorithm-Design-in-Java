/*
 * file: LCS.java
 * author:Pavani
 * course: CMPT 435
 * assignment: Extra Credit 2
 *Date:-13-11-2024
 * This file contains the skeleton code of
 * LCS
 */
public class LCS {

    public static int LongestCommonSubsequence(char[] X, char[] Y) {
        /* Input: two char arrays X and Y
		Output: length of longest common subsequence for X and Y
		A dynamic programming solution expected
		Feel free to change the return type and the parameters
	*/
        int n = X.length;
        int m = Y.length;

        // Create a 2D array L to store lengths of longest common subsequence
        int[][] L = new int[n + 1][m + 1];

        // Initialize base cases in DP table (L[i][0] = 0 and L[0][j] = 0)
        for (int i = 0; i <n; i++) {
            L[i][0] = 0;
        }
        for (int j = 0; j <m; j++) {
            L[0][j] = 0;
        }

        // Fill the DP table based on conditions provided
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (X[i - 1] == Y[j - 1]) {
                    L[i][j] = L[i - 1][j - 1] + 1; // Match case
                } else {
                    L[i][j] = Math.max(L[i - 1][j], L[i][j - 1]); // No match case
                }
            }
        }

        // Return the length of the longest common subsequence
        return L[n][m];
    }

    public static void main(String[] args) {
        // Test case
        String s1 = "abcdefg";
        String s2 = "xzackdfwgh";

        char[] X = s1.toCharArray();
        char[] Y = s2.toCharArray();

        System.out.println("Length of LCS is " + LongestCommonSubsequence(X, Y));
        // Expected output: 5
    }
}