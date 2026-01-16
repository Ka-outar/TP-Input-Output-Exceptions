import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements IProductService {
    private List<Product> products = new ArrayList<>();
    private String fileName = "products.dat";

    @Override
    public void add(Product p) {
        products.add(p);
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Product> getAll() {
        File f = new File(fileName);
        if (f.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                products = (List<Product>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error loading: " + e.getMessage());
            }
        }
        return products;
    }

    @Override
    public Product findById(long id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public void delete(long id) {
        Product p = findById(id);
        if (p != null) {
            products.remove(p);
            System.out.println("Product deleted.");
        } else {
            System.out.println("Product not found.");
        }
    }

    @Override
    public void saveAll() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(products);
            System.out.println("Saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
}