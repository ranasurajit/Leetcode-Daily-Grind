class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        // Step 2: Create item and group graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupCount];

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Build dependency graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                // Item-level dependency
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group-level dependency
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Perform topological sorting
        List<Integer> itemOrder =
                topoSort(itemGraph, itemIndegree, n);

        List<Integer> groupOrder =
                topoSort(groupGraph, groupIndegree, groupCount);

        // Cycle detection
        if (itemOrder.size() != n ||
            groupOrder.size() != groupCount) {
            return new int[0];
        }

        // Step 5: Collect sorted items by their groups
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();

        for (int item : itemOrder) {
            groupedItems
                .computeIfAbsent(group[item], k -> new ArrayList<>())
                .add(item);
        }

        // Step 6: Construct the final result
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.getOrDefault(
                    g, Collections.emptyList())) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(
            List<List<Integer>> graph,
            int[] indegree,
            int size) {

        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}
