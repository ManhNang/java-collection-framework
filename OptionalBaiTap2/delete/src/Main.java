public class Main {
    public static void main(String[] args) {
        BST tree = new BST();

        tree.insert(27);
        tree.insert(14);
        tree.insert(35);
        tree.insert(10);
        tree.insert(19);
        tree.insert(31);
        tree.insert(42);

        System.out.print("Cây trước khi xóa (Postorder): ");
        tree.postorder();
        System.out.println();

        tree.delete(10);
        System.out.print("Sau khi xóa nút 10: ");
        tree.postorder();
        System.out.println();

        tree.delete(35);
        System.out.print("Sau khi xóa nút 35: ");
        tree.postorder();
        System.out.println();
    }
}