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

        System.out.println("---KIỂM TRA THAO TÁC TÌM KIẾM---");
        // Trường hợp 1: Tìm phần tử CÓ TỒN TẠI trong cây
        // Kết quả mong đợi: true
        int searchKey1 = 19;
        System.out.println("Tìm kiếm số " + searchKey1 + ": " + tree.search(searchKey1));

        // Kết quả mong đợi: true
        int searchKey2 = 42;
        System.out.println("Tìm kiếm số " + searchKey2 + ": " + tree.search(searchKey2));

        // Trường hợp 2: Tìm phần tử KHÔNG TỒN TẠI trong cây
        // Kết quả mong đợi: false
        int searchKey3 = 99;
        System.out.println("Tìm kiếm số " + searchKey3 + ": " + tree.search(searchKey3));

        // Kết quả mong đợi: false
        int searchKey4 = 15;
        System.out.println("Tìm kiếm số " + searchKey4 + ": " + tree.search(searchKey4));

    }
}