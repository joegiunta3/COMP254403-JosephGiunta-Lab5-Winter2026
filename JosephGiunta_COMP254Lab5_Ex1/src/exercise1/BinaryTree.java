package exercise1;

public class BinaryTree {
    TreeNode root;

    public BinaryTree(TreeNode root) {
        this.root = root;
    }

    public TreeNode preorderNext(TreeNode p) {
        if (p == null) {
            return null;
        }

        if (p.left != null) {
            return p.left;
        }

        if (p.right != null) {
            return p.right;
        }

        TreeNode walk = p;

        while (walk.parent != null) {
            if (walk.parent.left == walk && walk.parent.right != null) {
                return walk.parent.right;
            }
            walk = walk.parent;
        }

        return null;
    }

    public void preorderPrint() {
        preorderPrint(root);
        System.out.println();
    }

    private void preorderPrint(TreeNode node) {
        if (node == null) {
            return;
        }

        System.out.print(node.element + " ");
        preorderPrint(node.left);
        preorderPrint(node.right);
    }
}