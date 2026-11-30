class Solution {
    public boolean isValid(String s) {
        Stack<Character> str = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char current = s.charAt(i);
            if (current == '(' || current == '{' || current == '['){
                str.push(current);
                continue;
            }
            if(str.empty()){
                return false;
            }
            if ((current == ')' && str.peek() == '(') || 
                (current == '}' && str.peek() == '{') || 
                (current == ']' && str.peek() == '[')) {
                str.pop();
            }
           else {
                return false;
            }
        }
        return str.empty();
    }
}