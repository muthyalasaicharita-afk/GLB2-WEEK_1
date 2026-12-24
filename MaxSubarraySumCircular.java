class MaxSubarraySumCircular 
{
    public int maxSubarraySumCircular(int[] nums) 
    {
        int totalSum = nums[0];
        
        int currentMax = nums[0];
        
        int globalMax = nums[0];
        
        int currentMin = nums[0];
        
        int globalMin = nums[0];

        for (int i = 1; i < nums.length; i++) 
        {
            int x = nums[i];
            
            totalSum += x;

            currentMax = Math.max(x, currentMax + x);
           
            globalMax = Math.max(globalMax, currentMax);

            currentMin = Math.min(x, currentMin + x);
            
            globalMin = Math.min(globalMin, currentMin);
        }

        if (globalMax < 0) 
        {
            return globalMax;
        }

        return Math.max(globalMax, totalSum - globalMin);
    }
}