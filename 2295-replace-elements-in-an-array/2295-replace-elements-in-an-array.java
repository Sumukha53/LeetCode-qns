class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>m=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],i);
        }
        for(int[] i:operations){
            nums[m.get(i[0])]=i[1];
            m.put(i[1],m.get(i[0]));
        }
        return nums;
    }
}