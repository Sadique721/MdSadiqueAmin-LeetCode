class Solution {

    // Helper Class for DSU (Disjoint Set Union)
    class DSU {

        int[] parent;

        public DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        public int find(int i) {
            if (parent[i] == i) {
                return i;
            }
            return parent[i] = find(parent[i]); // Path compression
        }

        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent[rootI] = rootJ;
            }
        }
    }

    public boolean[] friendRequests(
        int n,
        int[][] restrictions,
        int[][] requests
    ) {
        DSU dsu = new DSU(n);
        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = dsu.find(u);
            int rootV = dsu.find(v);

            // Agar dono pehle se hi connected hain
            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean canConnect = true;

            // Check karo ki kya koi restriction violate toh nahi ho rahi
            for (int[] res : restrictions) {
                int rootX = dsu.find(res[0]);
                int rootY = dsu.find(res[1]);

                // Agar x rootU me hai aur y rootV me hai (ya vice-versa), toh link invalid hai
                if (
                    (rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)
                ) {
                    canConnect = false;
                    break;
                }
            }

            if (canConnect) {
                result[i] = true;
                dsu.union(rootU, rootV); // Connection banado
            } else {
                result[i] = false; // Connection reject kar do
            }
        }

        return result;
    }
}