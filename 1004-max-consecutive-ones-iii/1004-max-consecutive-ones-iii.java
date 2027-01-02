class Solution {
    public int longestOnes(int[] nums, int k) {
        int i = 0;
        int j = 0;
        int noz = 0;
        int noo = 0;
        int len = Integer.MIN_VALUE;
        int n = nums.length;
        while(j<n){
            if(nums[j] == 1) noo++;
            else noz++;
            while(noz>k){
                if(nums[i] == 0) noz--;
                else noo--;
                i++;
            }
            len  = Math.max(len,j-i+1);
            j++;
        }
        return len;
    }
}