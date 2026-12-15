class Solution {
    public boolean exist(char[][] board, String word) {
        int n=board.length;
        int m=board[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]==word.charAt(0)){
                    if(dfs(board,i,j,word,0)){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    boolean dfs(char[][] board,int i,int j,String word,int idx){
        if(i<0||j<0||i>=board.length||j>=board[0].length||board[i][j]!=word.charAt(idx)){
            return false;
        }
        if(idx==word.length()-1){
            return true;
        }
        char t=board[i][j];
        board[i][j]='.';
        boolean u=dfs(board,i-1,j,word,idx+1);
        boolean d=dfs(board,i+1,j,word,idx+1);
        boolean l=dfs(board,i,j-1,word,idx+1);
        boolean r=dfs(board,i,j+1,word,idx+1);
        board[i][j]=t;
        return u||d||l||r;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna