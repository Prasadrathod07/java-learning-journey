package CodeReadingAndDubugging;
import java.util.*;
/*
Smart step into - on which step where to go purtucularly , dubut panel threr 3 dots and there we have step into

variable breakpoints
method breakpoints
steam chain
move to cursor
exception breakpoints
evaluate expressions
Threads & Dumps


install - java stream debugger with ctrl + alt + s

"""Verdent ai""" --> plan the api before writing code
*/

public class AdvancedBreakpoints {

    static int addNumbers(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = addNumbers(5, 3);
        System.out.println("Sum: " + result);



    List <Integer> numbers = Arrays.asList(2,3,4,5,6,78,7,8,9,10);
    double avg = numbers.stream()
            .mapToInt(Integer::intValue)
            .average()
            .orElse(0.0);
}
}