import java.util.*;
public class Exps {
    public static void main(String[] args) {
        try{
            Scanner s = new Scanner(System.in);
            System.out.println("Enter the value of a");
            int a = s.nextInt();

            System.out.println("Enter the value of b");
            int b = s.nextInt();

            double div = a / b;
            System.out.println("The value of div is: " + div);

        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } 
        catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid integers.");
        } 
        catch(Exception e){
            System.out.println("Some other exception occurred.");
        } 
        finally {
            System.out.println("Execution completed.");
        }
    } 
}

/* 
---------------------------------------------------------------
Java Exception Handling – Quick Notes

Keywords:
- try, catch, finally → blocks (to handle exceptions)
- throw → used to explicitly throw an exception object
- throws → used in method signature to declare exceptions

Types:
- Checked exceptions → checked at compile time (compiler aware)
- Unchecked exceptions → subclasses of RuntimeException (occur at runtime)

Syntax:
try {
    // code that may throw an exception
} catch (ExceptionType e) {
    // code to handle the exception
} finally {
    // code that will always execute (optional)
}

Rules:
- A single try block can have multiple catch blocks.
- If multiple catch blocks are used, subclasses must come before superclass 
  (e.g., catch IOException before catch Exception).
- The superclass Exception should be caught at the end only.
- finally is **optional** but if present, it must be with try. 
  (✔️ You can use try-finally without catch.)

Examples:
throw new Exception("Custom Exception");  // throwing an exception

void myMethod() throws IOException {
    // code that may throw IOException
}

---------------------------------------------------------------
Important Points:
1. `finally` always executes (except when System.exit() is called or JVM crashes).
2. Only one `finally` per try, but multiple catches are allowed.
3. `throw` is used to throw a single exception object at a time.
4. A method can declare multiple exceptions using `throws`, e.g.:
   void readFile() throws IOException, SQLException { ... }
5. try-with-resources (Java 7+) → automatically closes resources:
   try (BufferedReader br = new BufferedReader(new FileReader("file.txt"))) {
       // use br
   } catch (IOException e) {
       e.printStackTrace();
   }
   // no need for finally to close the resource
---------------------------------------------------------------
*/
