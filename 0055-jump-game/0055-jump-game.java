class Solution {
    public boolean canJump(int[] nums) {

        int maxReach = 0;

        for(int i=0; i<nums.length; i++){

            // Check wether the index is reachable 
            if(i > maxReach){
                return false;
            }

            // Update the maxReach 
            maxReach = Math.max(maxReach, i+nums[i]);


            // if it reaches size of array then true
            if( maxReach > nums.length-1){

                return true;
            }
        }
        
        return true;
        
    }
}