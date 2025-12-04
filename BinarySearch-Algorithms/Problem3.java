
 /*
  * file: Problem3.java
  * author:Pavani Parasuramuni
  * course: CMPT 435
  * assignment: 2
  *
  * This file contains the skeleton code of
  * Problem 3.
  */

 class Subrange {
     public int index_L;
     public int index_R;
 }

 public class Problem3 {

     public static Subrange findNumsWithin(int[] A, int lower, int upper) {
         /* Input: A sorted (from smallest to largest) array A[] of n integers, and two integers: upper and lower.
		Output:
		The subrange of A[] that contains all values v such that lower ≤ v ≤ upper.
		That is, output a pair of indices: (index_L, index_R) such that
		lower ≤ A[index_L] ≤ A[index_R] ≤ upper
		If no such range exists, return (-1, -1).
		*/
         // O(log(n)) time algorithm expected
         // Feel free to change the return type or parameters


         Subrange r = new Subrange();
         r.index_L = -1; // Default value
         r.index_R = -1; // Default value

         // Find the leftmost index (index_L) where A[index_L] >= lower
         int left = binarySearchLeft(A, lower);

         // If no valid left boundary, return (-1, -1)
         if (left == A.length || A[left] > upper) {
             return r; // Default values are -1
         }

         // Find the rightmost index (index_R) where A[index_R] <= upper
         int right = binarySearchRight(A, upper);

         // Set the subrange indices
         r.index_L = left;
         r.index_R = right;

         return r;
     }

     // Helper method to find the leftmost index
     private static int binarySearchLeft(int[] A, int lower) {
         int start = 0, end = A.length - 1;

         while (start <= end) {
             int mid = start + (end - start) / 2;
             if (A[mid] < lower) {
                 start = mid + 1; // Move to the right
             } else {
                 end = mid - 1; // Move to the left
             }
         }

         return start; // This will be the leftmost index
     }

     // Helper method to find the rightmost index
     private static int binarySearchRight(int[] A, int upper) {
         int start = 0, end = A.length - 1;

         while (start <= end) {
             int mid = start + (end - start) / 2;
             if (A[mid] <= upper) {
                 start = mid + 1; // Move to the right
             } else {
                 end = mid - 1; // Move to the left
             }
         }

         return end; // This will be the rightmost index
     }

     public static void main(String[] args) {
         // test your findNumsWithin() method here
         // Test case 1
         int[] testarray1 = {0, 1, 3, 5, 6, 8};
         int lower1 = 2;
         int upper1 = 6;
         Subrange range1=new Subrange();
          range1 = findNumsWithin(testarray1, lower1, upper1);
         System.out.println("There exists a subrange of elements in the input array >= " + lower1 + " and <= " + upper1 + " : from index: " + range1.index_L + " to index: " + range1.index_R);
         // Expected output: (2(index_L), 4(index_R))

         // Test case 2
         int[] testarray2 = {0, 1, 3, 5, 6, 8};
         int lower2 = 8;
         int upper2 = 9;
         Subrange range2=new Subrange();
         range2 = findNumsWithin(testarray2, lower2, upper2);
         System.out.println("There exists a subrange of elements in the input array >= " + lower2 + " and <= " + upper2 + " : from index: " + range2.index_L + " to index: " + range2.index_R);
         // Expected output: (5, 5)

         // Test case 3
         int[] testarray3 = {0, 1, 3, 5, 6, 8};
         int lower3 = 10;
         int upper3 = 12;
         Subrange range3=new Subrange();
         range3 = findNumsWithin(testarray3, lower3, upper3);
         System.out.println("There exists a subrange of elements in the input array >= " + lower3 + " and <= " + upper3 + " : from index: " + range3.index_L + " to index: " + range3.index_R);
         // Expected output: (-1, -1)
     }
 }


