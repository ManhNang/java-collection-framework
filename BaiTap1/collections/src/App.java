import java.util.Comparator;

public class App {
    public static void main(String[] args) {
        // Thêm sản phẩm
        ProductManager.addProduct(new Product("Q01", "Quần", 85000));
        ProductManager.addProduct(new Product("A02", "Áo", 110000));
        ProductManager.addProduct(new Product("S03", "Sịp", 30000));
        ProductManager.addProduct(new Product("G04", "Giày", 350000));
        System.out.println("Danh sách sản phẩm sau khi thêm");
        ProductManager.display();

        // Sửa sản phẩm A02
        ProductManager.updateProduct("A02", "Áo rách", 10000);
        // Xóa sản phẩm S03
        ProductManager.removeProduct("S03");
        System.out.println("Danh sách sản phẩm sau khi sửa và xóa");
        ProductManager.display();

        // Tìm kiếm Áo rách
        ProductManager.searchProduct("Áo rách");

        // Sắp xếp tăng dần, giảm dần
        Comparator ascending = new PriceAscendingComparator();
        ProductManager.sortProcduct(ascending);
        System.out.println("Danh sách sau khi sắp xếp tăng dần: ");
        ProductManager.display();
        Comparator descending = new PriceDescendingComparator();
        ProductManager.sortProcduct(descending);
        System.out.println("Danh sách sau khi sắp xếp giảm dần: ");
        ProductManager.display();

    }
}
