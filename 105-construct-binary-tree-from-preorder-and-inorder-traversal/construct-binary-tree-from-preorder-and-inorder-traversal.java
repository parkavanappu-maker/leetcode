class Solution {
    int index = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return build(preorder, inorder, 0, inorder.length - 1);
        }
        public TreeNode build(int[] pre, int[] in,int start, int end) {
            if (start > end) return null;

            int val = pre[index++];
            TreeNode root = new TreeNode(val);

            int i = start;
            while (in[i] != val) i++;
        
            root.left = build(pre, in, start, i-1);
            root.right = build(pre, in, i+1, end);

            return root;        
        }

}