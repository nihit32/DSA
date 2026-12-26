class Solution {
    public int pivotIndex(int[] nums) {
        int x = 0;
        int y = 0;
        for(int i=0; i<nums.length; i++){
            x += nums[i];
        }
        for(int i=0; i<nums.length; i++){
            if((x-y-nums[i]) != y){
                y += nums[i];
            }else{
                return i;
            }
        }

        return -1;
    }
}