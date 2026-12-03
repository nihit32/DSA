class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int temp : nums){
            if(map.containsKey(temp)){
                map.put(temp, map.get(temp) + 1);
            }else{
                map.put(temp,1);
            }
        }

        int sum = 0;
        for(int temp : map.keySet()){
            if(map.get(temp) == 1){
                sum += temp;
            }
        }

        return sum;
    }
}