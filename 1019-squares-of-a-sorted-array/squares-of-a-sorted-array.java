class Solution {
    public int[] sortedSquares(int[] nums) {
        int i=0;
        int j=nums.length-1;
        int k = nums.length - 1;
        int temp[] = new int[nums.length];

        while(k>=0){
            if(Math.abs(nums[i]) < Math.abs(nums[j])){
                temp[k] = nums[j]*nums[j];
                j--;
                k--;
            }else{
                temp[k] = nums[i]*nums[i];
                i++;
                k--;
            }
        }

        return temp;

    }
}