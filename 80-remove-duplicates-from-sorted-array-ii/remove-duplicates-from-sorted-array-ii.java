class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        if(n<=2){
            return n;
        }
        int j=0;
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);

            if(map.get(nums[i])<=2){
                nums[j]=nums[i];
                j++;
            }
        }
        return j;
    }
}