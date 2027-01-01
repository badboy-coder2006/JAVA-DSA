class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int n = nums.length;

        int[] arr = nums.clone();

        Arrays.sort(arr);


        int l=0;
        int r =n-1;

        while(l<n && arr[l]==nums[l]){
            l++;
        } 

        if(l==n){
            return 0;
        } 

        while(r>=0 && arr[r]==nums[r] )  {
            r--;
        }    

        return r-l+1;
    }
}