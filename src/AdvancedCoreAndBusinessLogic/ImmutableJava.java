package AdvancedCoreAndBusinessLogic;
//Immutable Class
/*
Rules or immutable object
- Mark my class final
- mark my instance variable as private and final
- no setters
- etc,.




*/

//example 1 : not purely immutable
final class Student10 {
    private int age;
    private String name;
    private final Collage collage;

    Student10 (int age , String name , Collage collage){
        this.age = age;
        this.name = name;
        this.collage = collage;
    }

    //getter
    public String getName(){
        return this.name;
    }

    public int getAge(){
        return this.age;
    }

    public Collage getCollage(){
        return this.collage;
    }

}


class Collage{
    String name;
    String address;

    Collage(String name , String address){
        this.name = name;
        this.address = address;
    }
}




//Immutable
final class Student11 {
    private int age2;
    private String name2;
    private final Collage2 collage2;

    Student11 (int age2 , String name2 , Collage2 collage2){
        this.age2 = age2;
        this.name2 = name2;
        this.collage2 = new Collage2(collage2.name2 , collage2.address2);
    }

    //getter
    public String getName(){
        return this.name2;
    }

    public int getAge(){
        return this.age2;
    }

    public Collage2 getCollage(){
        return new Collage2(this.collage2.name2 , this.collage2.address2); // defencive copy
    }

}


class Collage2{
    String name2;
    String address2;

    Collage2(String name2 , String address2){
        this.name2 = name2;
        this.address2 = address2;
    }
}


public class ImmutableJava {
    static void main(String[] args) {

        //example 2 : Immutable
        Collage2 collage2 = new Collage2("Adarsh Collage" , "Badlapur");

        Student11 s2 = new Student11(24, "Adarsh" , collage2);
        System.out.println(s2.getAge());
        System.out.println(s2.getName());
        System.out.println(s2.getCollage().name2); //Adarsh Collage

        s2.getCollage().name2 = "Vidya Vikas";
        System.out.println(s2.getCollage().name2); //Adarsh Collage



//example 1 : not purely immutable

        Collage collage = new Collage("Adarsh Collage" , "Badlapur");

        Student10 s1 = new Student10(24, "Adarsh" , collage);
        System.out.println(s1.getAge());
        System.out.println(s1.getName());
        System.out.println(s1.getCollage().name); //Adarsh Collage

        s1.getCollage().name = "Vidya Vikas";
        System.out.println(s1.getCollage().name); //Vidya Vikas





    }
}
