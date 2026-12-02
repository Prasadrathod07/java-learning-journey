package AdvancedCoreAndBusinessLogic;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
//Stream API
/*
- processes elements from collections , arrays and other data sources withourt storing them
- Support both sequential and parallel processing

- Water Stream --> filter jasa layer ne ek ek stages ne water filter karto ha pn tasch kam karel
- fkt data process - not data collection


--> Steram can be created from collections , arrays or directly from specific values
    //From a collection
    Stream<Integer> s1 = list.stream();

    //from an Arryas
    Stream<Integer> s2 = Arrays.stream(arr)

    //From Specifid values
    Stream <Integer> s3 = Stream.of(10,20,30);


---> Stream pipline
    ==>> Intermediate Operations
               List.Stream()
                 .filter(x-> x>10)
                 .map(x -> x%2)
                 .toList() //---- what to do with this stream , how to end with this stream so this we need to use terminal operation



            --> stream methods -- we use for transform strem
                       - filter() // condition based filter
                       - map() // change values , transform
                       - flatMap() --> flatering operation
                       - sorted() --> Stateful
                       - distinct() -- keep unique values --> statefull (saglya elements la baghitlya shivay jau det nahi pude)
                       - limit()
                       - sorted()
                       - forEach()
                       - Count()
                       - anyMatch()
                       - mapToInt()
                       - mapToDouble()
                       - etc,..

            --> Source
                   - collection
                   - Arrays
                   - Stream .of()
                   - Infinite Stream




    ==>> Terminal Operations
           - final trigger for asa kahi kam kart jyane aapli stream thambven
           - if no terminal operation them stream will not execute
           - stop like break statement - after this stream will be dead


        //collecting results - toList () , collect()
        //reducing - reduce() , sum() , max() , avarage() , count()
        //Searching / matchig - findFirst() , findAny() , anyMatch() , allMatch()



           - forEach()
           - toList()
           - collect()
           - count()
           - finalFilter()
           - etc,..


primitive stream - IntStream , DoubleStream , LongStream

mapToInt(); - normal to preiitive convert
boxed() - premitive to normal

Infinite Stream
etc,.



---> Collector Interface
collect() --> expect collector --> strategy for collecting data
toList()
toSet()
toMap()
 */




public class StreamsJava {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>(List.of(12,34,42,2,5,1,9,87));




//        List<String> list = new ArrayList<>(List.of("Ahjfdl" , "Bhfds" , "Coiuewr" , "Ahjqwe" , "Coiupoi") );
//        //collector
//        Map<Integer , List<String>> mp = list.stream()
//
//                .collect(Collectors.groupingBy(x -> x.length()));

//        Map<Integer , String> mp = list.stream()
//                .collect(Collectors.toMap(
//                        x -> x.length(),
//                        x -> x
//                ));
//        System.out.println(mp);






        //Terminal Operation

//        Optional<Integer> sum = list.stream()
//                .reduce((a,b) -> a+b);
//        System.out.println(sum);


//        list.stream()
//             .forEach(System.out::println);

//        Set<Integer> set = list.stream()
//                .map(x -> x+1)
//                .collect(Collectors.toSet());
//                .toList() // converting to list

//        System.out.println(set);




//        Stream.iterate(1 , x -> x+1)
//               .limit(10)
//                .peek(System.out::println) // next operation chya adhi ks disel te baghayla
////                .map(x -> x*2)
////                .skip(5)
//               .forEach(System.out::println);


        //flatMap
//        List<List<Integer>> list2 = List.of(
//                List.of(1,2),
//                List.of(3,4)
//        );
//
//        list2.stream()
//                .flatMap( m -> m.stream())
//                .map(m -> m*2)
//                .forEach(System.out ::println);
//
//

        //stream with collection
//
//        Stream<Integer> x = list.stream();
//        x = x.filter(y -> y>10);
//        x = x.map(y -> y*2);
//        x.forEach(System.out ::println);

        //Intermediate Function
//        list.stream()
//                .filter(y -> y>10)
//                .map(y -> y*2)
//                .forEach(System.out ::println);


        //==>> Terminal Operations
//        List<Integer> nums = Arrays.asList(10,20,30);
//
//        System.out.println(nums.stream().count()); //3
//        System.out.println(nums.stream().anyMatch(n -> n>20)); //true


        //==>> Intermediate Operations
//        List<String> names = Arrays.asList("learning" , "Java" , "Stream");
//        List<String> result = names.stream()
//                .filter(s -> s.startsWith("S"))
//                .map(String :: toUpperCase)
//                .sorted()
//                .collect(Collectors.toList());
//        System.out.println(result); // [STREAM]




//        List<Integer> nums = Arrays.asList(1,2,3,4,5);
//        nums.stream()
//                .filter(n -> n % 2 == 0)
//                .forEach(System.out :: println);
//
//        nums.stream()
//                .filter(n -> n % 2 == 1)
//                .forEach(System.out::println);
    }
}
