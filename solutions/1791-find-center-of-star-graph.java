import java.util.HashMap;

class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            map.put(u, map.getOrDefault(u, 0) + 1);
            map.put(v, map.getOrDefault(v, 0) + 1);
        }

        for (int key : map.keySet()) {
            if (map.get(key) == n - 1) {
                return key;
            }
        }

        return -1;
    }
}