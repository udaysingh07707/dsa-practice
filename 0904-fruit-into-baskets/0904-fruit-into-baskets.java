class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int i = 0, j = 0;
        int n  = fruits.length;
        int len = Integer.MIN_VALUE;
        while(j<n){
            mp.put(fruits[j],mp.getOrDefault(fruits[j],0) + 1);
            while(mp.size()>2){
                  mp.put(fruits[i],mp.getOrDefault(fruits[i],0) - 1);
                  if(mp.get(fruits[i]) == 0){
                    mp.remove(fruits[i]);
                  }
                  i++;
            }
            len = Math.max(len,j-i+1);
            j++;
        }
        return len ==Integer.MIN_VALUE?0:len ;
    }
}