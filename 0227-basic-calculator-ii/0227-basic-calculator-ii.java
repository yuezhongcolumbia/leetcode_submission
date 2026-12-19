class Solution {
    
    public int calculate(String s) {
        int idx = 0;
        char operator = '+';
        int num = 0;
        Stack<Integer> stack = new Stack<>();
        while (idx < s.length()){
            // 3+2*2
            char c = s.charAt(idx);
        
            if(Character.isDigit(c)){
                num = num * 10 + (c - '0');
            } 
            if ((!Character.isDigit(c) && c != ' ' )|| idx == s.length() - 1){
                switch(operator){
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
                num = 0;
                operator = c;
                
            }
            idx++;
        }
        int res = 0;
        for(int i: stack){
            res += i;
        }
        return res;

    }
}