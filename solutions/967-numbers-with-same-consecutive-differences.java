class Solution {
    public int[] numsSameConsecDiff(int n, int k) {
        List<Integer> res = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 1; i <= 9; i++) {
            queue.add(i);
        }
        int len = 1;
        while (!queue.isEmpty() && len < n) {
            len++;
            int s = queue.size();
            for (int i = 0; i < s; i++) {
                int cur = queue.remove();
                int lastdigit = cur % 10;
                if (lastdigit + k <= 9)
                    queue.add(cur * 10 + lastdigit + k);
                if (k != 0 && lastdigit - k >= 0)
                    queue.add(cur * 10 + lastdigit - k);
            }
        }
        while (!queue.isEmpty()) {
            res.add(queue.remove());
        }
        int result[] = new int[res.size()];
        for (int i = 0; i < res.size(); i++) {
            result[i] = res.get(i);
        }
        return result;
    }
}