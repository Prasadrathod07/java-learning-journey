package inventorymanagementsystem.service;

import inventorymanagementsystem.exception.InsufficientStockException;
import inventorymanagementsystem.exception.ProductNotFoundException;
import inventorymanagementsystem.model.Product;
import inventorymanagementsystem.repository.InventoryRepository;

import java.util.List;
import java.util.Optional;


public class InventoryServiceImpl implements InventoryService{

    private final InventoryRepository repository;

    public InventoryServiceImpl (InventoryRepository repository){
        this.repository = repository;
    }

    @Override
    public void addProduct(Product product) {
        if (product == null || product.getQuantity()<0 || product.getPrice()<0){
            throw new IllegalArgumentException("Invalid Product details");
        }
        if (repository.existsById(product.getId())){
            throw new IllegalArgumentException("Product already exist");
        }
        repository.save(product);
    }


    @Override
    public Product getProductByID(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with id : " + id));
    }

    @Override
    public List<Product> getAllProduct() {
        return repository.findAll();
    }

    @Override
    public void addStock(String productId, int quantity) {
        if (quantity<=0){
            throw new IllegalArgumentException("Invalid quanity");
        }
        Product product = getProductByID(productId);
        product.setQuantity(product.getQuantity() + quantity);
        repository.save(product);
    }

    @Override
    public void sellProduct(String productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity to sell must be greater than 0");
        }
        Product product = getProductByID(productId);
        if (product.getQuantity() < quantity) {
            throw new InsufficientStockException("Insufficient stock for product id: " + productId
                    + ". Available: " + product.getQuantity() + ", Requested: " + quantity);
        }
        product.setQuantity(product.getQuantity() - quantity);
        repository.save(product);
    }

    @Override
    public void deleteProduct(String id) {
        if (!repository.existsById(id)) {
            throw new ProductNotFoundException("Cannot delete. Product not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
