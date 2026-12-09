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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer,Integer> inorderMap = new HashMap<>();

        for(int i=0;i<inorder.length;i++)
            inorderMap.put(inorder[i],i);

        return helper(0,0,inorder.length-1,preorder,inorderMap);
    }

    public TreeNode helper(int preStart,int inStart,int inEnd,int[] preorder,Map<Integer,Integer> inorderMap){
        if(preStart>preorder.length-1||inStart>inEnd)
            return null;

        TreeNode root = new TreeNode(preorder[preStart]);
        int inIndex = inorderMap.get(preorder[preStart]);

        root.left = helper(preStart+1,inStart,inIndex-1,preorder,inorderMap);
        root.right = helper(preStart+inIndex-inStart+1,inIndex+1,inEnd,preorder,inorderMap);
        return root;
    }
}