import java.util.*;
class Solution {
    public int maxDistance(int[] position, int m) 
    {
        Arrays.sort(position);
        int low = 1;
        int high = position[position.length - 1] - position[0];
        int ans = -1;

        while(low <= high)
        {
            int mid = low + (high-low)/2;
            
            if(valid(mid,position,m))
            {
                ans = mid;
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }
        return ans;      
    }

    public boolean valid(int mid,int[] position,int m)
    {
        int count = 1;
        int lastposition = position[0];

         for(int p : position)
        {
            if(p-lastposition >= mid)
            {
                count++;
                lastposition = p;
            }
        }
        return count >= m;    
    }
}