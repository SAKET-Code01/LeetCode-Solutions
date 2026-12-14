import java.util.*;

class Solution {
    public int maxDistance(int[] position, int m) 
    {
        // Sabhi positions ko ascending order mein sort kar rahe hain.
        Arrays.sort(position);

        // Minimum aur maximum possible distance define kar rahe hain.
        int low = 1;
        int high = position[position.length - 1] - position[0];
        int ans = -1;

        while(low <= high)
        {
            // Current minimum distance check karne ke liye mid nikal rahe hain.
            int mid = low + (high - low) / 2;

            if(valid(mid, position, m))
            {
                // Agar distance valid hai, toh answer store karke bada distance check karenge.
                ans = mid;
                low = mid + 1;
            }
            else
            {
                // Agar distance valid nahi hai, toh chhota distance check karenge.
                high = mid - 1;
            }
        }

        return ans;
    }

    public boolean valid(int mid, int[] position, int m)
    {
        // Pehli position par ek ball place kar di hai.
        int count = 1;
        int lastposition = position[0];

        // Baaki positions ko ek-ek karke check kar rahe hain.
        for(int p : position)
        {
            // Check kar rahe hain ki required minimum distance mil raha hai ya nahi.
            if(p - lastposition >= mid)
            {
                // Distance valid hone par ek aur ball place kar rahe hain.
                count++;

                // Last placed ball ki position update kar rahe hain.
                lastposition = p;
            }
        }

        // Check kar rahe hain ki required number of balls place ho paayi hain ya nahi.
        return count >= m;
    }
}