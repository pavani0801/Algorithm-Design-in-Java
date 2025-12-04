 /*
  * file: Problem2.java
  * author:Pavani
  * course: CMPT 435
  * assignment: 3
  *date-02-10-2024
  * This file contains the skeleton code of
  * Problem 2.
  */


 public class Problem2 {
     // Complete this method to merge two alphabetized strings into one string with letters in alphabetical order
     // Feel free to change the function return type and the parameters
     // Full credits (30 points) will be awarded to a recursive methd without loop. A non-recursive method will be scored out of 10 points.
		/* Base case: have we reached the end of one String? If so, return the other String
		Recursive cases: if 0th character of first String < 0th character of second String then
		return 0th character of first String + recursive method call(rest of first String, second String)
		else
		return 0th character of second String + recursive method call(first String, rest of second String)
		*/

     // Recursive method to merge two alphabetized strings
     public static String merge(String s1, String s2) {
         // Base case: If one string is empty, return the other string
         if (s1.isEmpty()) {
             return s2;
         }
         if (s2.isEmpty()) {
             return s1;
         }

         // Recursive case: Compare the first characters of both strings
         if (s1.charAt(0) < s2.charAt(0)) {
             return s1.charAt(0) + merge(s1.substring(1), s2);
         } else {
             return s2.charAt(0) + merge(s1, s2.substring(1));
         }
     }

     public static void main(String[] args) {
         // Test your merge() method
         String s1 = "aaaccff";
         String s2 = "bcddeg";
         System.out.println("First string: " + s1);
         System.out.println("Second string: " + s2);
         String ms = merge(s1, s2);
         System.out.println("Merged string: " + ms);
         // Expected output: aaabcccdeffg
     }
 }
