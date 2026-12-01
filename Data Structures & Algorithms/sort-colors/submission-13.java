class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        int left = 0, right = n - 1, m = 0;
        int idx = 0;
        while(m <= right){
            if(nums[m] == 0){
              swap(nums, m, left);
              left++;
              m++;
            } else if(nums[m] == 2){
              swap(nums, m, right); 
              right--;
            } else {  
              m++;
            }
        }
    }
    void swap(int[] nums, int l, int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }
}