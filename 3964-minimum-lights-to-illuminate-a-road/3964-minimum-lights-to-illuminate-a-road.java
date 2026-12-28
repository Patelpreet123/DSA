class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] x=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);
                x[l]++;
                x[r+1]--;
            }
        }
        int[] x1=new int[n];
        int s=0;
        for(int i=0;i<n;i++){
            s=s+x[i];
            if(s>0){
                x1[i]=1;
            }
        }
        int a=0;
        int i=0;
        while(i<n){
            if(x1[i]==0){
                a++;
                i=i+3;
            }
            else{
                i++;
            }
        }
        return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna