class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for(char c:s.toCharArray()){
            if(!stack.isEmpty()){
                int x=Math.abs(c-stack.peek());
                if(x==1||x==25){
                    stack.pop();
                    continue;
                }
            }
            stack.push(c);
        }
        StringBuilder sb=new StringBuilder();
        for(char c:stack){
            sb.append(c);
        }
        return sb.toString();
    }
}