import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Comparator;

public class ProductManager {
    public static List<Product> products = new LinkedList<>();

    public static void addProduct(Product newProduct) {
        products.add(newProduct);
    }

    public static void updateProduct(String id, String newName, int newPrice) {
        Iterator<Product> it = products.iterator();
        while (it.hasNext()) {
            Product p = it.next();
            if (p.id == id) {
                p.name = newName;
                p.price = newPrice;
            }
        }
    }

    public static void removeProduct(String id) {
        Iterator<Product> it = products.iterator();
        while (it.hasNext()) {
            Product p = it.next();
            if (p.id == id) {
                products.remove(p);
            }
        }
    }

    public static void display() {
        if (products.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        System.out.println("---Danh sách sản phẩm---");
        for (Product p : products) {
            System.out.println(p.toString());
        }
    }

    public static void searchProduct(String name) {
        for (Product p : products) {
            if (p.name.equalsIgnoreCase(name)) {
                System.out.println("Sản phẩm cần tìm: " + p.toString());
                return;
            }
        }

        System.out.println("Không có sản phẩm cần tìm trong danh sách!");
    }

    public static void sortProcduct(Comparator<Product> comparator) {
        Collections.sort(products, comparator);
    }

}

class PriceAscendingComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        return Double.compare(p1.price, p2.price);
    }
}

class PriceDescendingComparator implements Comparator<Product> {

    @Override
    public int compare(Product p1, Product p2) {
        return Double.compare(p2.price, p1.price);
    }
}