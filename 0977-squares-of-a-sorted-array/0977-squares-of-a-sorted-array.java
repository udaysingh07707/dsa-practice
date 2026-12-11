class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int i = 0;
        int j = n-1;
        int[] arr = new int[n];
        int l = n-1;
        while(j>=i){
            int sq1 = nums[i]*nums[i];
            int sq2 = nums[j]*nums[j];
            if(sq1 < sq2 ){
                arr[l] = sq2;
                j--;
                
            }else{
                arr[l] = sq1;
                i++;
            }
            l--;
        }
        return arr;
    }

}