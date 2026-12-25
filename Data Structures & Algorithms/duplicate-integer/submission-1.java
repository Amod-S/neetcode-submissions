class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> myMap = new HashMap<>();
        if(nums.length == 0){
            return false;
        }
        myMap.put(nums[0],0);
        for(int i=1;i<nums.length;i++) {
            if(myMap.containsKey(nums[i])){
                return true;
            }
            myMap.put(nums[i],0);
        }
        return false;
    }
}