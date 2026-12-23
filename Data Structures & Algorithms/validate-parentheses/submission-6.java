class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for(char ch: s.toCharArray()){
            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                char pch=stack.pop();
                if(ch==')' && pch!='(' || ch=='}' && pch!='{' || ch==']' && pch!='['){
                    return false;

                }
            }
            
        }
        return stack.isEmpty();
    }
}
