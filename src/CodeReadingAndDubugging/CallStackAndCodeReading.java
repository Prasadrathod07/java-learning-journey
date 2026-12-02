package CodeReadingAndDubugging;

// Right click -> Debug 'CallStackTracingDemo.main()' (or click the green Bug icon on top)

/*
Call Stack & Root-Cause Analysis
  - Call Stack (Frames tab in Debug window) shows the exact chain of methods that ran
  - Order is always: Newest method on TOP --> Oldest method (main) at BOTTOM
  - When code crashes, red error lines in console are called a "Stack Trace"

  How to find Root Cause:
    1. Put a breakpoint on the line where error happens
    2. Start Debug mode (Shift + F9)
    3. Look at "Frames" tab (bottom-left) and click on older methods below
    4. Check "Variables" tab to see which method created the bad/null value

  why:
    The line where code crashes is often NOT where the mistake happened.
    Call Stack lets us travel backward in time to find the real root cause.


    - konte method konakadun call jhali tya yadila (list/chain) 'call stack' mahntat

        Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "c" is null
	    at CodeReadingAndDubugging.CallStackAndCodeReading.stepTwo(CallStackAndCodeReading.java:39)
	    at CodeReadingAndDubugging.CallStackAndCodeReading.stepOne(CallStackAndCodeReading.java:34)
	    at CodeReadingAndDubugging.CallStackAndCodeReading.main(CallStackAndCodeReading.java:30)

	- yamadhe stepTwo stop jhala tr tyane check kela ki yala previous method ne error handle kelay ka mg to as main kade gela
	  ya chain la eka kadun dusrya kade jane yalach call stack mahntat

*/

/*
Reading Unfamiliar Java Code (How to read code written by someone else)
  - Rule 1 (Top-Down): Never read code line-by-line from line 1. First, find the main() or starting method.
  - Rule 2 (Follow the Flow): Understand what a method does from its name, and use shortcuts to look inside it.

  Shortcuts for Reading Code:
    - Ctrl + B        --> Jump to where this method or variable is actually written (Go to Declaration)
    - Ctrl + Alt + <- --> Go back to the exact line where you came from (Navigate Back)
    - Alt + F7        --> Find all places in the project where this method is used (Find Usages)
    - Ctrl + F12      --> See a list of all methods inside the current file in one click (File Structure)

  why:
    Big projects have thousands of lines of code. Instead of reading every single line,
    we use these shortcuts to quickly follow the main path (flow) of the program.
*/


public class CallStackAndCodeReading {

    public static void main(String[] args) {
        String code = null; // <-- ROOT CAUSE: null started here
        stepOne(code);
    }

    static void stepOne(String c) {
        stepTwo(c); // passes null forward
    }

    static void stepTwo(String c) {
        // Put breakpoint on next line -> check Frames tab: stepTwo -> stepOne -> main
        System.out.println(c.length()); // <-- CRASH HERE (NullPointerException)
    }
}
