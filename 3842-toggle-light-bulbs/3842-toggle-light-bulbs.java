class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] a = new boolean[101];
        for(int i : bulbs){
            a[i] = !a[i];
        }
        List<Integer> ls = new ArrayList<>();
        for(int i = 1;i<101;i++){
            if(a[i]){
                ls.add(i);
            }
        }
        return ls;
    }
}