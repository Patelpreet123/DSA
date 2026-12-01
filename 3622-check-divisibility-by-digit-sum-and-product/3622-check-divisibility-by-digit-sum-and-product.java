class Solution {
    public boolean checkDivisibility(int n) {
        int t=n;
        int s=0,p=1;
        while(t!=0){
            int r=t%10;
            s+=r;
            p*=r;
            t=t/10;
        }
        return n%(s+p)==0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna