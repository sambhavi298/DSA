import java.util.*;

/*
 * 95. Unique Binary Search Trees II (Medium)
 *
 * To build every BST on values `lo..hi`, pick each value `r` in turn as the root. Every BST on `lo..r-1` can be the left subtree and every BST on `r+1..hi` the right subtree, so combine all pairs. An empty range yields a single `null` tree, which keeps the pairing loops uniform. Subtrees are shared between results, which LeetCode accepts since the trees are only read.
 *
 * The output has Catalan(n) trees, about 4^n / n^1.5. Time and space are proportional to that growth, roughly O(4^n / √n) when node sharing is counted.
 */
class Solution {
    public List<TreeNode> generateTrees(int n) {
        return build(1, n);
    }

    private List<TreeNode> build(int lo, int hi) {
        List<TreeNode> res = new ArrayList<>();
        if (lo > hi) {
            res.add(null);
            return res;
        }
        for (int r = lo; r <= hi; r++) {
            List<TreeNode> lefts = build(lo, r - 1);
            List<TreeNode> rights = build(r + 1, hi);
            for (TreeNode l : lefts) {
                for (TreeNode rt : rights) {
                    TreeNode root = new TreeNode(r);
                    root.left = l;
                    root.right = rt;
                    res.add(root);
                }
            }
        }
        return res;
    }
}
