class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int l=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<words.length;i++){
            sb.append(words[i]);
            int len=sb.length();
            if(len==l && sb.toString().equals(s) ){
                return true;
            }
        }
        return false;
    }
}