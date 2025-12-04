/*
 * file: Problem1.java
 * author:Pavani
 * course: CMPT 435
 * assignment: 4
 *
 * This file contains the skeleton code of
 * Problem 1.
 */
public class Problem1 {

    // Recursive function to find the maximum difference, min element, and max element
    private int[] findMaxDiffRecursive(int[] A, int low, int high) {
        // Base case: If there's only one element, there's no valid difference
        if (low == high) {
            return new int[]{0, A[low], A[low]}; // Return {maxDiff, minElement, maxElement}
        }

        // Find the middle index
        int mid = (low + high) / 2;

        // Recursively solve for left and right halves
        int[] leftResult = findMaxDiffRecursive(A, low, mid);  // {maxDiff, minElement, maxElement} for left half
        int[] rightResult = findMaxDiffRecursive(A, mid + 1, high); // {maxDiff, minElement, maxElement} for right half

        // Maximum difference spanning both halves is rightMax - leftMin
        int spanningDiff = rightResult[2] - leftResult[1];

        // Find the maximum difference from the three options:
        int maxDiff = leftResult[0];
        if (rightResult[0] > maxDiff) {
            maxDiff = rightResult[0];
        }
        if (spanningDiff > maxDiff) {
            maxDiff = spanningDiff;
        }

        // Find the minimum element between both halves
        int minElement = leftResult[1];
        if (rightResult[1] < minElement) {
            minElement = rightResult[1];
        }

        // Find the maximum element between both halves
        int maxElement = leftResult[2];
        if (rightResult[2] > maxElement) {
            maxElement = rightResult[2];
        }

        // Return an array {maxDiff, minElement, maxElement}
        return new int[]{maxDiff, minElement, maxElement};
    }

    // Wrapper function to call the recursive method
    public int findMaxDiff(int[] A) {
        // Complete the method to find the maximum difference between points in A[] so that the larger value appears after the smaller value in A[]
        // Feel free to change the return type, parameters of the method
        // Full credit (30 points) will be awarded for a divide-and-conquer algorithm in O(n) time.
        // Algorithms that are NOT divide-and-conquer or slower than O(n) time will be scored out of 10 points.
        if (A.length < 2) {
            return 0; // If there are fewer than 2 elements, there's no valid difference
        }

        // Call the recursive function for the entire array
        return findMaxDiffRecursive(A, 0, A.length - 1)[0];  // Return only maxDiff
    }

    public static void main(String[] args) {
        Problem1 problem = new Problem1();

        // Test case 1
        int[] testArray1 = {2, 3, 10, 6, 4, 8, 1};
        System.out.println("Maximum difference: " + problem.findMaxDiff(testArray1));  // Output: 8

        // Test case 2
        int[] testArray2 = {7, 9, 1, 6, 3, 2};
        System.out.println("Maximum difference: " + problem.findMaxDiff(testArray2));  // Output: 5

        // Additional test cases
        int[] testArray3 = {-10, -3, 5, 0, -2, 12, -6};
        System.out.println("Maximum difference: " + problem.findMaxDiff(testArray3));  // Output: 22

        int[] testArray4 = {9, 7, 5, 3, 1};
        System.out.println("Maximum difference: " + problem.findMaxDiff(testArray4));  // Output: 0

        int[] testArray5 = {1, 2};
        System.out.println("Maximum difference: " + problem.findMaxDiff(testArray5));  // Output: 1
    }
}
