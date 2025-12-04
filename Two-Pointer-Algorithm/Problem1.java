/*
 * file: Problem1.java
 * author:Pavani
 * course: CMPT 435
 * assignment: 5
 *
 * This file contains the skeleton code of
 * Problem 1.
 */


public class Problem1 {

    public static int intersection(int[] s1, int[] s2) {
        // Complete the intersection() method to output
        // elements that occur in both s1 and s2
        // feel free to change method type and parameters
        // Full credit will awarded to algorithms O(n) time and in-place
        // Check for null or empty arrays
        if (s1 == null || s2 == null || s1.length == 0 || s2.length == 0) {
            return 0; // No intersection if any array is null or empty
        }

        int i = 0, j = 0;
        int k = 0; // Pointer for storing intersection results in s1

        while (i < s1.length && j < s2.length) {
            if (s1[i] < s2[j]) {
                i++;
            } else if (s1[i] > s2[j]) {
                j++;
            } else { // Found common element
                // Store intersection only if it's a unique element
                if (k == 0 || s1[k - 1] != s1[i]) {
                    s1[k++] = s1[i]; // Store unique element
                }
                i++;
                j++;
            }
        }

        return k; // Return the number of unique intersection elements found
    }

    public static int union(int[] s1, int[] s2) {
        // Complete the union() method to output
        // the union s1 and s2
        // feel free to change method type and parameters
        // Full credit will awarded to algorithms O(n) time and in-place
        // Check for null or empty arrays
        if (s1 == null || s2 == null || s1.length == 0) {
            return (s2 == null) ? 0 : s2.length; // If s1 is empty, return s2 length
        }

        int i = 0, j = 0;
        int k = 0; // Pointer for storing union results in s1

        // Union with intersection results
        while (i < s1.length && j < s2.length) {
            if (s1[i] < s2[j]) {
                // Store unique element from s1
                if (k == 0 || s1[k - 1] != s1[i]) {
                    s1[k++] = s1[i];
                }
                i++;
            } else if (s1[i] > s2[j]) {
                // Store unique element from s2
                if (k == 0 || s2[j] != s1[k - 1]) {
                    s1[k++] = s2[j];
                }
                j++;
            } else { // Elements are equal
                // Store unique element
                if (k == 0 || s1[k - 1] != s1[i]) {
                    s1[k++] = s1[i];
                }
                i++;
                j++;
            }
        }

        // Add remaining elements from s1
        while (i < s1.length) {
            if (k == 0 || s1[k - 1] != s1[i]) {
                s1[k++] = s1[i];
            }
            i++;
        }

        // Add remaining elements from s2
        while (j < s2.length) {
            if (k == 0 || s2[j] != s1[k - 1]) {
                // Check if we can still write to s1
                if (k < s1.length) {
                    s1[k++] = s2[j];
                }
            }
            j++;
        }

        return k; // Return the number of unique union elements found
    }

    public static void main(String[] args) {
        int[] testarray1 = {0, 0, 0, 1, 2, 3, 97, 98}; // Input array A
        int[] testarray2 = {0, 1, 2, 3, 4, 4, 10, 98, 100, 100}; // Input array B

        // Find intersection
        int intersectionSize = intersection(testarray1, testarray2);
        System.out.print("Intersection: ");
        for (int i = 0; i < intersectionSize; i++) {
            System.out.print(testarray1[i] + (i < intersectionSize - 1 ? ", " : ""));
        }
        System.out.println();

        // Reset testarray1 for union operation
        testarray1 = new int[10];
        int unionSize = union(testarray1, testarray2);
        System.out.print("Union: ");
        for (int i = 0; i < unionSize; i++) {
            System.out.print(testarray1[i] + (i < unionSize - 1 ? ", " : ""));
        }
        System.out.println();
    }
}