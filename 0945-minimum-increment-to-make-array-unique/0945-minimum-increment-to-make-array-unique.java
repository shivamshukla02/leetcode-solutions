class Solution {
    public int minIncrementForUnique(int[] nums) {
        Arrays.sort(nums);
        int c=0;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i] == nums[i+1]){
                nums[i+1]+=1;
                c++;}
                if(nums[i]>nums[i+1]){
                    int target = nums[i] + 1;
                c += target - nums[i + 1];
                nums[i + 1] = target;}}
                    return c;
        
    }
}