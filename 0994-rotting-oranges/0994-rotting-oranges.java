class Solution {
    public int orangesRotting(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]> q=new LinkedList<>();
        int f=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
                if(grid[i][j]==1){
                    f++;
                }
            }
        }
        int x=0;
        while(!q.isEmpty()&&f>0){
            int s=q.size();
            for(int k=0;k<s;k++){
                int[] t=q.remove();
                int i=t[0];
                int j=t[1];
                if(i+1<m&&grid[i+1][j]==1){
                    grid[i+1][j]=2;
                    q.add(new int[]{i+1,j});
                    f--;
                }
                if(i-1>=0&&grid[i-1][j]==1){
                    grid[i-1][j]=2;
                    q.add(new int[]{i-1,j});
                    f--;
                }
                if(j+1<n&&grid[i][j+1]==1){
                    grid[i][j+1]=2;
                    q.add(new int[]{i,j+1});
                    f--;
                }
                if(j-1>=0&&grid[i][j-1]==1){
                    grid[i][j-1]=2;
                    q.add(new int[]{i,j-1});
                    f--;
                }
            }
            x++;
        }
        return f==0?x:-1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna