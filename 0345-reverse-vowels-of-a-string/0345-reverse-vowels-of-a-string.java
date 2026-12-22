class Solution {
    public String reverseVowels(String s) {
        char[] str = s.toCharArray();
        int i = 0;
        int j = str.length-1;
        while(i<j){
            char a = Character.toLowerCase(str[i]);
            char b = Character.toLowerCase(str[j]);
            if(!(a == 'a' || a=='e' || a=='i' || a=='o' || a=='u' )){
                i++;
                continue;
            }
            if(!(b == 'a' || b=='e' || b=='i' || b=='o' || b=='u')){
                j--;
                continue;
            }
            char temp = str[i];
            str[i]  = str[j];
            str[j] = temp;
            i++;
            j--;
        }
        String st = new String(str);
        return st;

    }
}