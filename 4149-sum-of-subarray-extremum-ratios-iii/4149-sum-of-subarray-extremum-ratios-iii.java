class Solution {
    public long extremumRatioSum(int[] nums) {
        int n=nums.length;
        int i=0,j=0;
        long ans=0;
        while(j<n){
            while(j<n && nums[i]==nums[j]){
                j++;
            }
            long cnt=j-i;
            ans+=(cnt*(cnt+1))>>1;
            i=j;
        }
        return ans;
    }
}