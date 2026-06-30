public class BST {
    protected TreeNode root;

    public BST() {
        this.root = null;
    }

    public void preorder() {
        preorder(root);
    }

    protected void preorder(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.element + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public boolean insert(int element) {
        if (root == null) {
            root = new TreeNode(element);
        } else {
            TreeNode parent = null;
            TreeNode current = root;
            while (current != null) {
                if (element < current.element) {
                    parent = current;
                    current = current.left;
                } else if (element > current.element) {
                    parent = current;
                    current = current.right;
                } else {
                    return false;
                }
            }
            if (element < parent.element) {
                parent.left = new TreeNode(element);
            } else {
                parent.right = new TreeNode(element);
            }
        }
        return true;
    }
}