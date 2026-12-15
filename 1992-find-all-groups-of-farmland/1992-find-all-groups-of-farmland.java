import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();
        
        for (int r1 = 0; r1 < m; r1++) {
            for (int c1 = 0; c1 < n; c1++) {
                // Agar farmland milti hai
                if (land[r1][c1] == 1) {
                    int r2 = r1;
                    int c2 = c1;
                    
                    // Right tak jao jab tak farmland (1) hai
                    while (c2 + 1 < n && land[r1][c2 + 1] == 1) {
                        c2++;
                    }
                    
                    // Neeche tak jao jab tak farmland (1) hai
                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) {
                        r2++;
                    }
                    
                    // Result mein [r1, c1, r2, c2] add kar do
                    result.add(new int[] {r1, c1, r2, c2});
                    
                    // Is poore rectangle ko mark kar do taaki dobara visit na ho
                    for (int i = r1; i <= r2; i++) {
                        for (int j = c1; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }
                }
            }
        }
        
        // List ko 2D array mein convert karke return kar do
        return result.toArray(new int[result.size()][]);
    }
}