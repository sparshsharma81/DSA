import javax.swing.tree.TreeNode;

public class sum_of_leaf_nodes {
    /**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
    private static int sum=0;
    private static boolean check(TreeNode root){
        if(root == null)return false;
        if(root.left == null && root.right == null)return true;
        return false;
    }
    private static void leaf(TreeNode root){
        if(root == null)return;
        if(root.left == null && root.right == null)return;//not our bussiness;
        if(root.left != null || root.right !=null){
            TreeNode lef = null;
            TreeNode rig= null;
            if(root.left!=null)lef = root.left;
            if(root.right!=null)rig = root.right;


            if(lef.left == null && lef.right == null)sum+=lef.left.val;
        }
        leaf(root.left);
        leaf(root.right);
    }
    private static void leaf2(TreeNode root){
        if(root == null)return;
        if(root.left!=null){
            if(check(root.left)){
                sum+=root.left.val;
            }
        }
        leaf2(root.left);
        leaf2(root.right);
    }
    public int sumOfLeftLeaves(TreeNode root) {
        sum =0;
        leaf2(root);
        return sum;
    }
}
