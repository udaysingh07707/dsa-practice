class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int a = Integer.MIN_VALUE;
        int i = 0;
        int j = n-1;
        while(j>i){
            a = Math.max(a,Math.min(height[i],height[j]) * (j-i));
            if(height[i] > height[j]) j--;
            else i++; 
        }
        return a;
    }
}