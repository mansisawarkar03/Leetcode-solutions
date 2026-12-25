class Solution {
    public int[] getNoZeroIntegers(int n) {
        int[] ans=new int[2];

        for(int i=1;i<=n;i++)
        {
            if(zero(i) && zero(n-i)) 
            {
                ans[0]=i;
                ans[1]=n-i;
                break;
            }
        }
        return ans;
        
    }
    boolean zero(int n)
    {
        int i=n;
        while(i>0)
        {
            int d=i%10;
            if(d==0) return false;
            i=i/10;
        }
        return true;
    }
}