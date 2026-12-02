class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n=nums.length;
        int leftSum=0;
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=leftSum;
            leftSum+=nums[i];
        }
        int rightSum=0;
        for(int i=n-1;i>=0;i--)
        {
            arr[i]=Math.abs(arr[i]-rightSum);
            rightSum+=nums[i];
            
        }
        return arr;
    }
}