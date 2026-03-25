package exercise2;

public class BinaryTree {
    TreeNode root;

    public BinaryTree(TreeNode root) {
        this.root = root;
    }

    public int printSubtreeHeights(TreeNode node) {
        if (node == null) {
            return -1;
        }

        int leftHeight = printSubtreeHeights(node.left);
        int rightHeight = printSubtreeHeights(node.right);

        int height = Math.max(leftHeight, rightHeight) + 1;

        System.out.println("Element: " + node.element + ", Height: " + height);

        return height;
    }
}