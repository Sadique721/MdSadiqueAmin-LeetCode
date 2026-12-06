import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degreeDiff = new HashMap<>();

        for (int[] pair : pairs) {
            int from = pair[0];
            int to = pair[1];

            graph.computeIfAbsent(from, k -> new ArrayDeque<>()).addLast(to);
            degreeDiff.put(from, degreeDiff.getOrDefault(from, 0) + 1);
            degreeDiff.put(to, degreeDiff.getOrDefault(to, 0) - 1);
        }

        // Eulerian path ka start node dhoondo.
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degreeDiff.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        // Iterative Hierholzer traversal.
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> reversedPath = new ArrayList<>(pairs.length + 1);
        stack.push(start);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> outgoing = graph.get(node);

            if (outgoing != null && !outgoing.isEmpty()) {
                stack.push(outgoing.removeLast());
            } else {
                reversedPath.add(stack.pop());
            }
        }

        // Backtracking order ko forward path mein badlo.
        int[][] answer = new int[pairs.length][2];
        int edgeIndex = 0;

        for (int i = reversedPath.size() - 1; i > 0; i--) {
            answer[edgeIndex][0] = reversedPath.get(i);
            answer[edgeIndex][1] = reversedPath.get(i - 1);
            edgeIndex++;
        }

        return answer;
    }
}