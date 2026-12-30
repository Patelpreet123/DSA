class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> m=new HashMap<>();
        for(String x:arr){
            if(m.containsKey(x)){
                m.put(x,m.get(x)+1);
            }
            else{
                m.put(x,1);
            }
        }
        for(String x:arr){
            if(m.get(x)==1){
                k--;
                if(k==0){
                    return x;
                }
            }
        }
        return "";
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna