import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Create two graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIndegree[i]++;

                // Add group dependency only if groups differ
                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort both graphs
        List<Integer> sortedItems = topoSort(itemGraph, itemIndegree);
        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree);

        // Check for cycles
        if (sortedItems.size() != n || sortedGroups.size() != m) {
            return new int[0];
        }

        // Group items according to their sorted order
        List<Integer>[] groupedItems = new ArrayList[m];

        for (int i = 0; i < m; i++) {
            groupedItems[i] = new ArrayList<>();
        }

        for (int item : sortedItems) {
            groupedItems[group[item]].add(item);
        }

        // Construct final answer
        List<Integer> result = new ArrayList<>();

        for (int g : sortedGroups) {
            result.addAll(groupedItems[g]);
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    // Kahn's BFS Topological Sort
    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int neighbor : graph[node]) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
}