import java.util.ArrayList;
import java.util.List;

class FindDisappearedNumbers
{
    public List<Integer> findDisappearedNumbers(int[] nums) 
    {
        int n =nums.length;

        
        for (int i = 0; i < n; i++)
         {
            int idx = Math.abs(nums[i]) - 1;
            
            if (nums[idx] > 0) 
            {
                nums[idx] = -nums[idx];
            }
        }

        
        List<Integer> missing = new ArrayList<>();
        
        for (int i = 0; i < n; i++) 
        {
            
            if (nums[i] > 0) 
            {
                missing.add(i + 1);
            }
        }

       
        return missing;
    }
}