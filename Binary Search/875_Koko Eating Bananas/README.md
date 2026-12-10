# Koko Eating Bananas - 875

## Problem Statement
Koko loves to eat bananas. There are n piles of bananas, the i-th pile has piles[i] bananas. The guards have gone and will come back in h hours.

Koko can decide her bananas-per-hour eating speed of k. Each hour, she chooses some pile of bananas and eats k bananas from that pile. If the pile has less than k bananas, she eats all of them instead and will not eat any more bananas during this hour.

Koko likes to eat slowly, but still wants to finish eating all the bananas before the guards return.

Return the minimum integer k such that she can eat all the bananas within h hours.

## Approach 1: Optimal Approach (Binary Search)
### Approach
The problem asks for the minimum eating speed k such that Koko can eat all piles within h hours. The search space for k lies between 1 and the maximum pile size in the array. Since the total hours needed decrease monotonically as the eating speed increases, we can apply Binary Search on the answer.

### Algorithm
1. Initialize left boundary `left = 1` and right boundary `right = max(piles)`.
2. Perform binary search while `left < right`:
   - Find the middle speed `mid = left + (right - left) / 2`.
   - Calculate the total hours required to finish all piles at speed `mid`.
   - If the total hours $\le h$, then `mid` is a valid speed, so search in the left half by setting `right = mid`.
   - Otherwise, `mid` is too slow, so search in the right half by setting `left = mid + 1`.
3. Return `left` as the minimum valid eating speed.

### Time Complexity
$O(N \log M)$, where $N$ is the number of piles and $M$ is the maximum number of bananas in a pile.

### Space Complexity
$O(1)$ as only a few pointers and variables are used.

## Comparison of Approaches
- **Binary Search Approach**: Highly efficient, reducing the search time from linear relative to the maximum pile size to logarithmic time.

## Concepts Used
- Binary Search on Answer Space
- Greedy Hour Calculation

## Sample Input
piles = [3, 6, 7, 11], h = 8

## Sample Output
4