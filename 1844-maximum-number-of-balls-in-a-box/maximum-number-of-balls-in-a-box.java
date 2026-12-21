class Solution {
    public int countBalls(int lowLimit, int highLimit) {

        Map<Integer,Integer> map=new HashMap<>();
        for(int i=lowLimit;i<=highLimit;i++)
        {
            int n=i;
            int sum=0;
            while(n>0)
            {
                int d=n%10;
                sum+=d;
                n=n/10;
            }
            map.put(sum, map.getOrDefault(sum,0)+1);
        }
        int freq=Integer.MIN_VALUE;
        for(Map.Entry<Integer,Integer> entry:map.entrySet())
        {
            if(freq<entry.getValue())
            {
                freq=entry.getValue();
            }
        }
        return freq;
        
    }
}