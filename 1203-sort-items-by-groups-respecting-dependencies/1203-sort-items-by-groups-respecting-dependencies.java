import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] sortItems(
            int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Ungrouped items ko unique groups assign karo.
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        List<List<Integer>> itemGraph = createGraph(n);
        List<List<Integer>> groupGraph = createGraph(groupCount);

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int item = 0; item < n; item++) {
            for (int before : beforeItems.get(item)) {
                // Item dependency: before -> item
                itemGraph.get(before).add(item);
                itemIndegree[item]++;

                int beforeGroup = group[before];
                int currentGroup = group[item];

                // Sirf cross-group dependency group graph mein add hogi.
                if (beforeGroup != currentGroup) {
                    groupGraph.get(beforeGroup).add(currentGroup);
                    groupIndegree[currentGroup]++;
                }
            }
        }

        List<Integer> orderedGroups = topologicalSort(groupGraph, groupIndegree);
        if (orderedGroups.size() != groupCount) {
            return new int[0];
        }

        List<Integer> orderedItems = topologicalSort(itemGraph, itemIndegree);
        if (orderedItems.size() != n) {
            return new int[0];
        }

        // Items ko unke group ke hisaab se collect karo,
        // unka global topological order preserve karte hue.
        List<List<Integer>> itemsByGroup = new ArrayList<>(groupCount);
        for (int g = 0; g < groupCount; g++) {
            itemsByGroup.add(new ArrayList<>());
        }

        for (int item : orderedItems) {
            itemsByGroup.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int index = 0;

        // Group order ke mutabik, har group ke items consecutively add karo.
        for (int g : orderedGroups) {
            for (int item : itemsByGroup.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<List<Integer>> createGraph(int size) {
        List<List<Integer>> graph = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            graph.add(new ArrayList<>());
        }
        return graph;
    }

    private List<Integer> topologicalSort(
            List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> queue = new ArrayDeque<>();

        for (int node = 0; node < indegree.length; node++) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}