class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1)
                group[i] = m++;
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        int[] itemIn = new int[n];
        int[] groupIn = new int[m];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        // Build both graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemIn[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIn[group[i]]++;
                }
            }
        }

        // Topological sort items
        List<Integer> items = topo(itemGraph, itemIn, n);

        // Topological sort groups
        List<Integer> groups = topo(groupGraph, groupIn, m);

        if (items.size() != n || groups.size() != m)
            return new int[0];

        // Collect items according to their groups
        List<Integer>[] map = new ArrayList[m];

        for (int i = 0; i < m; i++)
            map[i] = new ArrayList<>();

        for (int item : items)
            map[group[item]].add(item);

        // Construct final answer group by group
        int[] ans = new int[n];
        int idx = 0;

        for (int g : groups) {
            for (int item : map[g])
                ans[idx++] = item;
        }

        return ans;
    }

    private List<Integer> topo(List<Integer>[] graph, int[] indegree, int n) {
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        List<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    q.offer(next);
            }
        }

        return ans;
    }
}