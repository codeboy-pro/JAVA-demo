public class LibraryManagementSystem_6 {

    public static void main(String[] args) {

        // Sample data
        int overdueDays = 5;
        int finePerDay = 0;  // This will cause ArithmeticException
        String[] books = {"Java", "C++", "Python"};
        String bookCode = "BK101";
        String borrower = null; // Missing borrower details -> NullPointerException

        try {
            // 1) ArithmeticException: Fine calculation
            int fine = overdueDays / finePerDay;
            System.out.println("Fine Amount: " + fine);

            // 2) ArrayIndexOutOfBoundsException: Invalid book index
            System.out.println("Accessing book: " + books[5]);

            // 3) StringIndexOutOfBoundsException: Invalid character index
            System.out.println("Character in Book Code: " + bookCode.charAt(10));

            // 4) NullPointerException: Access borrower name
            System.out.println("Borrower Name Length: " + borrower.length());

        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot calculate fine (division by zero).");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Book index is out of range.");
        } 
        catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid character position in book code.");
        } 
        catch (NullPointerException e) {
            System.out.println("Error: Borrower details are missing.");
        } 
        finally {
            System.out.println("Library System: Operation safely closed.");
        }
    }
}
