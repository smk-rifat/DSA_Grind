class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length, one = 0, zero = 0, two = 0;

        for(int num : nums){
            if(num == 1){
                one++;
            } else if(num == 2){
                two++;
            } else {
                zero++;
            }
        }

        for(int i = 0; i < n; i++){
            if(zero > 0){
                nums[i] = 0;
                zero--;
            } else if(one > 0){
                nums[i] = 1;
                one--;
            } else {
                nums[i] = 2;
                two--;
            }
        }
    }
}