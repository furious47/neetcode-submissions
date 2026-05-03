class Solution {
    public int trap(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        int total = 0;

        int l = 0;
        int r = height.length - 1;

        int maxLeft = height[0];
        int maxRight = height[height.length - 1];

        while(l < r) {
            if (maxLeft < maxRight) {
                l++;
                maxLeft = Math.max(maxLeft, height[l]);
                total += maxLeft - height[l];
            } else {
                r--;
                maxRight = Math.max(maxRight, height[r]);
                total += maxRight - height[r];
            }
        }

        return total;

    }
}
