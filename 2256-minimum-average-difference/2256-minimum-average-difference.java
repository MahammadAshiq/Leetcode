class Solution {
    public int minimumAverageDifference(int[] nums) {
       long fsum=0;
       long bsum=0;
       int n=nums.length;
       long min=Integer.MAX_VALUE;
       long a,b;
       int idx=-1;
       for(int i=0;i<n;i++)
       {
            bsum=bsum+nums[i];
       }
       for(int i=0;i<n;i++)
       {
            fsum=fsum+nums[i];
            bsum=bsum-nums[i];
            a=(fsum/(i+1));
            if(i!=n-1)
            {
                b=bsum/(n-i-1);
            }
            else b=0;
            long x=Math.abs(a-b);
            if(min>x)
            {
                System.out.println("min="+min+" and x="+x);
                min=x;
                idx=i;
            }
       }
       return idx;
    }
}