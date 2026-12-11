class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        // int ans=0;
        // while(numAdults>0 && numChildren>0){
        //     int cand=12;
        //     numAdults=Math.max(0,numAdults)
        // }
        return Math.min(((numAdults+numChildren)/12),numChildren/8)*5;
    }
}