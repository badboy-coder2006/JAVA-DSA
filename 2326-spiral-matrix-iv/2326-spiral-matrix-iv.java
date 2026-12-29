
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {

        int[][] ans = new int[m][n];

        // Fill all cells with -1
        for (int i = 0; i < m; i++) {
            Arrays.fill(ans[i], -1);
        }

        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;

        ListNode curr = head;

        while (curr != null && top <= bottom && left <= right) {

            // Left to Right
            for (int i = left; i <= right && curr != null; i++) {
                ans[top][i] = curr.val;
                curr = curr.next;
            }
            top++;

            // Top to Bottom
            for (int i = top; i <= bottom && curr != null; i++) {
                ans[i][right] = curr.val;
                curr = curr.next;
            }
            right--;

            // Right to Left
            for (int i = right; i >= left && curr != null; i--) {
                ans[bottom][i] = curr.val;
                curr = curr.next;
            }
            bottom--;

            // Bottom to Top
            for (int i = bottom; i >= top && curr != null; i--) {
                ans[i][left] = curr.val;
                curr = curr.next;
            }
            left++;
        }

        return ans;
    }
}
