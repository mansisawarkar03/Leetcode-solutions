class Solution {
    public String replaceDigits(String s) {

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int n=ch-'0';
                char c=(char)(sb.charAt(i-1)+n);
                sb.append(c);
            }
            else
            {
                sb.append(ch);
            }
        }
        return sb.toString();
        
    }
}