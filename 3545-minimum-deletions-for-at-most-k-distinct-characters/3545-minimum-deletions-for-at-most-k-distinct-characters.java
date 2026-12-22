import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        // Step 1: Count frequency of each character
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        
        // Step 2: Collect non-zero frequencies into a list
        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }
        
        // Step 3: Sort frequencies in ascending order
        Collections.sort(counts);
        
        // Step 4: Calculate how many distinct characters need to be removed
        int distinct = counts.size();
        int d = distinct - k;
        
        if (d <= 0) {
            return 0;
        }
        
        // Step 5: Sum up the smallest 'd' frequencies
        int deletions = 0;
        for (int i = 0; i < d; i++) {
            deletions += counts.get(i);
        }
        
        return deletions;
    }
}