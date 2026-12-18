
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefix = new long[n + 1];
        long[] suffix = new long[n + 1];

        // Prefix sum of nums
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        // Suffix sum of cost
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + cost[i];
        }

        long[] dp = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {

                long currentCost =
                    (prefix[j + 1] + k) *
                    (suffix[i] - suffix[j + 1]);

                // Extra k contribution for remaining subarrays
                long remainingCost =
                    dp[j + 1] + (long) k * suffix[j + 1];

                long totalCost = currentCost + remainingCost;

                dp[i] = Math.min(dp[i], totalCost);
            }
        }

        return dp[0];
    }
}
