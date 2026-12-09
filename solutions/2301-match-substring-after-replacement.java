class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // int mapr=mappings.length;
        // HashMap<Character,Character> map=new HashMap<>();
        // for(int i=0;i<mapr;i++){
        //     map.put(mappings[i][0],mappings[i][1]);
        // }
        // int sublength=sub.length();
        // StringBuilder sb=new StringBuilder();
        // for(int i=0;i<sublength;i++){
        //     char x=sub.charAt(i);
        //     if(map.containsKey(x)){
        //         sb.append(map.get(x));
        //     }
        //     else{
        //         sb.append(x);
        //     }
        // }
        // int slen=s.length();
        // StringBuilder sb1=new StringBuilder();
        // for(int i=0;i<slen;i++){
        //     char x=s.charAt(i);
        //     if(map.containsKey(x)){
        //         sb1.append(map.get(x));
        //     }
        //     else{
        //         sb1.append(x);
        //     }
        // }
        // int start=0;
        // while(start<slen-sublength){
        //     if(sb1.substring(start,start+sublength-1).equals(sb)){
        //         return true;
        //     }
        // }
        // return false;
        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for (char[] m : mappings) {
            map.putIfAbsent(m[0], new HashSet<>());
            map.get(m[0]).add(m[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {

            int j = 0;

            for (; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a == b) {
                    continue;
                }

                if (!map.containsKey(a) ||
                    !map.get(a).contains(b)) {
                    break;
                }
            }

            if (j == m) {
                return true;
            }
        }

        return false;
    }
}