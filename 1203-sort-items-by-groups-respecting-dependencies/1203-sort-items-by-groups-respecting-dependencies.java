
class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create graphs
        List<Set<Integer>> groupGraph = new ArrayList<>();
        List<Set<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new HashSet<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    // Same group: item dependency
                    if (itemGraph.get(prev).add(i)) {
                        itemIndegree[i]++;
                    }

                } else {

                    // Different groups: group dependency
                    int g1 = group[prev];
                    int g2 = group[i];

                    if (groupGraph.get(g1).add(g2)) {
                        groupIndegree[g2]++;
                    }
                }
            }
        }

        // Step 4: Topological sort of groups
        List<Integer> sortedGroups =
                topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Step 5: Store items belonging to each group
        List<List<Integer>> itemsInGroup = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            itemsInGroup.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemsInGroup.get(group[i]).add(i);
        }

        // Step 6: Sort items inside each group
        int[] result = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            List<Integer> items = itemsInGroup.get(g);

            if (items.isEmpty()) {
                continue;
            }

            List<Integer> sortedItems =
                    topoSortItems(items, itemGraph, itemIndegree);

            if (sortedItems.size() != items.size()) {
                return new int[0];
            }

            for (int item : sortedItems) {
                result[index] = item;
                index++;
            }
        }

        return result;
    }

    // Topological sort for group graph
    private List<Integer> topoSort(
            List<Set<Integer>> graph, int[] indegree) {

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

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }

    // Topological sort for items of a particular group
    private List<Integer> topoSortItems(
            List<Integer> items,
            List<Set<Integer>> graph,
            int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int item : items) {
            if (indegree[item] == 0) {
                queue.offer(item);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }
}
