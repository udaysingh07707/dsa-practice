class Solution {
    static boolean chk(String str,int i,int j){
        int n = str.length();
        int s = i;
        int e = j;
        while(s<e){
          if(str.charAt(s) != str.charAt(e) ) return false;
          s++;;
          e--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int i = 0;
        int j = s.length()-1;
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                boolean a = chk(s,i+1,j);
                boolean b = chk(s,i,j-1);
                return a || b;
            }else{
                i++;
                j--;
            }
        }
        return true;

    }
}