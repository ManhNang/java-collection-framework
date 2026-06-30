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

    public boolean delete(int element) {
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
                break;
            }
        }

        if (current == null) {
            return false;
        }

        if (current.left == null) {
            if (parent == null) {
                root = current.right;
            } else {
                if (element < parent.element) {
                    parent.left = current.right;
                } else {
                    parent.right = current.right;
                }
            }
        } else {
            TreeNode parentOfRightMost = current;
            TreeNode rightMost = current.left;

            while (rightMost.right != null) {
                parentOfRightMost = rightMost;
                rightMost = rightMost.right;
            }
            current.element = rightMost.element;

            if (parentOfRightMost.right == rightMost) {
                parentOfRightMost.right = rightMost.left;
            } else {
                parentOfRightMost.left = rightMost.left;
            }
        }
        return true;
    }
}