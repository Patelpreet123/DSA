class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int s,e;
        int sum=0,l=Integer.MAX_VALUE,a=-1;
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            s=i+1;
            e=nums.length-1;
            while(s<e){
                sum=nums[i]+nums[s]+nums[e];
                if(sum>target){
                    if((sum-target)<l){
                        l=sum-target;
                        a=sum;
                    }
                }
                else{
                    if((target-sum)<l){
                        l=target-sum;
                        a=sum;
                    }
                }
                if(sum>target){
                    e--;
                }
                else{
                    s++;
                }
            }
        }
        return a;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna