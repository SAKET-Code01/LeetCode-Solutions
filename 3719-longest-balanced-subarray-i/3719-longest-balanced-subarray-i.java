class Solution 
{
    public int longestBalanced(int[] nums) 
    {
        int ans = 0; // Stores the maximum balanced subarray length
 
        int[] seen = new int[100001]; // Tracks numbers using their values as indexes 

        // i starts from 1 so we can use it directly as a marker
        for(int i = 1; i <= nums.length; i++)
        {
            int balance = 0; // Difference between distinct even and odd counts

            // Actual starting index is i - 1
            for(int j = i - 1; j < nums.length; j++)
            {
                int num = nums[j]; // Current element

                // Check if this number is already counted for this starting index
                if(seen[num] != i)
                {
                    seen[num] = i; // Mark this number for the current starting index

                    if(num % 2 == 0)
                    {
                        balance++; // New distinct even number
                    }
                    else
                    {
                        balance--; // New distinct odd number
                    }
                }

                // Equal distinct even and odd counts means the subarray is balanced
                if(balance == 0)
                {
                    // Calculate subarray length and update the maximum
                    ans = Math.max(ans, j - i + 2);
                }
            }
        }

        return ans; // Return the longest balanced subarray length
    }
}