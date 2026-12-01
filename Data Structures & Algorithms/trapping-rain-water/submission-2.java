class Solution {
    public int trap(int[] height) {
        int left=0;
        int right=height.length-1;
        int trapped=0;
        int leftMax=0;
        int rightMax=0;
        while(left<right){
            leftMax=Math.max(leftMax,height[left]);
            rightMax=Math.max(rightMax,height[right]);
            if(leftMax<=rightMax){
                left++;
                trapped+=Math.max(0,leftMax-height[left]);
            }else{
                right--;
                trapped+=Math.max(0,rightMax-height[right]);
            }
            
        }
        return trapped;
    }
}
