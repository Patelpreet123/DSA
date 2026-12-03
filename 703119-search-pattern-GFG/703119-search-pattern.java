class Solution {
    ArrayList<Integer> search(String pat, String txt) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<=txt.length()-pat.length();i++){
            int t=i;
            int x=0;
            for(int j=0;j<pat.length();j++){
                if(pat.charAt(j)!=txt.charAt(t)){
                    break;
                }
                x++;
                t++;
            }
            if(x==pat.length()){
                ans.add(i);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna