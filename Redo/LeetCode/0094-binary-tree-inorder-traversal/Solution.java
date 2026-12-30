import java.util.*;

/*
 * 94. Binary Tree Inorder Traversal (Easy)
 *
 * Inorder means left subtree, node, right subtree. To avoid recursion, use an explicit stack. Push the current node and keep going left as far as possible. Then pop a node, record it, and move to its right child. Repeat until both the current pointer and the stack are empty.
 *
 * Time O(n), space O(h), where h is the tree height.
 */
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            res.add(cur.val);
            cur = cur.right;
        }
        return res;
    }
}
