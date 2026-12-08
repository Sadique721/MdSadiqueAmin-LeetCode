class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int answer = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAverage = prefixSum / (i + 1);
            long rightSum = totalSum - prefixSum;
            long rightAverage = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            long difference = Math.abs(leftAverage - rightAverage);

            // Strictly smaller rakhne se tie par pehla index hi select hota hai.
            if (difference < minDifference) {
                minDifference = difference;
                answer = i;
            }
        }

        return answer;
    }
}