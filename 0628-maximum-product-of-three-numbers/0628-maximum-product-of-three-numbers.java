class Solution {
    public int maximumProduct(int[] nums) {
       for(int i=0;i<nums.length;i++){
        for(int j=0;j<nums.length-i-1;j++){
            if(nums[j]>nums[j+1]){
                int temp=nums[j];
                nums[j]=nums[j+1];
                nums[j+1]=temp;
            }
        }
       }
      int n=nums.length;
      int op1=nums[n-1]*nums[n-2]*nums[n-3];
      int op2=nums[0]*nums[1]*nums[n-1];
      return Math.max(op1,op2);
    }
}