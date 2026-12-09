class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int j=0; //first element unique 
        for(int i=1;i<n;i++){
            if(nums[i]!=nums[j]){
                j++;
                nums[j]=nums[i];
            }
        }
        return j+1;    //we are only updating the length
    }
}