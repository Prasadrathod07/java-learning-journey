package inventorymanagementsystem.exception;

// Extending RuntimeException to create customer exception
// create a constructor to accepting a string messga ena dused super(message) to pass to RuntimeException


public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException (String message){
        super(message);
    }
}
