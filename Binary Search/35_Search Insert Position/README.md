# Search Insert Position - LeetCode 35

## Problem Statement
Given a sorted array of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.

You must write an algorithm with $O(\log n)$ runtime complexity.

## Approach 1: Brute Force
### Approach
Traverse through the array linearly and check each element. The first element that is greater than or equal to the target indicates the correct insertion index. If the loop completes without finding such an element, the target belongs at the end of the array.

### Algorithm
1. Get the length of the array `n`.
2. Iterate through the array using a loop from index `0` to `n - 1`.
3. Check if the current element is greater than or equal to `target`. If true, return the current index.
4. If no such element is found, return `n`.

### Time Complexity
$O(n)$ where $n$ is the number of elements in the array.

### Space Complexity
$O(1)$

## Approach 2: Optimal
### Approach
Since the array is sorted, we can use Binary Search to find the correct insertion position efficiently in logarithmic time.

### Algorithm
1. Initialize two pointers: `l = 0` and `r = n - 1`.
2. Loop while `l <= r`.
3. Compute the middle index `mid = l + (r - l) / 2`.
4. If `nums[mid] == target`, return `mid`.
5. If `nums[mid] > target`, the target must lie in the left half, so update `r = mid - 1`.
6. If `nums[mid] < target`, the target must lie in the right half, so update `l = mid + 1`.
7. If the loop terminates without an exact match, `l` points to the exact insertion index.

### Time Complexity
$O(\log n)$

### Space Complexity
$O(1)$

## Comparison of Approaches

| Approach | Time Complexity | Space Complexity | Notes |
| :--- | :--- | :--- | :--- |
| Brute Force | $O(n)$ | $O(1)$ | Simple linear scan |
| Optimal | $O\log n)$ | $O(1)$ | Uses binary search, best performance |

## Concepts Used
- Binary Search
- Array Index Manipulation

## Sample Input
nums = [1, 3, 5, 6], target = 5

## Sample Output
2