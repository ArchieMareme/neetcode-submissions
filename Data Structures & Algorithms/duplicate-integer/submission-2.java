class Solution {
    public boolean hasDuplicate(int[] nums) {
        //Sort Array
        Arrays.sort(nums);
        //iterarte through the Array
        for(int i = 0; i < nums.length - 1; i++) {
            //Compare adjacent Elements
            if(nums[i] == nums[i + 1]) {
            //return true ifduplicates exist
            return true;
            }
        }
        //return false otherwise
        return false;
    }
}