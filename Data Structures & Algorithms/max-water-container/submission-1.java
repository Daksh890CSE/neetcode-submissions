class Solution {
    public int maxArea(int[] heights) {
        int left=0;
        int right= heights.length - 1;
        int max=0;
        while(left<right){
            int container=Math.min(heights[left],heights[right])*(right-left);
            if(heights[left]<=heights[right]){
                left++;
            }else{
                right--;
            }
            max=Math.max(max,container);
        }
        return max;
    }
}
