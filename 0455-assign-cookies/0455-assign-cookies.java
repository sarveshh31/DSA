class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int n = g.length;
        int m = s.length;

        Arrays.sort(g);
        Arrays.sort(s);

        if(n == 0 || m == 0){
            return 0;
        }
        
        else{
            int l = 0;
            int r = 0;

            while(l<m && r<n){
                if(s[l] >= g[r]){
                    r+=1;
                }
                l+=1;
            }
            return r;
        }  
    }
}