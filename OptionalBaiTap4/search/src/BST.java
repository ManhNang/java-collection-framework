public class BST {
    protected TreeNode root;

    public BST() {
        this.root = null;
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

    public boolean search(int element) {
        TreeNode current = root;

        while (current != null) {
            if (element < current.element) {
                current = current.left;
            } else if (element > current.element) {
                current = current.right;
            } else {
                return true;
            }
        }

        return false;
    }
}