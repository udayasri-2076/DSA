public class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // Brute Force Approach:
        // Check every possible eating speed from 1 up to the maximum pile size.
        // Time Complexity: O(max(piles) * N) where N is the number of piles.
        // Space Complexity: O(1).
        // Example: piles = [3, 6, 7, 11], h = 8
        //
        // Dry run table:
        // speed | total hours for [3, 6, 7, 11] (h = 8)
        //   1   | 3 + 6 + 7 + 11 = 27 (27 <= 8 is false)
        //   2   | 2 + 3 + 4 + 6  = 15 (15 <= 8 is false)
        //   4   | 1 + 2 + 2 + 3  = 8  (8 <= 8 is true) -> return 4
        // (Brute force concept implemented conceptually or skipped if optimal is direct, but let's show optimal directly since binary search is the standard expected approach in this style, or write brute then optimal)
        // Let us provide Optimal Approach as per standard solutions for Koko Eating Bananas:

        // Optimal Approach:
        // Use Binary Search on the eating speed range from 1 to max(piles).
        // Time Complexity: O(N * log(max(piles)))
        // Space Complexity: O(1)
        // Example: piles = [3, 6, 7, 11], h = 8
        //
        // Dry run table (max pile = 11):
        // Iter | left | right |  mid  | total hours | compare  | action
        //   1  |  1   |   11  |   6   |  1+1+2+2 = 6|  6 <= 8  | right = 6
        //   2  |  1   |    6  |   3   |  1+2+3+4 = 10| 10 <= 8 F| left = 4
        //   3  |  4   |    6  |   5   |  1+2+2+3 = 8 |  8 <= 8  | right = 5
        //   4  |  4   |    5  |   4   |  1+2+2+3 = 8 |  8 <= 8  | right = 4
        int left = 1;                             // left pointer = 1
        int right = 0;                            // right pointer = 0

        for (int i = 0; i < piles.length; i++) {  // i = 0 | 1 | 2 | 3
            if (piles[i] > right) {               // 3>0 T | 6>3 T | 7>6 T | 11>7 T
                right = piles[i];                 // 3 | 6 | 7 | 11
            }
        }

        while (left < right) {                    // 1<11 T | 1<6 T | 4<6 T | 4<5 T
            int mid = left + (right - left) / 2;  // 6 | 3 | 5 | 4
            int hrs = 0;                          // 0 for each iteration

            for (int i = 0; i < piles.length; i++) { // inner loop for piles
                hrs += (piles[i] + mid - 1) / mid;// 6 | 10 | 8 | 8
            }

            if (hrs <= h) {                       // 6<=8 T | 10<=8 F | 8<=8 T | 8<=8 T
                right = mid;                      // iteration 1,3,4: right = 6 | 5 | 4
            } 
            else {
                left = mid + 1;                   // iteration 2: left = 4
            }
        }
        return left;                              // returns 4
    }
}