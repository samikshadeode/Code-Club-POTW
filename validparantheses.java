class Solution {

    public boolean isValid(String s) {
        Stack<Character>st=new Stack<>();
        HashMap<Character,Character>hmp=new HashMap<>();
        hmp.put(')','(');
        hmp.put('}','{');
        hmp.put(']','[');
        boolean flag=true;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='(' || s.charAt(i)=='{' || s.charAt(i)=='[')
            {
                st.push(s.charAt(i));
            }
            else
            {
                if(!st.isEmpty() && st.peek()==hmp.get(s.charAt(i)))
                {
                 st.pop();
                }
                else
                {
                   flag=false;
                }
            }
        }
        if(!st.isEmpty())
        {
            flag=false;
        }

        return flag;
    }
}
