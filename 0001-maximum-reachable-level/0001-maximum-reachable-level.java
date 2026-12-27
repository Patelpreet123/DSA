class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100){
            int t1=slowRate;
            if(x<70){
                t1=fastRate;
            }
            if(t>=t1){
                t=t-t1;
                x++;
            }
            else{
                break;
            }
        }
        return x;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna