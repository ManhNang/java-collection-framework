public class BST {
    protected TreeNode root;

    public BST() {
        this.root = null;
    }

    public void postorder() {
        postorder(root);
    }

    protected void postorder(TreeNode root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.element + " ");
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