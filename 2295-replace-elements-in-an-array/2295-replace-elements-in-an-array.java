class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int rl=operations.length;
        HashMap<Integer,Integer> hmop = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hmop.put(nums[i],i);
        }
        for(int i=0;i<rl;i++)
        {
            int idx=hmop.get(operations[i][0]);
            nums[idx]=operations[i][1];
            hmop.remove(operations[i][0]);
            hmop.put(operations[i][1],idx);
        }
        return nums;
    }
}