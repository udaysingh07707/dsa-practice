class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
      int i = 0;
      int j = 0;
      int len = 0;
      int n = nums.length;
      long sum = 0;
      while(j<n){
         sum += nums[j];
        while(sum + k < (long)nums[j] * (j-i+1) ){
            sum -= nums[i];
            i++;
        }
        len = Math.max(len,j-i+1);
        j++;
      }
      return len;
    }
}