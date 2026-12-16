class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        
        int trap = 0;
        int l = 0, r = height.length - 1;
        int leftMax = 0, rightMax = 0;
        
        while (l < r) {
            if (height[l] < height[r]) {
                if (height[l] >= leftMax) {
                    leftMax = height[l];
                } else {
                    trap += leftMax - height[l];
                }
                l++;
            } else {
                if (height[r] >= rightMax) {
                    rightMax = height[r];
                } else {
                    trap += rightMax - height[r];
                }
                r--;
            }
        }
        return trap;
    }
}