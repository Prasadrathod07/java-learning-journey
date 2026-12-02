package CodeReadingAndDubugging;

/*
Refactoring for Clarity (Cleaning messy code without changing its output)
  - What is Refactoring?
    Improving the internal structure of existing code to make it clean and easy to read,
    while keeping its final output 100% the same.

  4 Simple Rules of Clean Code:
    1. Clear Names       --> Never use vague names like a, b, x, temp. Use real names like price, totalBill.
    2. Small Methods     --> If one big method does too many things, break it into small helper methods.
    3. No Magic Numbers  --> Do not write random numbers like 0.10 directly in logic; give them a constant name.
    4. Early Return      --> Avoid deep nested if-else blocks; return early if a condition is met.

  IntelliJ Refactoring Shortcuts:
    - Shift + F6       --> Safely rename a variable or method everywhere in the project (Rename)
    - Ctrl + Alt + M   --> Turn selected lines of code into a new small method (Extract Method)
    - Ctrl + Alt + C   --> Turn a hardcoded number into a named constant (Extract Constant)
    - Ctrl + Alt + L   --> Fix spacing, indentation, and layout of the whole file (Reformat Code)

  why:
    We write code once, but we read it 10 times later. Clean code makes finding bugs
    and adding new features much faster and safer.
*/


//Clear Naming rules
/*
   Class Name --> PascalCase (First letter Capital, always a Noun / Thing)
       eg : class BillCalculator, class StudentAccount

    Method Name --> camelcase (Starts with small letter, clear meaningful word)
       eg: sendEmail() , saveUser()

    Variable Name ---> camelCase (Starts with small letter, clear meaningful word) -- eg. createAccount

    Boolean Variable --> camelCase(Ask a Yes/No question using is , has , can)
      eg : isActive , hasDiscount , canVote

    Constant (Fixed Value) ---> Upper_SNAKE_CASE (All Capital letters with underscore)
     eg : DISCOUNT_RATE , MAX_LOGIN_ATTEMPTS


*/

public class CleanCodeRefactoring {

    public static void main(String[] args) {
        // This code works fine (Output: 900.0), but it is ugly and hard to read
        double ans = calculate(500, 2);
        System.out.println("Final Bill: " + ans);
    }

    // BAD CODE: Let's clean this using IntelliJ shortcuts
    static double calculate(double p, int q) {
        double t = p * q;
        if (t >= 1000) {
            double d = t * 0.10;
            return t - d;
        } else {
            return t;
        }
    }
}
