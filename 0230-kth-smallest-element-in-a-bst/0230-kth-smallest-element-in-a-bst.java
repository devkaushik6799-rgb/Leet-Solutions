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
    private int cntSmallest = 0;
    private int cntLargest = 0;
    private int cntKthSmallest = -1;
    private int cntKthLargest = -1;
    private void findSmallest(TreeNode root, int k){
        if(root == null || cntSmallest >= k){
            return;
        }
        findSmallest(root.left, k);
        cntSmallest++;
        if(cntSmallest == k){
            cntKthSmallest = root.val;
            return;
        }
        findSmallest(root.right, k);
    }
    private void findLargest(TreeNode root, int k){
        if(root == null || cntLargest >= k){
            return;
        }
        findLargest(root.right, k);
        cntLargest++;
        if(cntLargest == k){
            cntKthLargest = root.val;
            return;
        }
        findLargest(root.left, k);
    }
    public int kthSmallest(TreeNode root, int k) {
        findSmallest(root, k);
        return cntKthSmallest;
    }
}