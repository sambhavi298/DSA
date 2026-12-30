/*
 * 100. Same Tree (Easy)
 *
 * Two trees are the same if they have the same shape and the same values. Compare them recursively. If either node is `null`, they match only when both are `null`. Otherwise the values must be equal, and the left subtrees and the right subtrees must each be the same.
 *
 * Time O(min(n, m)), since the walk stops at the first difference. Space O(h) for the recursion.
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        return p.val == q.val
            && isSameTree(p.left, q.left)
            && isSameTree(p.right, q.right);
    }
}
