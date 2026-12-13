class Solution {
public:
    int maximumPossibleSize(vector<int>& nums) {
        int c = 0;
        int max = nums[0];
        for (int i = 1; i < nums.size(); i++) {
            if (nums[i] < max) {
                c++;
            } else {
                max = nums[i];
            }
        }
        return nums.size() - c;
    }
};