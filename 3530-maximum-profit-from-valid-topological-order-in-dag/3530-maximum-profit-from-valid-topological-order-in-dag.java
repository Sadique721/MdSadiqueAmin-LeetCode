import java.util.*;

class Solution {
    private int n;
    private int[] score;
    private int[] incomingEdges; // Bitmask of prerequisites for each node
    private Integer[] memo;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        this.incomingEdges = new int[n];
        
        // Step 1: Build dependency bitmask for each node
        // incomingEdges[v] contains bits set for all u such that u -> v
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            incomingEdges[v] |= (1 << u);
        }
        
        // Memoization array for 2^n states
        memo = new Integer[1 << n];
        
        return solve(0);
    }
    
    private int solve(int mask) {
        // Base case: All nodes are processed
        if (mask == (1 << n) - 1) {
            return 0;
        }
        
        if (memo[mask] != null) {
            return memo[mask];
        }
        
        // Current position (1-based) is number of set bits + 1
        int pos = Integer.bitCount(mask) + 1;
        int maxProfitVal = 0;
        
        // Try to pick any node that has not been placed yet and whose dependencies are met
        for (int i = 0; i < n; i++) {
            // Check if node i is not yet placed
            if ((mask & (1 << i)) == 0) {
                // Check if all prerequisites of node i are satisfied (i.e., present in mask)
                if ((mask & incomingEdges[i]) == incomingEdges[i]) {
                    int nextProfit = (score[i] * pos) + solve(mask | (1 << i));
                    maxProfitVal = Math.max(maxProfitVal, nextProfit);
                }
            }
        }
        
        return memo[mask] = maxProfitVal;
    }
}