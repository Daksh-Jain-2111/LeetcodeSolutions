
class Solution {
    public boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int top = -1;

        for(int i = 0; i < s.length();i++)
        {
            if(s.charAt(i) == ')')
            {
                if (top == -1) 
                {
                    return false;
                }
                else
                {
                    if(stack[top] == '(')
                    {
                        top--;
                    }
                    else
                    {
                        return false;
                    }

                }
            }
            else if(s.charAt(i) == ']')
            {
                if (top == -1) 
                {
                    return false;
                }
                else
                {
                    if(stack[top] == '[')
                    {
                        top--;
                    }
                    else
                    {
                        return false;
                    }

                }

            }
            else if(s.charAt(i) == '}')
            {
                if (top == -1) 
                {
                    return false;
                }
                else
                {
                    if(stack[top] == '{')
                    {
                        top--;
                    }
                    else
                    {
                        return false;
                    }

                }

            }
            else
            {
               top++;
               stack[top] = s.charAt(i);

            }
        
            
        }
        if(top == -1)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}