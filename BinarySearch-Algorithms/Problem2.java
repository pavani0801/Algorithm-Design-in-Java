/*
 * file: Problem2.java
 * author:Pavani Parasuramuni
 * course: CMPT 435
 * assignment: 2
 *
 * This file contains the skeleton code of
 * Problem 2.
 */
public class Problem2 {

    // Method to compute the square root of x
    public static int squareroot(int x) {
        // Given a positive integer x, return square root of x
        // If x is not a perfect square, return the floor of its square root
        // Complete the method squareroot() here
        // O(log n) time algorithm expected
        // Algorithms slower than O(logn) will be graded out of 10 points
        // Feel free to change the return type or parameters
        // Complete the method


        // Base cases
        if (x == 0 || x == 1) {
            return x; // If x is 0 or 1, return x itself
        }

        int start = 1, end = x / 2, floorSqrt = 0;

        // Binary search loop
        while (start <= end) {
            int mid = (start + end) / 2;
            long midSquared = (long) mid * mid; // To avoid overflow

            // If mid * mid equals x, return mid as the exact square root
            if (midSquared == x) {
                return mid;
            }

            // If mid * mid is less than x, update start and store mid as the current best floor square root
            if (midSquared < x) {
                start = mid + 1;
                floorSqrt = mid; // Store mid as the best candidate for floor square root
            }
            // If mid * mid is greater than x, search in the left half
            else {
                end = mid - 1;
            }
        }

        // When the loop ends, floorSqrt contains the floor of the square root
        return floorSqrt;
    }

    public static void main(String[] args) {
        // Test the squareroot() method
        int x1 = 9;
        int x2 = 5;
        int x3 = 17;

        System.out.println("The square root of " + x1 + " is " + squareroot(x1)); // 3 expected
        System.out.println("The square root of " + x2 + " is " + squareroot(x2)); // 2 expected
        System.out.println("The square root of " + x3 + " is " + squareroot(x3)); // 4 expected
    }

}
