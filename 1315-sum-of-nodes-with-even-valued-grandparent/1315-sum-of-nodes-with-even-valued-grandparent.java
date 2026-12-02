
class Solution {
    public int sumEvenGrandparent(TreeNode root) {
        return sum(root, 0);
    }

    public int sum(TreeNode root, int ans) {
        if (root == null) return ans;

        if (root.val % 2 == 0) {

            if (root.left != null) {
                if (root.left.left != null) {
                    ans += root.left.left.val;
                }

                if (root.left.right != null) {
                    ans += root.left.right.val;
                }
            }

            if (root.right != null) {
                if (root.right.left != null) {
                    ans += root.right.left.val;
                }

                if (root.right.right != null) {
                    ans += root.right.right.val;
                }
            }
        }

        ans = sum(root.left, ans);
        ans = sum(root.right, ans);

        return ans;
    }
}
