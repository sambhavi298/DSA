import java.util.*;

/*
 * 99. Recover Binary Search Tree (Medium)
 *
 * Swapping two nodes of a BST leaves its inorder sequence sorted except for one or two "descents" (places where a value is greater than the next). If the swapped nodes are adjacent in the order there is one descent, otherwise two. The first node to fix is the larger value at the first descent. The second is the smaller value at the last descent. Find them during an inorder walk, then swap their values. A Morris traversal would bring the extra space to O(1) if the follow-up asks for it.
 *
 * Time O(n), space O(h).
 */
class Solution {
    public void recoverTree(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root, prev = null, first = null, second = null;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            if (prev != null && prev.val > cur.val) {
                if (first == null) first = prev;
                second = cur;
            }
            prev = cur;
            cur = cur.right;
        }
        int tmp = first.val;
        first.val = second.val;
        second.val = tmp;
    }
}
