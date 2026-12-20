class  MaximumSumCircularSubarray{
    public int maxSubarraySumCircular(int[] nums) {
        int max=nums[0],min=nums[0];
        int curMax=0,curMin=0;
        int total=0;
        for(int num:nums){
            curMax=Math.max(curMax+num,num);
            max=Math.max(curMax,max);
            curMin=Math.min(curMin+num,num);
            min=Math.min(curMin,min);
            total+=num;
        }
        if(max<0)
            return max;
        return Math.max(max,total-min);
    }
}