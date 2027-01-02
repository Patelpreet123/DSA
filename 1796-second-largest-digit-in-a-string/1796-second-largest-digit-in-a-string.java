class Solution {
    public int secondHighest(String s) {
        int m=-1;
        int sm=-1;
        for(char c:s.toCharArray()){
            if(c>='0'&&c<='9'){
                int d=c-'0';
                if(d>m){
                    sm=m;
                    m=d;
                }
                else if(d>sm&&d<m){
                    sm=d;
                }
            }
        }
        return sm;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna