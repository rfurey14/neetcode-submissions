class Solution {
    public int evalRPN(String[] tokens) {
        if(tokens.length == 1){
            return Integer.parseInt(tokens[0]);
        }
        Deque<Integer> nums = new ArrayDeque<>();
        int ans = 0; 
        for(int i = 0; i < tokens.length; i++){

            if (!tokens[i].equals("+") && !tokens[i].equals("-") && !tokens[i].equals("/")&& !tokens[i].equals("*")){
                //token is a num, so append to the stack
                nums.push(Integer.parseInt(tokens[i]));
            
            }else{
                //we hit an operator
                //pop the top 2 nums from the stack 
                int num2 = nums.pop();
                int num1 = nums.pop();
               
                ans = calculateOperation(num1, num2, tokens[i]);
                nums.push(ans);
                
            }

        }
        return ans;
    }
    public int calculateOperation(int num1, int num2, String operation){
        if (operation.equals("/")){
            return num1 / num2;
        }
        if (operation.equals("*")){
            return num1 * num2;
        }
        if (operation.equals("+")){
      
            return num1+num2;
        }
        if (operation.equals("-")){
            return num1-num2;
        }

        return -1;
    }
}
