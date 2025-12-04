/*
 * file: Problem2.java
 * author:Pavani
 * course: CMPT 435
 * assignment: 4
 *
 * This file contains the skeleton code of
 * Problem 2.
 */

class Max2ndMax {
    int max;    // Maximum element
    int max2nd; // Second maximum element
}

public class Problem2 {

    public static Max2ndMax dcfindmax2ndmax(int[] A, int i, int j) {
        // Complete this method to find max and 2nd max in an array A
        // At most 3n/2-2 comparisons
        // Algorithms that make more comparisons than 3n/2-2 will be scored out of 10 points
        // Complete the code from here
        // Feel free to change method type, parameters

        Max2ndMax maxPair = new Max2ndMax(); // Renamed variable

        // Base case: If only one element
        if (i == j) {
            maxPair.max = A[i];
            maxPair.max2nd = A[i]; // No second max if only one element
            return maxPair;
        }

        // Base case: If only two elements
        if (i + 1 == j) {
            if (A[i] > A[j]) {
                maxPair.max = A[i];
                maxPair.max2nd = A[j];
            } else {
                maxPair.max = A[j];
                maxPair.max2nd = A[i];
            }
            return maxPair;
        }

        // Divide: Find the middle index
        int mid = (i + j) / 2;

        // Recursively find max and 2nd max in both halves
        Max2ndMax leftResult = dcfindmax2ndmax(A, i, mid);
        Max2ndMax rightResult = dcfindmax2ndmax(A, mid + 1, j);

        // Determine overall maximum
        if (leftResult.max > rightResult.max) {
            maxPair.max = leftResult.max;
            // Update second maximum
            maxPair.max2nd = (leftResult.max2nd > rightResult.max) ? leftResult.max2nd : rightResult.max; // Simplified comparison
        } else {
            maxPair.max = rightResult.max;
            // Update second maximum
            maxPair.max2nd = (rightResult.max2nd > leftResult.max) ? rightResult.max2nd : leftResult.max; // Simplified comparison
        }

        return maxPair;
    }

    public static void main(String[] args) {
        int[] givenarray = {100, 2, 3, 4, 5, 6, 7, 67, 2, 32};

        // Test your method
        Max2ndMax pair = new Max2ndMax();
        // Java does pass-by-value not by-reference
        // Therefore we create a class of Max2ndMax for max and 2ndmax pair
        pair = dcfindmax2ndmax(givenarray, 0, givenarray.length - 1);
        int max2nd = pair.max2nd;
        int max = pair.max;
        System.out.println("The max and 2nd max of the given array are " + max + " and " + max2nd + ".");
        // Your method should return 100 and 67
    }
}
