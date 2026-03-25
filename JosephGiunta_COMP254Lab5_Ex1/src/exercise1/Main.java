package exercise1;

public class Main {
    public static void main(String[] args) {
        TreeNode n1 = new TreeNode(1);
        TreeNode n2 = new TreeNode(2);
        TreeNode n3 = new TreeNode(3);
        TreeNode n4 = new TreeNode(4);
        TreeNode n5 = new TreeNode(5);
        TreeNode n6 = new TreeNode(6);
        TreeNode n7 = new TreeNode(7);

        n1.left = n2;
        n1.right = n3;
        n2.parent = n1;
        n3.parent = n1;

        n2.left = n4;
        n2.right = n5;
        n4.parent = n2;
        n5.parent = n2;

        n3.left = n6;
        n3.right = n7;
        n6.parent = n3;
        n7.parent = n3;

        BinaryTree tree = new BinaryTree(n1);

        System.out.print("Preorder traversal: ");
        tree.preorderPrint();

        TreeNode[] testNodes = {n1, n2, n4, n5, n3, n6, n7};

        for (TreeNode node : testNodes) {
            TreeNode next = tree.preorderNext(node);

            if (next != null) {
                System.out.println("preorderNext(" + node.element + ") = " + next.element);
            } else {
                System.out.println("preorderNext(" + node.element + ") = null");
            }
        }

        System.out.println("Worst-case running time: O(h)");
    }
}