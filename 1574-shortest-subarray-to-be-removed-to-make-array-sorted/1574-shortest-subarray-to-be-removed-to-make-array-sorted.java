
class Solution {
    public int findLengthOfShortestSubarray(int[] arr) {

        int n = arr.length;

        int right = n - 1;

        // Find the longest sorted suffix
        while (right > 0 && arr[right - 1] <= arr[right]) {
            right--;
        }

        if (right == 0) return 0;

        int ans = right;
        int left = 0;

        // Find the longest sorted prefix
        while (left == 0 || arr[left - 1] <= arr[left]) {

            // Move right until arr[left] <= arr[right]
            while (right < n && arr[left] > arr[right]) {
                right++;
            }

            ans = Math.min(ans, right - left - 1);

            left++;

            if (left == n) break;
        }

        return ans;
    }
}
