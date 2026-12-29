class Solution {
    public int heightChecker(int[] heights) {
        
        int ans=0;
        int[] ex=heights.clone();
        Arrays.sort(ex);
        for(int i=0;i<ex.length;i++)
        {
            if(ex[i]!=heights[i]) ans++;
        }
        return ans;
    }
}