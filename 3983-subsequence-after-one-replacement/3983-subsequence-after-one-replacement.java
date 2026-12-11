class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // Hint 1: Agar s ki length t se badi hai, toh kabhi subsequence nahi ban sakta
        if (n > m) return false;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Compute left match positions
        // left[i] stores the minimum ending index in t for matching s[0...i]
        int tIdx = 0;
        for (int i = 0; i < n; i++) {
            while (tIdx < m && t.charAt(tIdx) != s.charAt(i)) {
                tIdx++;
            }
            if (tIdx == m) {
                // Agar yahan tak bhi match nahi hua, toh aage ke saare -1 rahenge
                left[i] = -1;
            } else {
                left[i] = tIdx;
                tIdx++; // Move past the matched character
            }
        }

        // Step 2: Compute right match positions
        // right[i] stores the maximum starting index in t for matching s[i...n-1]
        tIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tIdx >= 0 && t.charAt(tIdx) != s.charAt(i)) {
                tIdx--;
            }
            if (tIdx < 0) {
                right[i] = -1;
            } else {
                right[i] = tIdx;
                tIdx--; // Move before the matched character
            }
        }

        // Step 3: Check if we can form subsequence with at most 1 replacement
        // Case A: Agar bina replacement ke hi s poora t ka subsequence hai
        if (left[n - 1] != -1) return true;

        // Case B: Try replacing each index i
        for (int i = 0; i < n; i++) {
            int prevMatch = (i == 0) ? -1 : left[i - 1];
            int nextMatch = (i == n - 1) ? m : right[i + 1];

            // Agar left aur right parts valid hain, aur unke beech mein
            // replacement ke liye kam se kam 1 gap available hai
            if (prevMatch != -1 && nextMatch != -1 && prevMatch < nextMatch - 1) {
                return true;
            }
            
            // Special Edge Cases:
            // 1. Agar hum s[0] ko replace karein aur aage ka suffix match ho jaye
            if (i == 0 && nextMatch > 0 && nextMatch != -1) return true;
            // 2. Agar hum s[n-1] ko replace karein aur pichhla prefix match ho jaye
            if (i == n - 1 && prevMatch < m - 1 && prevMatch != -1) return true;
        }

        return false;
    }
}