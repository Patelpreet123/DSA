class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<land.length;i++){
            for(int j=0;j<land[0].length;j++){
                if(land[i][j]==1){
                    int[] x={i,j,i,j};
                    dfs(land,i,j,x);
                    ans.add(x);
                }
            }
        }
        int[][] a=new int[ans.size()][4];
        for(int i=0;i<ans.size();i++){
            a[i]=ans.get(i);
        }
        return a;
    }
    void dfs(int[][] land,int i,int j,int[] x){
        if(i<0||j<0||i>=land.length||j>=land[0].length||land[i][j]==0){
            return;
        }
        land[i][j]=0;
        x[2]=Math.max(i,x[2]);
        x[3]=Math.max(j,x[3]);
        dfs(land,i+1,j,x);
        dfs(land,i,j+1,x);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna