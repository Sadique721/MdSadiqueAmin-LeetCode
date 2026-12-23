class Solution {
    public long appealSum(String s) {
        long totalAppeal = 0;
        long currentAppeal = 0;
        
        // Track the last seen index of each character ('a' through 'z')
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            // Contribution of current character to substrings ending at index i
            // It is (i - last[c - 'a']) because the character appears fresh from the previous occurrence
            currentAppeal += (i - last[c - 'a']);
            
            // Add current subtotal appeal to the total appeal sum
            totalAppeal += currentAppeal;
            
            // Update the last seen position of character c
            last[c - 'a'] = i;
        }
        
        return totalAppeal;
    }
}