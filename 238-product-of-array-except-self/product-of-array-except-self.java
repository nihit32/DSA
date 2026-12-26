class Solution {
    public int[] productExceptSelf(int[] nums) {
        int TotalProduct = 1 , count = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == 0) count++;
            if(nums[i] != 0){
                TotalProduct *= nums[i];
            }
        }
        for(int i=0; i<nums.length; i++){
            if(count > 1) nums[i] = 0;
            else if(count == 1){
                if(nums[i] == 0) nums[i] = TotalProduct;
                else nums[i] = 0;
            }
            else if(count == 0) nums[i] = TotalProduct/nums[i];
        }

        return nums;
    }
}