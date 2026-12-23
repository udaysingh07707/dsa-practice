class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i = 0;
        int j = 0;
        int cur = 0;
        int n = nums.length;
        int len = Integer.MAX_VALUE;
        while(j<n){
            cur += nums[j];
            while(cur>=target){
               len = Math.min(len,j-i+1);
                cur -= nums[i];
                i++;
            }
            j++;
        }
        return (len == Integer.MAX_VALUE)?0:len ;
    }

}