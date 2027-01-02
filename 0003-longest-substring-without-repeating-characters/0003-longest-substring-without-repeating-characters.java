class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int n = s.length();
        int j = 0;
        HashMap<Character,Integer> mp =  new HashMap<>();
        int len = Integer.MIN_VALUE;
        // while(j<n){
        //     mp.put(s.charAt(j),mp.getOrDefault(s.charAt(j),0)+1);
        //     while(mp.get(s.charAt(j))!=1){
        //         mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0) - 1);
        //         i++;
        //     }
        //     len = Math.max(len,j-i+1);
        //     j++;
        // }
        while(j<n){
            while(mp.containsKey(s.charAt(j))){
                mp.remove(s.charAt(i));
                i++;
            }
            mp.put(s.charAt(j),1);
            len = Math.max(len,j-i+1);
            j++;
        }
        return len == Integer.MIN_VALUE?0:len;

    }
}