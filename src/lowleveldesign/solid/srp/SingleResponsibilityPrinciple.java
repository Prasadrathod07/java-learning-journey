package lowleveldesign.solid.srp;

/*
   S - Single responsibility principle :
       --> a class should have only one reason to change
       --> a class should do only one thing   eg. Use TV remote only for TV not for fridge

*/

class product {
    String name;
    Double price;

    product(String name , Double price){
        this.name = name;
        this.price = price;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    @Override
    public String toString(){
        return name + price;
    }

}

public class SingleResponsibilityPrinciple {





}
