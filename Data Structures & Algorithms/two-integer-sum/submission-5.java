class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        if(nums == null || nums.length == 0){
            return new int[0];
        }

        Map<Integer, Integer> map = new HashMap<>(nums.length * 2);

        for(int i = 0; i<nums.length; i++){
            int reqNumber = target - nums[i];
            if(map.containsKey(reqNumber)){
                return new int[]{map.get(reqNumber), i};
            }
            map.put(nums[i] , i);
        }
        return new int[0];
    }
}
