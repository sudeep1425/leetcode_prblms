class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hm = new HashMap<>();
        int count = 0;
        char f = s.charAt(0);
        for(char ch:s.toCharArray()){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int u = hm.size()-k;
        if(u<=0)return 0;
        int b[] = new int[hm.size()];
        int i = 0;
        for(int j:hm.values()){
            b[i++] = j;
        }
        Arrays.sort(b);
        int sum=0;
        for(int ki = 0;ki<u;ki++){
            sum += b[ki];
        }
        return sum;
    }
}