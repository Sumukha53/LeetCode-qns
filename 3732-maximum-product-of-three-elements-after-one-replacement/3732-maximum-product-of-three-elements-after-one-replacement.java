class Solution {
    public long maxProduct(int[] nums) {
        long l=Integer.MIN_VALUE,s=Integer.MAX_VALUE,sl=Integer.MIN_VALUE,ss=Integer.MAX_VALUE;
        for(int i:nums){
            if(i>l){
                sl=l;
                l=i;
            }
            else if(i>sl)sl=i;
            if(i<s){
                ss=s;
                s=i;
            }
            else if(i<ss)ss=i;
        }
        return Math.max(l*sl*100000,Math.max(s*ss*100000,-l*s*100000));
    }
}