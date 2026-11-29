class Solution 
{
    public void moveZeroes(int[] nums) 
    {
        int j = 0;
        int temp = nums[j];
        for(int i = 0;i < nums.length;i++)
        {   
            temp = nums[j];
            //System.out.println(nums[i]);

            if(nums[j] == 0 && nums[i] != 0)
            {
                nums[j] = nums[i];
                nums[i] = temp;
                j++;
            }
        }

        for(int i : nums)
        {
            System.out.println(i);
        }
    }
} 

class MoveZeros283
{
    public static void main(String[] args) 
    {
        Solution s = new Solution();
        int[] nums = new int[]{0, 1, 0, 3, 12};
        s.moveZeroes(nums);
    }
}