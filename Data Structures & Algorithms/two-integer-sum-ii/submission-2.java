class Solution {
    public int[] twoSum(int[] num, int target) {
        //leftmost element
        int left = 0;
        //righmost element
        int right = num.length - 1;

        //loop to iterate
        while(left < right){
            //declare sum
            int sum = num[left] + num[right];
            //check if right + left == target
            if(sum == target){
                //return array with indexes
                return new int [] {left + 1, right + 1};
            } 
            else if(sum < target ){
                //increases the sum
                left++;
               
            } else{
                //decreases the sum
                 right--;
            }
        }

        //return statement if nothing found
         return new int [] {-1, -1};
    }
}
