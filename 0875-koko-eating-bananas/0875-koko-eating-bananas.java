class Solution
 {
    public int minEatingSpeed(int[] piles, int h)
    {
        int low = 1;
        int high = 0;
        int ans =-1;

        for(int p:piles)
        {
            high = Math.max(high,p);
        }

        while(low <= high)
        {
            int mid = low + (high-low)/2;
            if(valid(mid,piles) <= h)
            {
                ans =mid;
                high=mid-1;
            }
            else 
            {
                low = mid + 1;
            }

        }
        return ans;
    
    }
    public long valid(int mid, int[] piles)
        {
            long hours =0;
            for (int p : piles)
            {
                hours += (p + (long)mid - 1) / mid;
            }
            return hours;
        }
}