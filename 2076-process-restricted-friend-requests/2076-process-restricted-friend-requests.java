class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] ans=new boolean[requests.length];
        int[] p=new int[n];
        for(int i=0;i<n;i=-~i){
            p[i]=i;
        }
        for(int i=0;i<requests.length;i=-~i){
            int u=f(requests[i][0],p);
            int v=f(requests[i][1],p);
            if(u==v){
                ans[i]=true;
                continue;
            }
            int flg=0;
            for(int[] x:restrictions){
                int u1=f(x[0],p);
                int v1=f(x[1],p);
                if((u1==u&&v1==v)||(u1==v&&v1==u)){
                    flg=1;
                    break;
                }
            }
            if(flg==0){
                p[u]=v;
                ans[i]=true;
            }
        }
        return ans;
    }
    int f(int x,int[] p){
        if(x!=p[x]){
            p[x]=f(p[x],p);
        }
        return p[x];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna