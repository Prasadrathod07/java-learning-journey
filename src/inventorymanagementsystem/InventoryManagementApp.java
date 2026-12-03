package inventorymanagementsystem;

import inventorymanagementsystem.model.Product;
import inventorymanagementsystem.repository.InventoryRepository;
import inventorymanagementsystem.repository.InventoryRepositoryImpl;
import inventorymanagementsystem.service.InventoryService;
import inventorymanagementsystem.service.InventoryServiceImpl;

public class InventoryManagementApp {
    static void main(String[] args) {

        InventoryRepository repository = new InventoryRepositoryImpl();
        InventoryService service = new InventoryServiceImpl(repository);

        service.addProduct(new Product("P101" , "Laptop" , 55000.00 , 10));
        service.addProduct(new Product("P102" , "Mouse" , 250.00 , 10));

        service.getAllProduct().forEach(System.out::println);


        service.addStock("P101" , 5);
        System.out.println(service.getProductByID("P101"));
    }
}



