class Solution {
    public boolean checkPerfectNumber(int num) {
        Set<Integer> set=new HashSet<>();
        
        for(int i=1;i<=num;i++)
        {
            if(num%i==0) set.add(i);
        }
        int ans=0;
        for(int i:set)
        {
            ans+=i;
        }
        ans=ans-num;
        return ans==num;
    }
}