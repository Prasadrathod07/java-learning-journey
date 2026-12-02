package CodeReadingAndDubugging;

public class BasicDebugger {
    static void main(String[] args) {


// Right click and debug and also there is debug icon on the top

/*
Breakpoint
  - in the intellij at left side there is line number, when we click on gutter then a red dot shows
  - while running the code if we want to pause the code at any line then we use breakpoint
  - if in a code there is any bug then we use breakpoint to find it
  - when program stops on the red breakpoint line then we can see what value each variable is saving

  - F8 (Step Over)      --> current line runs and goes to next line
  - F7 (Step Into)      --> if at that line there is any method called then enter in that method and see the code
  - F9 (Resume Program) --> resume the paused program and run until next breakpoint or end

  why:
    previously we used System.out.println(x); at every place for finding bugs in code
    but using Breakpoints we don't need to write println anymore
*/




        int i = 5;
        while(i<10){
            System.out.println(i);
            i++;
        }




    }
}
