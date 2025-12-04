 /*
  * file: ThreewayMergeSort.java
  * author:Pavani Parasuramuni
  * course: CMPT 435
  * assignment: 6
  *Date:- 05-11-2024
  * This file contains the skeleton code of
  * Problem 1.
  */

import java.util.Arrays;

public class ThreewayMergeSort {

    public static void main(String[] args) {
        int[] A = new int[] {3, 9, 10, 1, 8, 7, 5, 2};
        MergeSort3way(A);
        System.out.print(Arrays.toString(A));
        // Expected output: [1, 2, 3, 5, 7, 8, 9, 10]
    }

    public static void MergeSort3way(int[] A) {
        /*
		Implement 3-way MergeSort in Java.
		Input: A[]
		Output: a SORTED A[]
		Requirement:
		Instead of splitting the array into two halves,
		split it into three thirds.
		Then recursively sort each third and merge them.
		*/
        // Complete the code from here
        // Helper function to initiate the recursive sort
        if (A == null || A.length == 0) {
            return;
        }
        int[] temp = new int[A.length];
        MergeSort3wayHelper(A, 0, A.length - 1, temp);
    }

    private static void MergeSort3wayHelper(int[] A, int start, int end, int[] temp) {
        // Base case: If the subarray has 1 or 0 elements, it is already sorted
        if (start >= end) {
            return;
        }

        // Calculate thirds
        int thirdLength = (end - start + 1) / 3;
        int remainder = (end - start + 1) % 3;

        int mid1 = start + thirdLength;
        int mid2 = mid1 + thirdLength + (remainder > 0 ? 1 : 0);

        // Recursively sort the three parts
        MergeSort3wayHelper(A, start, mid1 - 1, temp);
        MergeSort3wayHelper(A, mid1, mid2 - 1, temp);
        MergeSort3wayHelper(A, mid2, end, temp);

        // Merge the sorted parts
        merge(A, start, mid1, mid2, end, temp);
    }

    private static void merge(int[] A, int start, int mid1, int mid2, int end, int[] temp) {
        int i = start, j = mid1, k = mid2, m = start;

        // Merging the three sections
        while (i < mid1 && j < mid2 && k <= end) {
            if (A[i] <= A[j] && A[i] <= A[k]) {
                temp[m++] = A[i++];
            } else if (A[j] <= A[i] && A[j] <= A[k]) {
                temp[m++] = A[j++];
            } else {
                temp[m++] = A[k++];
            }
        }

        // Merge remaining elements of the first and second sections
        while (i < mid1 && j < mid2) {
            temp[m++] = A[i] <= A[j] ? A[i++] : A[j++];
        }

        // Merge remaining elements of the second and third sections
        while (j < mid2 && k <= end) {
            temp[m++] = A[j] <= A[k] ? A[j++] : A[k++];
        }

        // Merge remaining elements of the first and third sections
        while (i < mid1 && k <= end) {
            temp[m++] = A[i] <= A[k] ? A[i++] : A[k++];
        }

        // Copy any remaining elements from each section
        while (i < mid1) {
            temp[m++] = A[i++];
        }

        while (j < mid2) {
            temp[m++] = A[j++];
        }

        while (k <= end) {
            temp[m++] = A[k++];
        }

        // Manually copy the merged elements back to the original array
        for (int n = start; n <= end; n++) {
            A[n] = temp[n];
        }
    }
}
