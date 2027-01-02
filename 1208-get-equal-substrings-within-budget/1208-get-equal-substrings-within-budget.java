class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int i = 0;
        int j = 0;
        int n = s.length();
        int len = Integer.MIN_VALUE;
        while (j < n) {
            int c = Math.abs(s.charAt(j) - t.charAt(j));
            maxCost -= c;
            while (maxCost < 0) {
                int k = Math.abs(s.charAt(i) - t.charAt(i));
                maxCost += k;
                i++;
            }
            len = Math.max(len, j - i + 1);
            j++;
        }
        return len;
    }
}