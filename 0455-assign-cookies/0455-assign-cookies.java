class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int count=0;
        Arrays.sort(g);
        Arrays.sort(s);
int i=0;int j=0;
        for(;i<g.length && j < s.length;){
            if(g[i] <= s[j]){
                i++;
                j++;
                count++;
            }else{ //if(g[i] >= s[j])
                j++;
            }
        }
        return count;

    }
}