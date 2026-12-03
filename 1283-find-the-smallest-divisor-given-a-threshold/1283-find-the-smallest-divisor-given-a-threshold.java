class Solution {
    public int smallestDivisor(int[] nums, int threshold) 
    {
        int low = 1;
        int high = 0;
        int divisor = -1;

         for (int num : nums) {
            high = Math.max(high, num);
        }

        while(low <= high)
        {
            int mid = low + (high-low)/2;

            if(valid(mid,nums) <= threshold)
            {
                divisor = mid;
                high = mid-1;
            }else{
                low = mid + 1;
            }
        }
        return divisor;
    }

    public long valid(int mid,int[] nums)
    {
        long sum = 0;

        for(int num : nums)
        {
            sum += (num + (long)mid-1) / mid;
        }
        return sum;
    }
}