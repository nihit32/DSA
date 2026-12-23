class Solution {
    public int[] sortArrayByParityII(int[] nums) {
         int even = 0;
         int odd = 1;
         int i = 0;
         int temp[] = new int[nums.length];
         while(i<nums.length){
            if(nums[i]%2==0){ 
                temp[even] = nums[i];
                even+=2;
            }
            else{
                temp[odd] = nums[i];
                odd+=2;
            }
            i++;
         }

         return temp;
    }
}