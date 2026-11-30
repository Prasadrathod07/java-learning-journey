package AdvancedCoreAndBusinessLogic;
import java.util.*;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static java.io.IO.print;
//giving importance to behaviour independently

/*
//comparator interface

only one abstract method

lambda Expression:
- lambda is a short block of cod ethat takes i n parameters and returns a value
- lambdas look similar to methods but they do not need a name and they can be writter right inside a method body

syntax :
        parameter -> expression //--> the simplest lambda expression contains a single parameter and an expression
        (parameter1 , parameter2) -> expression //--> to use more than one parameter , swap them in parentheses


*/

/*
4 core interfaces
                - Function
                - Consumer
                - Supplier
                - Predicate

---> Function :
              (take input give o/p)
              Syntax :
                     interface Function<T,R>{
                     R apply(T t);
                     }


        //Function interface
        Function<Integer , Integer> square = x -> x*x;  // square ya variable madhe aapan sangun thevle ki konti pn x value aali tr ticha x*x karaycha
//        System.out.println(square.apply(5)); //25 , apply he Function interface madhe ekmev abstract method aahe

        //Function<Integer , Integer> Square = x -> x + x;


        //Consumer<T>
           // input gheun output denar nahi fkt print karel
        Consumer<Integer> print = x -> System.out.println(x);
//        print.accept(7);


        //Supplier<T>
           // input ghet nahi output deto. input na gheta output deto
        Supplier<Double> randomValue = () -> Math.random();
//        System.out.println(randomValue.get());


        //Predicate
           // take some input and return a boolean value
        Predicate<Integer> isEven = x -> x % 2 == 0;
//        System.out.println(isEven.test(8));


//        Predicate<Integer> isEvenn = x -> x % 2 == 0;
//        System.out.println(isEvenn.test(10));
*/


//---> Primitive Functional Interfaces
//Function(Primitive family banavali )
                   /*
                      - IntFunction<T>
                      - LongFunction<T>
                      - DoubleFunction<T>

                      - ToIntFunction<T>
                      - ToLongFunction<T>
                      - toDoubleFunction<T>
                    */

//---> Primitive Consumer Family
                    /*
                    -IntConsumer --> int to void
                    -LongConsumer  --> long to void
                    -DoubleConsumer --> double to void

                    - ObjIntConsumer --> (T , int) return void
                    - ObjLongConsumer --> (T , Long) return void
                    - ObjLongConsumer

                     */

//---> Primitive Suppllier family
                   /*
                   IntSupplier --> void to int
                   LongSupplier --> void to long
                   DoubleSupplier --> Void to Double
                    */

//---> Primitive Predicate
                  /*
                  IntPredicate
                  LongPredicate
                  DoublePredicate
                   */

//---> Primitive operator family
                /*
                IntUnary operator
                etc,.
                 */



//===========>>>>> Method Reference
/*
ClassName :: MethodName
*/


//--> functional composition



/*
---> andThen()
Function<T , R> --> f
Function<T , R> --> g

f.andThen(g); //--> first do f and then g


eg.
        Function<Integer,Integer> add = x -> x+2;
        Function<Integer,Integer> multiply = x -> x*3;

        int ans = add.apply(add.apply(2));

        int ans2 = add.andThen(multiply).apply(5);
        System.out.println(ans);
        System.out.println(ans2);


MethodReference also can we use with andThen

 */

// -----> Compose
/*
opposite work of andThen -- right to left and andThen work as left to right
function f= x->x+2
        g = x->x*2

        f.Compose(g) -> f(g(x))
        f.andThen(g) -> g(f(x))

*/

//Predicate chaining
/*
and()
or()
negate()
   eg:  Predicate<Integer> isGreater = x -> x>100;
        Predicate<Integer> isEven = x -> x%2 ==0;

        System.out.println(isGreater.and(isEven).test(102));

 */
//example Predicate chaining
class Student{
    int marks;
    int age;

    public Student(int marks , int age){
        this.marks = marks;
        this.age = age;
    }
}


//Consumer Chaining
//print console , print log , etc


//interface Animal{
//    public void animalSound();
//    public void sleep();
//}
//
//class pig implements Animal(){
//    public void animalSound(){
//        System.out.println("pig sayd : wee wee");
//    }
//
//    public void sleep(){
//        System.out.println("Zzzz");
//    }
//}

// --> example of lambda expression
//@FunctionalInterface
//interface Calculator{
//    int calculate(int a, int b);
//
//}


//class Addition implements Calculator{
//    @Override
//    public int calculator(int a , int b){
//        return a + b ;
//    }
//}
//
//class Multiply implements Calculator{
//    @Override
//    public int calculator(int a , int b){
//        return a * b;
//    }
//}



public class LambdaAndFunctionalInterfaces {
    public void main (String[] args) {

        //example Predicate chaining
        Predicate<Student> pass = s -> s.marks >= 40;
        Predicate<Student> isAdult = s -> s.age>= 18;

        Predicate<Student> isEligibile = pass.and(isAdult);
        System.out.println(isEligibile.test(new Student(50,19)));


        //Predicate chaining --> and , or , negate
        Predicate<Integer> isGreater = x -> x>100;
        Predicate<Integer> isEven = x -> x%2 ==0;

//        System.out.println(isGreater.and(isEven).test(102));
//        Predicate<Integer> result = isGreater.and(isEven);




        //--> functional composition
        //(x+2) *3
//        Function<Integer , Integer> equation = x ->((x+2)*3);
//        System.out.println(equation.apply(2));

        Function<Integer,Integer> add = x -> x+2;
        Function<Integer,Integer> multiply = x -> x*3;

        int ans = add.apply(add.apply(2));

        int ans2 = add.andThen(multiply).apply(5);
//        System.out.println(ans);
//        System.out.println(ans2);



//        List<Integer> list = new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9,0));

//        for(Integer i : list){
//            System.out.println(i);
//        }

//        list.forEach(x -> System.out.println(x));



        //Function interface
        Function<Integer , Integer> square = x -> x*x;  // square ya variable madhe aapan sangun thevle ki konti pn x value aali tr ticha x*x karaycha
//        System.out.println(square.apply(5)); //25 , apply he Function interface madhe ekmev abstract method aahe

        //Function<Integer , Integer> Square = x -> x + x;


        //Consumer<T>
           // input gheun output denar nahi fkt print karel
        Consumer<Integer> print = x -> System.out.println(x);
//        print.accept(7);


        //Supplier<T>
           // input ghet nahi output deto. input na gheta output deto
        Supplier<Double> randomValue = () -> Math.random();
//        System.out.println(randomValue.get());


        //Predicate
           // take some input and return a boolean value
//        Predicate<Integer> isEven = x -> x % 2 == 0;
//        System.out.println(isEven.test(8));


//        Predicate<Integer> isEvenn = x -> x % 2 == 0;
//        System.out.println(isEvenn.test(10));



// --> example of lambda expression
//        Calculator c = (a,b) -> a + b;
//        print(5,4,c);

//        print(1,2,(a,b) -> a *b);

//        Calculator c = new Addition();
//        int sum = c.calculator(5,4);
//        System.out.println(sum);


//ArrayList<Integer> numbers = new ArrayList<>();
//numbers.add(2);
//numbers.add(5);
//
//numbers.forEach((n) -> {
//    System.out.println(n);
//});




//        pig myPig = new pig();
//        myPig.animalSound();
//        myPig.sleep();
    }

    // --> example of lambda expression
//    public static void print (int a , int b , Calculator c){
//        System.out.println(c.calculate(a,b));
//    }


}
