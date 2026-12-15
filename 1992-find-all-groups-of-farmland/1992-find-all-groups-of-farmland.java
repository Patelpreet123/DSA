class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        List<int[]> ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    int r=j+1;
                    int d=i+1;
                    while(r<m&&land[i][r]==1){
                        r++;
                    }
                    while(d<n&&land[d][j]==1){
                        d++;
                    }
                    ans.add(new int[]{i,j,d-1,r-1});
                    for(int i1=i;i1<d;i1++){
                        for(int j1=j;j1<r;j1++){
                            land[i1][j1]=0;
                        }
                    }
                }
            }
        }
        int[][] a=new int[ans.size()][4];
        for(int i=0;i<ans.size();i++){
            a[i]=ans.get(i);
        }
        return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna