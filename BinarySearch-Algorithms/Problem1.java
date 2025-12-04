

/*
 * file: Problem1.java
 * author:Pavani Parasuramuni
 * course: CMPT 435
 * assignment: 2
 *
 * This file contains the skeleton code of
 * Problem 1.
 */

public class Problem1 {

    // Helper method to find the first occurrence of x
    public static int findFirstOccurrence(double[] A, double x) {
        // Given a sorted array A[], and a value x,
        // return the number of times x occurs in A[]
        // Complete the method count() here
        // O(log n) time algorithm expected
        // Algorithms slower than O(logn) will be graded out of 10 points
        // Feel free to change the return type or parameters
        // Complete the method
        int start = 0, end = A.length - 1;
        int firstOccurrence = -1;

        while (start <= end) {
            int mid = (start + end) / 2;  // Use start + end / 2 for small arrays

            if (x == A[mid]) {
                firstOccurrence = mid;
                end = mid - 1;  // Continue searching on the left side
            } else if (x > A[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return firstOccurrence;
    }

    // Helper method to find the last occurrence of x
    public static int findLastOccurrence(double[] A, double x) {
        int start = 0, end = A.length - 1;
        int lastOccurrence = -1;

        while (start <= end) {
            int mid = (start + end) / 2;  // Use start + end / 2 for small arrays

            if (x == A[mid]) {
                lastOccurrence = mid;
                start = mid + 1;  // Continue searching on the right side
            } else if (x > A[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return lastOccurrence;
    }

    // Main count method
    public static int count(double[] A, double x) {
        int first = findFirstOccurrence(A, x);
        if (first == -1) {
            return 0;  // x is not present in the array
        }

        int last = findLastOccurrence(A, x);
        return last - first + 1;  // Number of occurrences of x
    }

    public static void main(String[] args) {
        // Test the count() method
        double[] testarray = {1.3, 2.1, 2.1, 2.1, 2.1, 6.7, 7.5, 7.5, 8.6, 9.0};
        double t1 = 2.1;
        double t2 = 7.5;
        double t3 = 1.3;

        System.out.println(t1 + " appears " + count(testarray, t1) + " times"); // 4 expected
        System.out.println(t2 + " appears " + count(testarray, t2) + " times"); // 2 expected
        System.out.println(t3 + " appears " + count(testarray, t3) + " times"); // 1 expected
    }
}
