package inventorymanagementsystem.repository;

import inventorymanagementsystem.model.Product;

import java.util.*;

public class InventoryRepositoryImpl implements InventoryRepository {

    private final Map<String , Product> storage = new HashMap<>();

    @Override
    public void save(Product product) {
        storage.put(product.getId() , product);
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(String id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(String id) {
        return storage.containsKey(id);
    }
}
