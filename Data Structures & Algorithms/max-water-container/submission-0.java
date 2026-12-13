class Solution {
    public int maxArea(int[] heights) {
        //max area
        int maxArea = 0;
        //int left
        int left = 0;
        //int right
        int right= heights.length - 1;

        //loop to iterate through array
        while(left < right){
            //calculate area from min height and width(right - left)
            int currentArea = Math.min(heights[left], heights[right]) * (right - left);

            //track max area
            if(currentArea > maxArea){
                maxArea = currentArea;
            }
            //incerment or decrement
            if(heights[left] < heights[right]){
                left++;
            } else {
                right--;
            }   
        }
            //return statement
            return maxArea;
    }
}
