class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int right=heights.length -1;
        int maxarea = 0;

        while(left < right){

            int width=Math.min(heights[left],heights[right]);
            int length=right - left;
            int area;
            area = (width * length);
            maxarea = Math.max(maxarea, area);
            if(heights[left] < heights[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxarea;
    }
}
