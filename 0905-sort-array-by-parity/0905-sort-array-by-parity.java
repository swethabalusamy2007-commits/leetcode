class Solution {
    public int[] sortArrayByParity(int[] nums) {
       int res[]=new int[nums.length];
       int start=0;
       int end=nums.length-1;
       for(int i=0;i<nums.length;i++){
       if(start<=end){
        if(nums[i]%2==0){
          res[start]=nums[i];
          start++;
        }
        else{
            res[end]=nums[i];
            end--;
        }
       }
       }
       return res;
    }
}