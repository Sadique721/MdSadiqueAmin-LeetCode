import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        long limit = 100000L; // Range is [-10^5, 10^5]
        
        long maxProd = Long.MIN_VALUE;
        
        // Hum kisi ek element ko replace kar sakte hain {-100000, 100000} se
        long[] multipliers = {limit, -limit};
        
        for (long m : multipliers) {
            // Option 1: Last ke do elements ke sath multiply karo
            maxProd = Math.max(maxProd, (long) nums[n - 1] * nums[n - 2] * m);
            // Option 2: Shuru ke do elements ke sath multiply karo (negative * negative = positive)
            maxProd = Math.max(maxProd, (long) nums[0] * nums[1] * m);
            // Option 3: Pehla aur aakhri element ke sath multiply karo
            maxProd = Math.max(maxProd, (long) nums[0] * nums[n - 1] * m);
        }
        
        // Bina replacement ke bhi koi product ho sakta hai (just in case)
        maxProd = Math.max(maxProd, (long) nums[n - 1] * nums[n - 2] * nums[n - 3]);
        maxProd = Math.max(maxProd, (long) nums[0] * nums[1] * nums[n - 1]);
        
        return maxProd;
    }
}