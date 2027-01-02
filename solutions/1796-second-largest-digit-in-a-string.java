class Solution {
    public int secondHighest(String s) {
        int localmax = -1;
        int globalmax = -1;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                if (c - '0' > globalmax) {
                    localmax = globalmax;
                    globalmax=c-'0';
                }
                else{
                    if(c-'0'>localmax && c-'0'!=globalmax){
                        localmax=c-'0';
                    }
                }
            }
        }
        return localmax;
    }
}