class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int[] p=new int[n];
        int x=1;
        p[0]=1;
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]){
                x++;
            }
            else{
                x=1;
            }
            p[i]=x;
        }
        int[] s=new int[n];
        x=1;
        s[n-1]=1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                x++;
            }
            else{
                x=1;
            }
            s[i]=x;
        }
        int ans=0;
        for(int i=0;i<n;i++){
            ans=Math.max(ans,Math.max(p[i],s[i]));
            if(i>=1){
                ans=Math.max(ans,s[i]+1);
            }
            if(i<=n-2){
                ans=Math.max(ans,p[i]+1);
            }
            if(i>=1&&i<=n-2&&nums[i-1]<=nums[i+1]){
                ans=Math.max(ans,p[i-1]+s[i+1]+1);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna