public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. Testing Default Constructor ---");
        Book unknownBook = new Book();
        System.out.println(unknownBook.getDetails());

        System.out.println("\n--- 2. Testing Parameterized Constructor ---");
        Book hp1Book = new Book("978-0-7475-3269-9",
                "Harry Potter (1st Edition)",
                "J.K. Rowling", 350.00, 1997);
        // Duplicate book with the same ISBN, but different price and title
        // (e.g., a special edition)
        Book hp1Duplicate = new Book("978-0-7475-3269-9",
                "Harry Potter (Special)",
                "J.K. Rowling", 500.00, 1998);
        System.out.println(hp1Book.getDetails());
        System.out.println(hp1Duplicate.getDetails());

        System.out.println("\n--- 3. Testing Comparison (isSameBook) ---");
        System.out.println(hp1Book.isSameBook(hp1Duplicate));
        System.out.println(hp1Book.isSameBook(unknownBook));

        System.out.println("\n--- 4. Testing Valid Price Update ---");
        hp1Book.updatePrice(3000.00);
        System.out.println(hp1Book.getDetails());

        System.out.println("\n--- 5. Testing Invalid Price applyDiscount ---");
        Book javaBook = new Book("978-1-1111-1111-1", "Java Programming", "John Doe", 1000.00, 2024);
        System.out.println(javaBook.applyDiscount(-20.0));  // Invalid Discount (-20%)
        System.out.println(javaBook.applyDiscount(0.0));    // Invalid Discount (0%)
        System.out.println(javaBook.applyDiscount(100.0));  // Invalid Discount (100%)
        System.out.println(javaBook.applyDiscount(430.0));  // Invalid Discount (430%)

        System.out.println("\n--- 6. Testing Valid Price applyDiscount ---");
        System.out.println(javaBook.applyDiscount(25.0));   // Valid Discount (25%)
        System.out.println(javaBook.getDetails()); // Verify final price is exactly 750.00

        System.out.println("\n--- 7. Testing Invalid Price Update (Should Not Change) ---");
        hp1Book.updatePrice(-2000.00);
        System.out.println(hp1Book.getDetails());
    }

}