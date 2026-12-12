class Solution {
    public long maxProduct(int[] nums) {
        long a=0,b=0;
        for(int x:nums){
            int t=Math.abs(x);
            if(t>a){
                b=a;
                a=t;
            }
            else if(t>b){
                b=t;
            }
        }
        return 100000l*a*b;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna