import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        Comparator<Product> priceComparator = new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p2.getProductPrice(), p1.getProductPrice()); // highest first
            }
        };

        PriorityQueue<Product> queue = new PriorityQueue<>(priceComparator);

        queue.add(new Product(1, "Pen", 10.0));
        queue.add(new Product(2, "Notebook", 25.0));
        queue.add(new Product(3, "Bag", 400.0));
        queue.add(new Product(4, "Laptop", 60000.0));
        queue.add(new Product(5, "Mouse", 15.0));

        System.out.println("Processing products (highest price first):");
        while (!queue.isEmpty()) {
            Product p = queue.poll();
            System.out.println("Processing product: " + p);
        }
    }
}