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
class Solution {
    static int postindex;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
    int n = inorder.length;
    postindex = n-1;
    return helper(inorder,postorder,0,n-1);
    }
    static TreeNode helper(int[] in, int[] post,int start,int end){
        if(start>end){
            return null;
        }
        TreeNode root = new TreeNode(post[postindex--]);
        int index = start;
        for(int i=start;i<=end;i++){
            if(in[i]==root.val){
                index=i;
            }
        }
        root.right = helper(in,post,index+1,end);
        root.left = helper(in,post,start,index-1);
        return root;
    }
}