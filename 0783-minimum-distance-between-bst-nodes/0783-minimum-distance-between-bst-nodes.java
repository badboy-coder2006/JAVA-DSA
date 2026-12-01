
class Solution {

    int min = Integer.MAX_VALUE;
    TreeNode prev = null;

    public int minDiffInBST(TreeNode root) {

        inorder(root);

        return min;
    }

    public void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        // Left subtree
        inorder(root.left);

        // Process current node
        if (prev != null) {
            min = Math.min(min, root.val - prev.val);
        }

        prev = root;

        // Right subtree
        inorder(root.right);
    }
}
