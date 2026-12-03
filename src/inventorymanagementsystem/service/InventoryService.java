package inventorymanagementsystem.service;

import inventorymanagementsystem.model.Product;

import java.util.List;
import java.util.Optional;

public interface InventoryService {
    public void addProduct(Product product);
    public Product getProductByID(String id);
    public List<Product> getAllProduct();
    public void addStock (String productId , int quantity);
    public void sellProduct(String productId , int quantity);
    public void deleteProduct(String id);

}
