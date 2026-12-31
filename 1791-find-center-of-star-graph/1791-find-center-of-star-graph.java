class Solution {
    public int findCenter(int[][] edges) {
        // The center node must be present in every edge.
        // Therefore, it will be common between the first two edges.
        int u1 = edges[0][0], v1 = edges[0][1];
        int u2 = edges[1][0], v2 = edges[1][1];
        
        if (u1 == u2 || u1 == v2) {
            return u1;
        }
        return v1;
    }
}