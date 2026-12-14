class Solution {
    public int search(int[] nums, int target) {
        //track left  
        int left = 0; 
        //track right
        int right = nums.length - 1;

        //loop to iterate through array
        while(left <= right){
        // find mid
        int mid = left + (right - left) / 2;
        //compare if element isnt mid
        if(nums[mid] == target){
            return mid;
        }   //check if element at mid is smaller than target, if so incement left
            else if(nums[mid] < target){
                left = mid + 1;
            }
                else{
                    right =  mid - 1; //decrement right if mid is bigger than target
                }                  
        }
            return -1;
        
    }
}
