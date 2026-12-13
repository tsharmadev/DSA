class Solution {
    private Map<Integer, Integer> inorderPos;
    private int postIdx;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        inorderPos = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderPos.put(inorder[i], i);
        }
        postIdx = postorder.length - 1;
        return buildSubtree(postorder, 0, inorder.length - 1);
    }

    private TreeNode buildSubtree(int[] postorder, int leftBound, int rightBound) {
        if (leftBound > rightBound) {
            return null;
        }

        int rootVal = postorder[postIdx--];
        TreeNode root = new TreeNode(rootVal);
        int mid = inorderPos.get(rootVal);

        root.right = buildSubtree(postorder, mid + 1, rightBound);
        root.left = buildSubtree(postorder, leftBound, mid - 1);

        return root;
    }
}