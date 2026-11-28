class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        sort(nums, 0, nums.length - 1);
        return nums;
    }
    void sort(int[] nums, int s, int e){
        if(s >= e) return;
        int m = (s + e)/2;
        sort(nums, s, m);
        sort(nums, m + 1, e);
        merge(nums, s, m, e);
    }
    void merge(int[] nums, int s, int m, int e){
        int[] ans = new int[e - s + 1];
        int left = s, right = m + 1;
        int idx = 0;
        while(left <= m && right <= e){
            if(nums[left] <= nums[right]){
                ans[idx++] = nums[left];
                left++;
            } else {
                ans[idx++] = nums[right++];
            }
        }
        while(left <= m){
            ans[idx++] = nums[left++];
        }
        while(right <= e){
            ans[idx++] = nums[right++];
        }
        for(int i = s; i <= e; i++){
            nums[i] = ans[i - s];
        }
    }
}