import java.util.*;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // L[i] stores length of longest arithmetic subarray ending at i
        int[] L = new int[n];
        // R[i] stores length of longest arithmetic subarray starting at i
        int[] R = new int[n];

        Arrays.fill(L, 1);
        Arrays.fill(R, 1);

        // Step 1: Fill L array
        for (int i = 1; i < n; i++) {
            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2; // Minimum length of arithmetic subarray with 2 elements
            }
        }

        // Step 2: Fill R array
        for (int i = n - 2; i >= 0; i--) {
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        int maxLen = 0;
        for (int i = 0; i < n; i++) {
            maxLen = Math.max(maxLen, L[i]);
            maxLen = Math.max(maxLen, R[i]);
        }

        // Step 3: Check by replacing one element at index i (where 0 < i < n - 1)
        for (int i = 1; i < n - 1; i++) {
            // Check if we can bridge L[i-1] and R[i+1] with a common difference
            int diff = nums[i + 1] - nums[i - 1];
            
            // If the difference is even, we can place the exact midpoint at nums[i]
            if (diff % 2 == 0) {
                int targetDiff = diff / 2;
                
                // Let's check if left side can connect to targetDiff and right side can too
                int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == targetDiff) ? L[i - 1] : 1;
                int rightLen = (i + 2 < n && nums[i + 2] - nums[i + 1] == targetDiff) ? R[i + 1] : 1;
                
                maxLen = Math.max(maxLen, leftLen + rightLen + 1);
            }
            
            // Also consider standard extensions if we just replace nums[i] to fit L[i-1]'s diff or R[i+1]'s diff
            maxLen = Math.max(maxLen, L[i - 1] + 1);
            maxLen = Math.max(maxLen, R[i + 1] + 1);
        }

        // Edge cases where we might replace the first or last element
        if (n > 1) {
            maxLen = Math.max(maxLen, R[1] + 1);
            maxLen = Math.max(maxLen, L[n - 2] + 1);
        }

        return maxLen;
    }
}