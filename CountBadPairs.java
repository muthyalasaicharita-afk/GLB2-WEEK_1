import java.util.HashMap;
import java.util.Map;

class CountBadPairs 
{
    public long countBadPairs(int[] nums) 
    {
        int n = nums.length;
        
        Map<Integer, Long> freq = new HashMap<>();
        
        long goodPairs = 0;

        for (int i = 0; i < n; i++) 
        {
            
            int key = nums[i] - i;
            
            long count = freq.getOrDefault(key, 0L);
            
            goodPairs += count;
            
            freq.put(key, count + 1L);
        }

        
        long totalPairs = (long) n * (n - 1) / 2;
        
        return totalPairs - goodPairs;
    }
}