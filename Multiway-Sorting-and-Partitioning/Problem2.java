/*
 * file: Problem2.java
 * author:Pavani Parasuramuni
 * course: CMPT 435
 * assignment: 6
 *Date :- 05-11-2024
 * This file contains the skeleton code of
 * Problem 2.
 */
public class Problem2 {

    public static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

    // The original partition function
    public static int partition(int[] A, int s, int e) {
        int pivot = A[s];
        int i = s + 1;
        int j = e;

        while (i <= j) {
            while (i < e && A[i] < pivot)
                i = i + 1;

            while (j > s && A[j] >= pivot)
                j = j - 1;

            if (i >= j)
                break;

            swap(A, i, j);
        }

        swap(A, s, j);
        return j;
    }

    // Modified partition function (three-way partitioning)
    public static int[] mpartition(int[] A, int s, int e) {
        //Permute the elements of A[s, . . ., e] and return two indices p and q, where s ≤ p ≤ q ≤ e, such that
        //• all elements of A[p, . . ., q] are equal,
        //• each element of A[s, . . ., p−1] is less than A[p], and
        //• each element of A[q+1, . . ., e] is greater than A[p].
        //Complete the function
        //Feel free to change the return type and parameters
        int pivot = A[s];  // Choose the pivot as the first element
        int i = s;          // Start of the less-than region
        int j = s + 1;      // Current element being examined
        int k = e;          // End of the greater-than region

        // Three-way partitioning loop
        while (j <= k) {
            if (A[j] < pivot) {
                swap(A, i, j);  // Move smaller elements to the front
                i++;
                j++;
            } else if (A[j] > pivot) {
                swap(A, j, k);  // Move larger elements to the end
                k--;
            } else {
                j++;  // A[j] == pivot, just move forward
            }
        }

        // Return the indices for the equal region
        return new int[] { i, k };  // p = i, q = k
    }

    public static void main(String[] args) {
        // Test case
        int[] testarray1 = {1, 2, 4, 1, -5, -2, 0, 6, 3, 1, 7, 8};

        int[] result = mpartition(testarray1, 0, testarray1.length - 1);

        // Output the array after partition
        for (int i = 0; i < testarray1.length; i++) {
            System.out.print(testarray1[i] + " ");
        }
        System.out.println();

        // Output indices p and q
        System.out.println("p = " + result[0] + ", q = " + result[1]);
    }
}
