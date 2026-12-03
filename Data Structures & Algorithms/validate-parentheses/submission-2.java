class Solution {
    public boolean isValid(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char rchar = s.charAt(i);
            switch (rchar) {
                case '}':
                    if (stack.isEmpty() || stack.pop()!='{') {
                        return false;
                    }
                    break;
                case ']':
                    if(stack.isEmpty() || stack.pop()!='['){
                        return false;
                    }
                    break;
                case ')':
                    if(stack.isEmpty() || stack.pop()!='('){
                        return false;
                    }
                    break;
                default:
                    stack.push(rchar);
            }
        }
        if(stack.isEmpty()){
            return true;
        }
        return false;
    }
}
