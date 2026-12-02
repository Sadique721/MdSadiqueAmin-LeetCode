import java.util.ArrayList;
import java.util.List;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] parent = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Pair ke indices ko ek hi component mein merge karo.
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);
            union(a, b, parent, rank);
        }

        // Har component ke liye lowercase letters ki frequency.
        int[][] frequency = new int[n][26];

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);
            frequency[root][s.charAt(i) - 'a']++;
        }

        StringBuilder result = new StringBuilder(s);

        // Indices naturally ascending order mein process hote hain.
        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            // Is component ka sabse chhota available character choose karo.
            for (int ch = 0; ch < 26; ch++) {
                if (frequency[root][ch] > 0) {
                    result.setCharAt(i, (char) ('a' + ch));
                    frequency[root][ch]--;
                    break;
                }
            }
        }

        return result.toString();
    }

    private int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }

    private void union(int a, int b, int[] parent, int[] rank) {
        int rootA = find(a, parent);
        int rootB = find(b, parent);

        if (rootA == rootB) {
            return;
        }

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
}