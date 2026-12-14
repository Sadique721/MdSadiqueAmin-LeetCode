class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // Deep copy banate hain taaki original grid kharab na ho
        int[][] dp1 = new int[m][n];
        int[][] dp2 = new int[m][n];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp1[i][j] = grid[i][j];
                dp2[i][j] = grid[i][j];
            }
        }
        
        int totalPyramids = 0;
        
        // 1. Normal Pyramids ke liye (Bottom se Top aayenge)
        for (int r = m - 2; r >= 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (dp1[r][c] > 0) {
                    dp1[r][c] = 1 + Math.min(dp1[r + 1][c - 1], 
                                    Math.min(dp1[r + 1][c], dp1[r + 1][c + 1]));
                    
                    // Agar height > 1 hai, toh h-1 pyramids ban sakte hain
                    if (dp1[r][c] > 1) {
                        totalPyramids += (dp1[r][c] - 1);
                    }
                }
            }
        }
        
        // 2. Inverse Pyramids ke liye (Top se Bottom jayenge)
        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n - 1; c++) {
                if (dp2[r][c] > 0) {
                    dp2[r][c] = 1 + Math.min(dp2[r - 1][c - 1], 
                                    Math.min(dp2[r - 1][c], dp2[r - 1][c + 1]));
                    
                    if (dp2[r][c] > 1) {
                        totalPyramids += (dp2[r][c] - 1);
                    }
                }
            }
        }
        
        return totalPyramids;
    }
}