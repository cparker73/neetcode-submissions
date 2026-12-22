class Solution 
{
    public boolean isValid(String s) 
    {
        if (s.length() == 0) return false;

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++)
        {
            if (s.charAt(i) != '(' && s.charAt(i) != ')' &&
                s.charAt(i) != '[' && s.charAt(i) != ']' &&
                s.charAt(i) != '{' && s.charAt(i) != '}')
                {
                    continue;
                } 

            if (s.charAt(i) == '(' || s.charAt(i) == '[' || s.charAt(i) == '{')
            {
                stack.push(s.charAt(i));
                continue;
            }
            else
            {
                if (stack.isEmpty()) return false;
                
                switch(s.charAt(i))
                {
                    case ')':
                        if (stack.pop() != '(') return false;
                        break;
                    case ']':
                        if (stack.pop() != '[') return false;
                        break;
                    case '}':
                        if (stack.pop() != '{') return false;
                        break;
                }
            }
        }        

        if (!stack.isEmpty()) return false;
        return true;        
    }
}
