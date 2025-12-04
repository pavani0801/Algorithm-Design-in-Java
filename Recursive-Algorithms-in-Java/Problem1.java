/*
 * file: Problem1.java
 * author:Pavani Parasuramuni
 * course: CMPT 435
 * assignment: 3
 *date-02-10-2024
 * This file contains the skeleton code of
 * Problem 1.
 */

public class Problem1 {
    // Complete the method from here
    // Input: an array A[]
    // Output: the largest element in A[]
    // Full credits (30 points) will be awarded to a recursive methd without loop. A non-recursive method will be scored out of 10 points.
    // Feel free to change the function return type and the parameters


    // Recursive method to find the largest element in an array
    public static int largest(int[] A, int index) {
        // Base case: If there's only one element, return it
        if (index == 0) {
            return A[0];
        }

        // Recursive step: Compare current element with the largest of the rest
        int maxOfRest = largest(A, index - 1);

        // Return the larger of the current element or the max from the rest
        if (A[index] > maxOfRest) {
            return A[index];
        } else {
            return maxOfRest;
        }
    }

    public static void main(String[] args) {
        // Test the largest() method
        int[] testArray = {12, 25, 36, 85, 28};
        System.out.println("The largest element is: " + largest(testArray, testArray.length - 1));
        // Expected output: 85
    }
}
