public class Identifiers {

    public static void main(String[] args) {
        
        System.out.println("=== JAVA IDENTIFIERS TUTORIAL ===\n");
        
        // ============================================
        // VALID IDENTIFIERS - These all work!
        // ============================================
        
        System.out.println("--- VALID IDENTIFIERS ---");
        
        // 1. Starting with lowercase letter
        int age = 25;
        System.out.println("age = " + age);
        
        // 2. Starting with uppercase letter
        String Name = "John";
        System.out.println("Name = " + Name);
        
        // 3. Starting with underscore
        double _salary = 50000.50;
        System.out.println("_salary = " + _salary);
        
        // 4. Starting with dollar sign
        int $price = 100;
        System.out.println("$price = " + $price);
        
        // 5. Using camelCase (common convention)
        String firstName = "Alice";
        System.out.println("firstName = " + firstName);
        
        // 6. Using numbers (but not at the start)
        int student1 = 101;
        int mark2023 = 95;
        System.out.println("student1 = " + student1);
        System.out.println("mark2023 = " + mark2023);
        
        // 7. Mixing letters, numbers, underscore, and dollar
        String user_name_123 = "Bob";
        int $account_2024 = 5000;
        System.out.println("user_name_123 = " + user_name_123);
        System.out.println("$account_2024 = " + $account_2024);
        
        // 8. Using Unicode characters (valid but not common)
        int αβγ = 50;  // Greek letters
        System.out.println("αβγ = " + αβγ);
        
        
        // ============================================
        // INVALID IDENTIFIERS - These won't compile!
        // ============================================
        
        System.out.println("\n--- INVALID IDENTIFIERS (Commented to avoid errors) ---");
        
        // 1. Starting with a digit
        // int 1student = 10;  // ERROR: identifier expected
        System.out.println("❌ 1student - Cannot start with a digit");
        
        // 2. Using Java keywords
        // int class = 5;      // ERROR: class is a keyword
        // int public = 10;    // ERROR: public is a keyword
        // int int = 20;       // ERROR: int is a keyword
        System.out.println("❌ class, public, int - Cannot use Java keywords");
        
        // 3. Using special characters (except _ and $)
        // int my-name = 10;   // ERROR: hyphen not allowed
        // int my@name = 20;   // ERROR: @ not allowed
        // int my#name = 30;   // ERROR: # not allowed
        System.out.println("❌ my-name, my@name, my#name - Special chars not allowed");
        
        // 4. Using spaces
        // int my name = 40;   // ERROR: spaces not allowed
        System.out.println("❌ my name - Spaces not allowed");
        
        // 5. Using dots
        // int my.name = 50;   // ERROR: dots not allowed
        System.out.println("❌ my.name - Dots not allowed");
        
        
        // ============================================
        // NAMING CONVENTIONS (Best Practices)
        // ============================================
        
        System.out.println("\n--- NAMING CONVENTIONS ---");
        
        // Variables and methods: camelCase
        int studentAge = 20;
        String employeeName = "Sarah";
        
        // Constants: UPPER_CASE with underscores
        final double PI = 3.14159;
        final int MAX_STUDENTS = 100;
        
        // Classes: PascalCase (first letter uppercase)
        // Example: Identifiers, StudentRecord, BankAccount
        
        System.out.println("✓ Variables: camelCase (studentAge)");
        System.out.println("✓ Constants: UPPER_CASE (MAX_STUDENTS)");
        System.out.println("✓ Classes: PascalCase (Identifiers)");
        
        
        // ============================================
        // SUMMARY OF RULES
        // ============================================
        
        System.out.println("\n--- SUMMARY OF IDENTIFIER RULES ---");
        System.out.println("✓ Can start with: letter (a-z, A-Z), underscore (_), or dollar ($)");
        System.out.println("✓ Can contain: letters, digits (0-9), underscore (_), dollar ($)");
        System.out.println("✓ Case sensitive: 'name' and 'Name' are different");
        System.out.println("✓ No length limit (but keep it reasonable)");
        System.out.println("\n❌ Cannot start with: digit (0-9)");
        System.out.println("❌ Cannot use: Java keywords (class, int, public, etc.)");
        System.out.println("❌ Cannot contain: spaces or special chars (-, @, #, %, etc.)");
        
    }

}