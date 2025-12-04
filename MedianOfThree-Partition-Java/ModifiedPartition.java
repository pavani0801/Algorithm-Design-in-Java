/*
 * file: ModifiedPartition.java
 * author:Pavani
 * course: CMPT 435
 * assignment: Extra Credit 1
 *Date:-05-11-2024
 * This file contains the skeleton code of
 * ModifiedPartition.
 */
import java.util.Random;

public class ModifiedPartition {

    // Helper function to swap two elements in the array
    public static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

    // Helper function to find the median of three elements
    public static int findMedian(int[] A, int i, int j, int k) {
        if ((A[i] > A[j] && A[i] < A[k]) || (A[i] < A[j] && A[i] > A[k])) {
            return i;
        } else if ((A[j] > A[i] && A[j] < A[k]) || (A[j] < A[i] && A[j] > A[k])) {
            return j;
        } else {
            return k;
        }
    }

    // The modified partition function
    public static int Partition(int[] A, int s, int e) {
        //Instead of letting the first element be the pivot,
        //select 3 elements randomly in the input array,
        //then find the median of the 3 elements and use it as the pivot.
        //During this process, output(print) the 3 elements selected, and //the element finally selected as the pivot.
        //Complete the function
        //Feel free to change the return type and parameters

        // Randomly select three distinct elements from the array
        Random rand = new Random();
        int i = rand.nextInt(e - s + 1) + s;  // Random index in the range [s, e]
        int j = rand.nextInt(e - s + 1) + s;
        while (j == i) {
            j = rand.nextInt(e - s + 1) + s; // Ensure i and j are different
        }
        int k = rand.nextInt(e - s + 1) + s;
        while (k == i || k == j) {
            k = rand.nextInt(e - s + 1) + s; // Ensure k is different from i and j
        }

        // Output the three randomly selected elements
        System.out.println("Selected elements: " + A[i] + ", " + A[j] + ", " + A[k]);

        // Find the median of the three elements
        int medianIndex = findMedian(A, i, j, k);

        // Output the element selected as the pivot
        System.out.println("Pivot element is  " + A[medianIndex]);

        // Swap the median element to the front of the array (position s)
        swap(A, s, medianIndex);

        // Proceed with partitioning using the median as the pivot
        int pivot = A[s];
        i = s + 1;  // Set i to the index just after the pivot
        j = e;      // Set j to the last index

        // Perform the partitioning
        while (i <= j) {
            // Move i to the right as long as the element at i is less than the pivot
            while (i < e && A[i] < pivot) {
                i = i + 1;
            }

            // Move j to the left as long as the element at j is greater than or equal to the pivot
            while (j > s && A[j] >= pivot) {
                j = j - 1;
            }
            // If i >= j, break out of the loop (partitioning is done)
            if (i >= j)
                break;

            swap(A, i, j);
        }

        // Swap the pivot element back to its correct position
        swap(A, s, j);

        // Return the index of the pivot
        return j;
    }

    public static void main(String[] args) {
        // Test case
        int[] testarray1 = {17, 12, 6, 19, 23, 8, 5, 10};

        // Call the partition function
        Partition(testarray1, 0, testarray1.length - 1);

        // Output the array after partitioning
        System.out.println("\nArray after partitioning:");
        for (int i = 0; i < testarray1.length; i++) {
            System.out.print(testarray1[i] + " ");
        }
    }
}