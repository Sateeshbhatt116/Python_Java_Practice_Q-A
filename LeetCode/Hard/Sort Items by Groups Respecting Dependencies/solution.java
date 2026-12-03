import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // every ungrouped item becomes its own group
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = groupCount++;
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());
        List<List<Integer>> groupGraph = new ArrayList<>();
        for (int i = 0; i < groupCount; i++) groupGraph.add(new ArrayList<>());

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[groupCount];

        for (int i = 0; i < n; i++) {
            for (int b : beforeItems.get(i)) {
                itemGraph.get(b).add(i);
                itemIndeg[i]++;
                if (group[b] != group[i]) {
                    groupGraph.get(group[b]).add(group[i]);
                    groupIndeg[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupCount, groupGraph, groupIndeg);
        List<Integer> itemOrder = topoSort(n, itemGraph, itemIndeg);

        if (groupOrder.size() < groupCount || itemOrder.size() < n) {
            return new int[0]; // cycle detected
        }

        // bucket the sorted items by group
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < groupCount; i++) buckets.add(new ArrayList<>());
        for (int item : itemOrder) {
            buckets.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : buckets.get(g)) {
                result[idx++] = item;
            }
        }
        return result;
    }

    // Kahn's algorithm; the returned list is shorter than `count` if there is a cycle
    private List<Integer> topoSort(int count, List<List<Integer>> graph, int[] indeg) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (indeg[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int cur = queue.poll();
            order.add(cur);
            for (int next : graph.get(cur)) {
                if (--indeg[next] == 0) queue.offer(next);
            }
        }
        return order;
    }
}