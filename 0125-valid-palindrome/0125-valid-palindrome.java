class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();

        int i = 0;
        int j = n-1;
        while(j>i){
            if(!Character.isLetterOrDigit(s.charAt(i))) i++;
            else if(!Character.isLetterOrDigit(s.charAt(j))) j--;
            else if(Character.toUpperCase(s.charAt(i)) != Character.toUpperCase(s.charAt(j))){
                return false;
            }else{
                i++;
                j--;
            }
        }
         return true;
    }
}