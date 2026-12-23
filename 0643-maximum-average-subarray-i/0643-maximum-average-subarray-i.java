class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int i = 0;
        int j = 0;
        double cur = 0;
        double maxavrg = Integer.MIN_VALUE;
        while(j<n){
            cur += ((double)nums[j])/k;
            if(j>=k-1){
                maxavrg = Math.max(maxavrg,cur);
                cur -= ((double)nums[i])/k;
                i++;
            }
            j++;
        }
        return maxavrg;
    }
}


















