import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        // Step 1: Count the frequency of each string
        Map<String, Integer> freqMap = new HashMap<>();
        for (String s : arr) {
            freqMap.put(s, freqMap.getOrDefault(s, 0) + 1);
        }
        
        // Step 2: Traverse the array and find the kth distinct string
        int distinctCount = 0;
        for (String s : arr) {
            // Check if the string is distinct (appears only once)
            if (freqMap.get(s) == 1) {
                distinctCount++;
                if (distinctCount == k) {
                    return s;
                }
            }
        }
        
        // If there are fewer than k distinct strings, return ""
        return "";
    }
}