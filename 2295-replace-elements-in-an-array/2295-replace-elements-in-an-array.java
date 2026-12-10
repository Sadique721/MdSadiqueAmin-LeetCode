import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Value to Index mapping store karne ke liye HashMap
        HashMap<Integer, Integer> valToIndex = new HashMap<>();
        
        // Shuruat mein saare numbers aur unke indices map mein daal do
        for (int i = 0; i < nums.length; i++) {
            valToIndex.put(nums[i], i);
        }
        
        // Operations ko process karo
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];
            
            // Map se oldVal ka index nikalo
            int idx = valToIndex.get(oldVal);
            
            // Nums array mein value update karo
            nums[idx] = newVal;
            
            // Hashmap mein bhi update karo: newVal ab is index par hai
            valToIndex.put(newVal, idx);
            // Optional: oldVal ko map se hata sakte hain kyunki wo ab array mein nahi hai
            valToIndex.remove(oldVal);
        }
        
        return nums;
    }
}