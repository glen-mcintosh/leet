import java.util.*;

public static class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

static class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {

    List<List<Integer>> solution = new ArrayList<>();
    Queue<TreeNode> queue = new LinkedList<>();

    if (root == null) {
        return solution;
    }

    queue.offer(root);

    while (!queue.isEmpty()) {
        List<Integer> treeLevel = new ArrayList<>();

        int levelSize = queue.size();
        

        for (int i = 0; i < levelSize; i++){
            TreeNode current = queue.poll();
            treeLevel.add(current.val);
            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
        }

        if (!treeLevel.isEmpty()){
            solution.add(treeLevel);
        }
    }
        return solution;
    }
}










public static void main(String[] args) {
    Solution solution = new Solution();

    TreeNode[] testCases = {
        // Test 1: Standard example
        //       3
        //      / \
        //     9   20
        //        /  \
        //       15   7
        new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20,
                new TreeNode(15),
                new TreeNode(7))),

        // Test 2: Single node
        new TreeNode(1),

        // Test 3: Empty tree
        null,

        // Test 4: Complete binary tree
        //       1
        //      / \
        //     2   3
        //    / \ / \
        //   4  5 6  7
        new TreeNode(1,
            new TreeNode(2,
                new TreeNode(4),
                new TreeNode(5)),
            new TreeNode(3,
                new TreeNode(6),
                new TreeNode(7))),

        // Test 5: Left-skewed tree
        new TreeNode(1,
            new TreeNode(2,
                new TreeNode(3),
                null),
            null),

        // Test 6: Right-skewed tree
        new TreeNode(1,
            null,
            new TreeNode(2,
                null,
                new TreeNode(3))),

        // Test 7: Unbalanced tree
        //       1
        //      / \
        //     2   3
        //      \   \
        //       4   5
        new TreeNode(1,
            new TreeNode(2,
                null,
                new TreeNode(4)),
            new TreeNode(3,
                null,
                new TreeNode(5))),

        // Test 8: Duplicate values
        new TreeNode(1,
            new TreeNode(1),
            new TreeNode(1)),

        // Test 9: Negative values
        new TreeNode(-1,
            new TreeNode(-2),
            new TreeNode(-3))
    };

    List<List<List<Integer>>> expected = List.of(
        List.of(List.of(3), List.of(9, 20), List.of(15, 7)),
        List.of(List.of(1)),
        List.of(),
        List.of(List.of(1), List.of(2, 3), List.of(4, 5, 6, 7)),
        List.of(List.of(1), List.of(2), List.of(3)),
        List.of(List.of(1), List.of(2), List.of(3)),
        List.of(List.of(1), List.of(2, 3), List.of(4, 5)),
        List.of(List.of(1), List.of(1, 1)),
        List.of(List.of(-1), List.of(-2, -3))
    );

    for (int i = 0; i < testCases.length; i++) {
        try {
            List<List<Integer>> result =
                solution.levelOrder(testCases[i]);

            System.out.printf(
                "%s | Test %d | Expected: %s | Actual: %s%n",
                expected.get(i).equals(result) ? "PASS" : "FAIL",
                i + 1,
                expected.get(i),
                result
            );

        } catch (Exception e) {
            System.out.printf(
                "ERROR | Test %d | %s%n",
                i + 1,
                e.getMessage()
            );
        }
    }
}