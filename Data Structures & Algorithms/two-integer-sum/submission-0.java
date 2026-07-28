class Solution {
    public int[] twoSum(int[] nums, int target) 
    {

        int[] ans = nums;

        for(int i = 0; i < nums.length; i++)
        {
            for(int j = i+1; j < ans.length; j++)
            {
               int output = ans[j] + nums[i];

               if(output == target)
               {
                      return new int[]{i, j};
               }            
            }
            
        }

        return null;
        
    }
}
