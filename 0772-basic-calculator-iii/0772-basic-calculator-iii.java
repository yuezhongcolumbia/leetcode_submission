class Solution {
    private int idx;
    public int calculate(String s) {
        idx = 0;
        return helper(s);
    }
    public int helper(String s){
        int num = 0;
        Stack<Integer> stack = new Stack<>();
        char operator = '+';
        while (idx < s.length()){
            char c = s.charAt(idx++);
            if (Character.isDigit(c)){
                num = num * 10 + (c - '0');
            }
            else if (c == ' '){
                continue;
            }
            else if (c == '('){
                num = helper(s);
            } else if (c == ')'){
                break;
            } else {
                evaluate(stack, operator, num);
                operator = c;
                num = 0;
            }
        }
        evaluate(stack, operator, num);
        int res = 0;
        for(int i : stack){
            res += i;
        }
        return res;
    }
    public void evaluate(Stack<Integer> stack, char operator, int num){
        switch (operator){
            case '+':
                stack.push(num);
                break;
            case '-':
                stack.push(-num);
                break;
            case '*':
                stack.push(stack.pop() * num);
                break;
            case '/':
                stack.push(stack.pop() / num);
                break;
        }
    }
}