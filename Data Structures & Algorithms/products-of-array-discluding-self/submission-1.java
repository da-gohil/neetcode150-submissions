class Solution {
    public int[] productExceptSelf(int[] nums) {
        

        if(nums == null || nums.length == 0){
            return new int [0];
        }

        int n = nums.length;
        int[] res = new int[n];

        res[0] = 1;
        //left to right 
        for(int i = 1; i<n; i++){
            res[i] = res[i-1] * nums[i-1];
        }

        int suffix = 1;
        // right to left
        for(int i = n-1; i >= 0; i--){
            res[i] = res[i] * suffix;
            suffix = suffix * nums[i]; 
        }
        return res;
    }
}  
