class Solution {
    public int minimumRecolors(String blocks, int k) {
        int count = 0;
        int i = 0;
        int n = blocks.length();
        int j = 0;
        int maggie = Integer.MAX_VALUE;
        while(j<n){
            if(blocks.charAt(j) == 'W'){
                count++;
            }
            if(j>=k-1){
                maggie = Math.min(count,maggie);
                if(blocks.charAt(i) == 'W') count--;
                i++;
            }
            j++;
        }
        return maggie;
    }
}