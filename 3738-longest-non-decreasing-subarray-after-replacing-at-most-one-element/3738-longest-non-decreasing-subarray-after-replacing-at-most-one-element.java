class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        if (n == 1) return 1;

        int[] pref = new int[n];
        int[] suff = new int[n];

        // Step 1: Fill prefix array
        pref[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
        }

        // Step 2: Fill suffix array
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
        }

        int maxLen = 0;

        // Step 3: Check max length without any replacement or with single replacement
        for (int i = 0; i < n; i++) {
            // Option A: Just consider prefix ending at i or suffix starting at i
            maxLen = Math.max(maxLen, pref[i]);
            maxLen = Math.max(maxLen, suff[i]);

            // Option B: Try replacing nums[i] by bridging prefix[i-1] and suffix[i+1]
            if (i > 0 && i < n - 1) {
                // Agar left ka last element right ke first element se chhota ya barabar hai
                if (nums[i - 1] <= nums[i + 1]) {
                    int combined = pref[i - 1] + suff[i + 1] + 1;
                    maxLen = Math.max(maxLen, combined);
                } else {
                    // Agar bridge nahi ban sakta, toh at least left ka prefix + 1 ya right ka suffix + 1 toh le hi sakte hain
                    maxLen = Math.max(maxLen, pref[i - 1] + 1);
                    maxLen = Math.max(maxLen, suff[i + 1] + 1);
                }
            } else if (i == 0 && n > 1) {
                maxLen = Math.max(maxLen, suff[1] + 1);
            } else if (i == n - 1 && n > 1) {
                maxLen = Math.max(maxLen, pref[n - 2] + 1);
            }
        }

        return maxLen;
    }
}