class Solution {
    ArrayList<Integer> search(String pat, String txt) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>();
        long mod=1000000007;
        long x=0;
        long h=0;
        long pow=1;
        for(int i=0;i<pat.length();i++){
            x=(x*31+(pat.charAt(i)-'a'+1))%mod;
            h=(h*31+(txt.charAt(i)-'a'+1))%mod;
            if(i!=pat.length()-1){
                pow=(pow*31)%mod;
            }
        }
        int i=0,j=pat.length();
        while(j<txt.length()){
            if(h==x){
                ans.add(i);
            }
            int p=txt.charAt(i)-'a'+1;
            long rem = (p * pow) % mod;
            h = (((h - rem + mod) % mod) * 31 + (txt.charAt(j) - 'a' + 1)) % mod;
            // System.out.println(h);
            i++;
            j++;
        }
        if(h==x){
            ans.add(i);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna