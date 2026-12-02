class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new LinkedList<>();

        for (int i = 0; i < s.length(); i++){
            Character curr = s.charAt(i);
            if(curr == '(' || curr == '{' || curr == '['){
                stack.push(curr);
            }else{
                //here we encounter a closed brace
                //is it closing a matching brace
                Character mostRecent = 'a';
                if(!stack.isEmpty()){
                     mostRecent = stack.pop();
                }
                
                if(curr == ')' && mostRecent != '('){
                    return false;
                }
                if(curr == ']' && mostRecent != '['){
                    return false;
                }
                if(curr == '}' && mostRecent != '{'){
                    return false;
                }
            }
        }
        if(!stack.isEmpty()){
            return false;
        }
        return true;
    }
}
