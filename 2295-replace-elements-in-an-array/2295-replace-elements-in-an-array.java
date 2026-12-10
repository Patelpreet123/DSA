class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> m=new HashMap<>();
        HashMap<Integer,Integer> m1=new HashMap<>();
        for(int[] x:operations){
            if(m1.containsKey(x[0])){
                int t=m1.get(x[0]);
                m.put(t,x[1]);
                m1.remove(x[0]);
                m1.put(x[1],t);
                continue;
            }
            m.put(x[0],x[1]);
            m1.put(x[1],x[0]);
        }
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(m.containsKey(nums[i])){
                ans[i]=m.get(nums[i]);
            }
            else{
                ans[i]=nums[i];
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna