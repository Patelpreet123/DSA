class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder s1=new StringBuilder();
        for(int i=0;i<words.length;i++){
            s1.append(words[i]);
            if(s1.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna