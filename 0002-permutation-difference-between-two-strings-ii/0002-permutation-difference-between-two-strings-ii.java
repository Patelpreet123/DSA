class Solution {
    public long findPermutationDifference(String s, String t) {
        int n=s.length();
        int[] a=new int[n];
        int[] b=new int[n];
        for(int i=0;i<n;i++){
            a[i]=(s.charAt(i)-'a')*n+i;
            b[i]=(t.charAt(i)-'a')*n+i;
        }
        Arrays.sort(a);
        Arrays.sort(b);
        long ans=0;
        for(int i=0;i<n;i++){
            int a1=a[i]%n;
            int b1=b[i]%n;
            ans+=Math.abs(a1-b1);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna