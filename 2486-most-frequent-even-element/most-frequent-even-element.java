class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int temp : nums){
            if(temp%2==0){
                if(map.containsKey(temp)){
                    map.put(temp,map.get(temp) + 1);
                }else{
                    map.put(temp, 1);
                }
            }
        }
        int maxfreq = 0 , ans = -1;
        for(int temp : map.keySet()){
             if(map.get(temp) > maxfreq){
                maxfreq = map.get(temp);
                ans = temp;
             }
             else if(map.get(temp) == maxfreq){
                ans = Math.min(temp , ans);
             }
        }
        if(map.isEmpty()) return -1;
        return ans;
    }
}