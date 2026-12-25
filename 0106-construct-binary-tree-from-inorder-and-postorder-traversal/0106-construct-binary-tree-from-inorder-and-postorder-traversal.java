class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder == null || postorder == null || inorder.length != postorder.length) {
            return null;
        }
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            hm.put(inorder[i], i);
        }
        return buildTreePostIn(
            inorder, 0, inorder.length - 1,
            postorder, 0, postorder.length - 1,
            hm
        );
    }

    private TreeNode buildTreePostIn(
            int[] inOrder, int is, int ie,
            int[] postOrder, int ps, int pe,
            HashMap<Integer, Integer> hm) {
        if (ps > pe || is > ie) return null;

        TreeNode root = new TreeNode(postOrder[pe]);
        int inRoot = hm.get(postOrder[pe]);
        int numsLeft = inRoot - is;

        root.left = buildTreePostIn(
            inOrder, is, inRoot - 1,
            postOrder, ps, ps + numsLeft - 1,
            hm
        );
        root.right = buildTreePostIn(
            inOrder, inRoot + 1, ie,
            postOrder, ps + numsLeft, pe - 1,
            hm
        );
        return root;
    }
}