class Solution {
    public String tree2str(TreeNode root) {

        if(root == null) return "";

        String ans = "" + root.val;

        if(root.left != null) {
            ans +="("+ tree2str(root.left)+")";
        } 
        else if(root.right != null) {
            ans += "()";
        }

        if(root.right != null) {
            ans +="("+ tree2str(root.right)+")";
        }

        

        return ans;
    }
}