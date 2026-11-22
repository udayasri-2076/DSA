public class Solution {
    public int searchInsert(int[] nums, int target) {
        // Brute Force Approach:
        // Iterate through the array to find the first element greater than or equal to target.
        // Time Complexity: O(n) where n is the length of the array.
        // Space Complexity: O(1).
        // Example: nums = [1, 3, 5, 6], target = 5
        //
        // Dry run table:
        // i | nums[i] | compare target (5)
        // 0 |    1    | 1 < 5 (continue)
        // 1 |    3    | 3 < 5 (continue)
        // 2 |    5    | 5 == 5 -> return 2

        int bruteN = nums.length;                 // 4 elements
        for (int i = 0; i < bruteN; i++) {        // i = 0 | 1 | 2
            if (nums[i] >= target) {              // 1>=5 F | 3>=5 F | 5>=5 T
                return i;                         // found at index 2
            }
        }
        // return bruteN; // would end here if target is greater than all elements

        // Optimal Approach:
        // Use binary search to find the index where the target should be inserted.
        // Time Complexity: O(log n)
        // Space Complexity: O(1)
        // Example: nums = [1, 3, 5, 6], target = 5
        //
        // Dry run table (n = 4):
        // Iter | l | r | mid | nums[mid] | compare  | action
        //   1  | 0 | 3 |  1  |     3     | 3 < 5    | l = 1 + 1 = 2
        //   2  | 2 | 3 |  2  |     5     | 5 == 5   | return 2 (or r = mid - 1 = 1)

        int n = nums.length;                      // 4 elements
        int l = 0;                                // left pointer = 0
        int r = n - 1;                            // right pointer = 3

        while (l <= r) {                          // 0<=3 T | 2<=3 T
            int mid = l + (r - l) / 2;            // 1 | 2

            if (nums[mid] == target) {            // 3==5 F | 5==5 T
                return mid;                       // iteration 2: found
            }
            else if (nums[mid] > target) {        // 3>5 F | 5>5 F
                r = mid - 1;                      // not reached in example
            }
            else {                                // iteration 1 lands here
                l = mid + 1;                      // iteration 1: l = 2
            }
        }
        return l;
    }
}