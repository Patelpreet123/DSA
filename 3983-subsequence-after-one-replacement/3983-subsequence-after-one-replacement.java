class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n==1){
            return true;
        }
        if(n>m){
            return false;
        }
        int[] x1=new int[n];
        int[] x2=new int[n];
        for(int i=0;i<n;i++){
            x1[i]=-1;
            x2[i]=-1;
        }
        int j=0;
        for(int i=0;i<n;i++){
            while(j<m&&t.charAt(j)!=s.charAt(i)){
                j++;
            }
            if(j<m){
                x1[i]=j;
                j++;
            }
            else{
                break;
            }
        }
        j=m-1;
        for(int i=n-1;i>=0;i--){
            while(j>=0&&t.charAt(j)!=s.charAt(i)){
                j--;
            }
            if(j>=0){
                x2[i]=j;
                j--;
            }
            else{
                break;
            }
        }
        if(x1[n-1]!=-1){
            return true;
        }
        if(x2[1]!=-1&&x2[1]>=1){
            return true;
        }
        if(x1[n-2]!=-1&&x1[n-2]<=m-2){
            return true;
        }
        for(int i=1;i<=n-2;i++){
            if(x1[i-1]!=-1&&x2[i+1]!=-1&&x2[i+1]-x1[i-1]>=2){
                return true;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna