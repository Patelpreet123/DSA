class Solution {
    public long countSubarrays(int[] nums) {
        long ans=0;
        List<int[]> x=new ArrayList<>();
        for(int x1:nums){
            List<int[]> y=new ArrayList<>();
            y.add(new int[]{x1,x1,1});
            for(int[] a:x){
                int a1=a[0]&x1;
                if(a1==0){
                    break;
                }
                int g=gcd(x1,a[1]);
                int[] l=y.get(y.size()-1);
                if(a1==l[0]&&g==l[1]){
                    l[2]=l[2]+a[2];
                }
                else{
                    y.add(new int[]{a1,g,a[2]});
                }
            }
            for(int[] y1:y){
                if(y1[0]==y1[1]){
                    ans+=y1[2];
                }
            }
            x=y;
        }
        return ans;
    }
    int gcd(int a,int b){
        if(a==0){
            return b;
        }
        return gcd(b%a,a);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna