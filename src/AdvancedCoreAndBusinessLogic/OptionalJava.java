package AdvancedCoreAndBusinessLogic;
import java.util.Optional;
import java.util.*;


//Optional Classes
// may or may not contain --> optional
// -- we use opetional for saying callar that this can return null also - null point exception
        /*

        - we use get() to find value by its key but if value dose not exist there then get return null
        - Optional is a container who have data and also he can have null
        - NullPointerException Yayla nako mahnun


        getting value from optional :
          - name.get()
          - name.isPresent()
          - name.ifPresent()

          - orElse()
          - orElseGet()
          - ifPresentorElse()

         */

//Optional Transformation
/*
map() - if value present then apply the map and return optional. else remains empty
flatMap() -
filter()
 */

public class OptionalJava {

    static class User{
        public Address address;
    }
    static class Address{
        public String city;
    }

    private static Optional<User> getUser(){
        Address a = new Address();
        a.city = "Pune";

        User u = new User();
        u.address = a;

        return Optional.of(u);

    }

    public static void main(String[] args){

//Optional Transformation --> Map
        Optional<User> user = getUser();
        user.map(x -> x.address)
                .map(y -> y.city)
                .ifPresent(System.out :: println);



        //eg
        String nameFromDB = null;
        Optional<String> optName = Optional.ofNullable(nameFromDB); // ofNullable - value null aso kivha naso tila optional box madhe pack kara
        if(optName.isPresent()){
            System.out.println("Name " + optName.get());
        }else{
            System.out.println("No name");
        }

        String finalName = optName.orElse("Guest User");
        System.out.println("Welcome " + finalName);






        Optional<String> name = Optional.of("Lion");
        Optional <String> noName = Optional.empty();
//        Optional <String> noName = Optional.of("XYZ");
//        System.out.println(name.isPresent()); // true


        //ifPresent()
        name.ifPresent(n -> System.out.println("Hello " + n)); //Hello lion

        //orElse()
//        System.out.println(name.orElse("Guest")); //lion
//        System.out.println(noName.orElse("Guest")); //Guest


        //checking that value
//        System.out.println(noName.isEmpty()); // false
//        System.out.println(noName.isPresent()); //true


//        Optional<String> name = getName();
//        if(name.isPresent()){
//            System.out.println(name.get());
//        }

//        System.out.println(name.orElse("Unknown"));

//        System.out.println(name.get());
    }

//    public static Optional<String> getName(){
//        return Optional.ofNullable(null);
//        return Optional.ofNullable("Krishna");
//        return Optional.empty();
//        return Optional.of("Radha");
//    }

}
