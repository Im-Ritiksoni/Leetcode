class Solution {
    public int[] shuffle(int[] nums, int n) {
        int arr[]=new int[2*n];
        int m=0;
       for(int i=0;i<n;i++){
        arr[m++]=nums[i];
        arr[m++]=nums[i+n];
       }
       return arr;
    }
}