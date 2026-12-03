package inventorymanagementsystem.repository;
import inventorymanagementsystem.model.Product;
import java.util.List;
import java.util.Optional;

// store keeper la konte konte mahiti lagel ani to konte buttons dabel tyavarun empty methods ethe defind karne
/*
---> Defines only basic CRUD operations for data storage
(save, findById, findAll, deleteById, existsById).
---->  Multiple business actions (add, restock, sell) reuse the same save() method here.
 */

public interface InventoryRepository {
    public void save(Product product);
    public Optional<Product> findById(String id);
    public List<Product> findAll();
    public void deleteById(String id);
    public boolean existsById(String id);
}
