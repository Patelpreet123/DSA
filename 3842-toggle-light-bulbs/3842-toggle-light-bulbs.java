class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] a=new int[101];
        for(int i=0;i<bulbs.size();i++){
            if(a[bulbs.get(i)]==0){
                a[bulbs.get(i)]=1;
            }
            else{
                a[bulbs.get(i)]=0;
            }
        }
        ArrayList<Integer> l=new ArrayList<>();
        for(int i=0;i<101;i++){
            if(a[i]==1){
                l.add(i);
            }
        }
        return l;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna