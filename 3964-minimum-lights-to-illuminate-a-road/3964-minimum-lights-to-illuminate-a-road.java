import java.util.*;

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        List<int[]> intervals = new ArrayList<>();
        
        // Step 1: Collect all intervals covered by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int v = lights[i];
                int start = Math.max(0, i - v);
                int end = Math.min(n - 1, i + v);
                intervals.add(new int[]{start, end});
            }
        }
        
        // Agar koi working bulb hi nahi hai
        if (intervals.isEmpty()) {
            // Puri road uncovered hai, greedy approach se bulbs lagane honge
            int bulbsCount = 0;
            int i = 0;
            while (i < n) {
                int bulbPos = Math.min(n - 1, i + 1);
                bulbsCount++;
                i = bulbPos + 2;
            }
            return bulbsCount;
        }
        
        // Step 2: Sort intervals by start position
        intervals.sort((a, b) -> Integer.compare(a[0], b[0]));
        
        // Step 3: Merge overlapping intervals
        List<int[]> merged = new ArrayList<>();
        int[] curr = intervals.get(0);
        
        for (int i = 1; i < intervals.size(); i++) {
            int[] next = intervals.get(i);
            if (next[0] <= curr[1] + 1) { // Overlapping or touching
                curr[1] = Math.max(curr[1], next[1]);
            } else {
                merged.add(curr);
                curr = next;
            }
        }
        merged.add(curr);
        
        // Step 4: Find gaps between merged intervals and place additional bulbs greedily
        int bulbsCount = 0;
        int currentCoveredEnd = -1; // Last covered position index
        
        for (int[] interval : merged) {
            int start = interval[0];
            int end = interval[1];
            
            // Agar current interval se pehle gap hai
            while (currentCoveredEnd + 1 < start) {
                // Gap ka pehla uncovered point hai: currentCoveredEnd + 1
                int uncoveredIdx = currentCoveredEnd + 1;
                
                // Greedy choice: Bulb ko jitna right ho sake lagao (uncoveredIdx + 1)
                int bulbPos = Math.min(n - 1, uncoveredIdx + 1);
                bulbsCount++;
                
                // Yeh naya bulb kahan tak cover karega? bulbPos + 1 tak
                currentCoveredEnd = bulbPos + 1;
            }
            
            // Interval ke end tak coverage update karo
            currentCoveredEnd = Math.max(currentCoveredEnd, end);
        }
        
        // Agar end of the road tak kuch hissa bach gaya ho
        while (currentCoveredEnd < n - 1) {
            int uncoveredIdx = currentCoveredEnd + 1;
            int bulbPos = Math.min(n - 1, uncoveredIdx + 1);
            bulbsCount++;
            currentCoveredEnd = bulbPos + 1;
        }
        
        return bulbsCount;
    }
}