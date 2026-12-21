class Solution {
    public void duplicateZeros(int[] arr) {
        int[] nums = new int[arr.length];
        int i=0;
        int j=0;

        while(i<arr.length && j<arr.length){
            if(arr[i] != 0){
                nums[j] = arr[i];
                i++;
                j++;
            }
            else{
                j+=2;
                i++;
            }
        }

        for(int k=0; k<nums.length; k++){
            arr[k] = nums[k];
        }

    }
}