import java.util.HashMap;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int bulb : bulbs) {
            map.put(bulb, map.getOrDefault(bulb, 0) + 1);
        }

        List<Integer> list = new ArrayList<>();
        for (int bulb : map.keySet()) {
            if (map.get(bulb) % 2 != 0) {
                list.add(bulb);
            }
        }
        java.util.Collections.sort(list);
        return list;
    }
}