class Solution {
    public long maxProduct(int[] nums) {
        long max1=0;
        long max2=0;
        for(int i=0;i<nums.length;i++)
        {
            if(Math.abs(max1)<Math.abs(nums[i]))
            {
                max2=max1;
                max1=nums[i];
            }
            else if(Math.abs(max2)<Math.abs(nums[i]))
            {
                max2=nums[i];
            }
        }
        long res=0;
        long mul=max1*max2;
        if(mul>0) res=mul*100000;
        else res=mul*(-100000);
        return res;
    }
}