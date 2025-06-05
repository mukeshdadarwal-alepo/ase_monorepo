---
description: Comprehensive coding standards and best practices for Liferay Java development with OSGi patterns and portal-specific guidelines.
globs: **/src/main/java/com/alepo/**/*.java
alwaysApply: false
---


## 1. Design and Principles

### Single Responsibility Principle (SRS)
Do not place more than one responsibility into a single class or function, refactor into separate classes and functions.

### Open Closed Principle
While adding new functionality, existing code should not be modified. New functionality should be written in new classes and functions.

### Liskov Substitutability Principle
The child class should not change the behavior (meaning) of the parent class. The child class can be used as a substitute for a base class.

### Interface Segregation
Do not create lengthy interfaces, instead split them into smaller interfaces based on the functionality. The interface should not contain any dependencies (parameters), which are not required for the expected functionality.

### Dependency Injection
Do not hardcode the dependencies, instead inject them.

### OO Concepts
Abstraction, Polymorphism, Inheritance, and Encapsulation. These principles and concepts are all about accomplishing "Low coupling" and reusability.

---

## 2. Non Functional Requirements

### DRY (Do not Repeat Yourself) Principle
Same code should not be repeated. Reusability - if you need to write the same piece of code in many places, instead of copy-pasting it, make it as a separate method and call that method wherever it is required.

**Be Generic** - Consider reusable services, functions and components.

### No Hardcoding, Configurability
- Variable must not be assigned hard coded values.
- Keep the configurable values in place (XML file, Property file database table) so that no code changes are required if the data is changed frequently.

---

## 3. Naming Conventions and Coding Style

### Descriptive Naming
Choose descriptive, unambiguous and meaningful variable, method, and class names as opposed to relying too much on comments.

**Examples:**
- `getTax(Integer Amount);` → `calculateTax(BigDecimal amount)`
- `GetStatement.java` → `GetFinancialStatement.java`
- `List list;` → `List<String> usersList;`

### Class and Function Structure
- Class and functions should be small and focus on doing one thing.
- Class names should start with Capitals.
- Method or variable name must follow camelCase.

**Examples:**
- `CustomerDao.java` for data access logic only
- `Customer.java` for domain object
- `CustomerService.java` for business logic
- `CustomerValidator.java` for validating input fields

Similarly, separate functions like `processSalary(String customerCode)` will invoke other sub functions with meaningful names like `evaluateBonus(String customerCode)`, `evaluateLeaveLoading(String customerCode)`.

### Function Parameters
Functions should not take too many input parameters.

**Avoid:**
```java
processOrder(String customerCode, String customerName, String deliveryAddress, BigDecimal unitPrice, int quantity, BigDecimal discountPercentage);
```

**Prefer:**
```java
processOrder(CustomerDetail customer, OrderDetail order);
```
where CustomerDetail is a value object with attributes like customerID, customerName etc.

### Variable Scope
Declare the variables with the smallest possible scope. For example, if a variable "tmp" is used only inside a loop, then declare it inside the loop, and not outside.

### Unused Variables
Don't preserve or create variables that you don't use again.

**Avoid:**
```java
boolean removed = myItems.remove(item);
return removed;
```

**Prefer:**
```java
return myItems.remove(item);
```

### Code Cleanliness
- Omit needless and commented out code
- No System.out.println statements either
- We have source control for the history.

---

## 4. Coding Style

### Unused Elements
Unused import, code, or variables must not present in the code. If warnings present, static code analysis and review process will block the progress at respective step.

### Static Code Analysis
Code should compile with Static Code Analysis (PMD and FindBugs) with zero high level warnings.

---

## 5. Fundamental Principles

### Method Arguments
Methods should not have too many arguments.

### String Constants
Avoid using string literals; use string constants from StringPool or StringPoolExt. The use of string constants makes the code more readable and gives opportunity to use stringpool.

### String Operations
Refrain from using String concatenation. Use StringBuilder or StringBuffer instead if applicable.
Reference: https://www.digitalocean.com/community/tutorials/string-vs-stringbuffer-vs-stringbuilder

### Immutability
Make a class final and the object immutable where possible. Immutable classes are inherently thread-safe and more secured. For example, the Java String class is immutable and declared as final.

### Access Modifiers
Minimize the accessibility of the packages, classes, and its members like methods and variables. Proper use of private, protected, default, and public access modifiers.

### Interface vs Implementation
Code to interface as opposed to implementation.

**Avoid:**
```java
ArrayList<String> names = new ArrayList<String>();
```

**Prefer:**
```java
List<String> names = new ArrayList<String>();
```

### Data Types
Use right data types. For example, use BigDecimal instead of floating point variables like float or double for monetary values. Use enums instead of int constants.

### Control Structures
Avoid multiple if/else blocks. Use of switch statement.

### Framework Usage
Use framework features, wherever possible instead of writing custom code. Be generic.

---

## 6. Security Guidelines

### Sensitive Information
Don't let sensitive information like password, file paths, server names, host names to prevent attacks on server like XML-XSS attacks.

### SQL Security
Use prepared statements as opposed to ordinary statements to prevent SQL injection attack.

### Authentication and Authorization
Follow proper security like encrypting sensitive data, authentication/authorization to prevent unauthorized resource access.

### External Input Validation
Be paranoid about external input. Whether it comes from a user typing into a form, a datastore, or a remote API, never trust external input.

SQL injection and cross-site scripting (XSS) are just the most commonly known attacks that can result from mishandling external input. A less known example--one of many--is the "billion laughs attack," whereby XML entity expansion can cause a Denial of Service attack.

Anytime you receive input, it should be sanity checked and sanitized. This is especially true of anything that might be presented to another tool or system for processing. For example, if something could wind up as an argument for a OS command-line: beware!

### Logging Security Events
Log failed operation details:
1. Login failure attempts
2. Failed recharge attempts

### Database Security
Database credentials should be encrypted. Unencrypted credentials in a database is a gaping security hole, waiting for an attacker to discover. Likewise, never write raw credentials to a log, or otherwise transmit to file or network. Instead, create a salted hash for your passwords. Be sure to do your research and use a recommended hashing algorithm.

### API Security
Authentication and Password Management for API. API security - API should be accessed if the given credentials are valid.

---

## 7. Performance Guidelines

### Efficient Coding
Avoid inefficient Java coding and algorithms in frequently executed methods leading to death by thousand cuts.

### Object Management
Presence of long lived objects like ThreadLocal and static variables holding references to lots of short lived objects should be avoided.

### SQL and Regex Optimization
Badly constructed SQL, REGEX, must be avoided. Complex joins and extensive use of regular expressions.

### Synchronization
Avoid excessive synchronization, Keep Synchronized Sections Small.

### Object Creation
Avoid creating unnecessary objects.

### Caching and Async Processing
Use of caching and asynchronous processing wherever possible.

---

## 8. Architecture Guidelines

### Separation of Concerns
A class must be cohesive and should deal with only one aspect of the requirement. Wherever possible the aspect oriented programming should be used.

### Code Consistency
Code should be sync with existing code patterns and framework.

### Design Patterns
Use appropriate design pattern.

---

## 9. Complexity Reduction

### DelegateHandler
Avoid calling DelegateHandler process from the processor code.

### Cohesive Design
Implement cohesive methods and classes to reduce complexity. Avoid using the same method for multiple purposes e.g. the same method dealing with database connections and data conversions.

### Reflection Usage
Avoid use of reflection.

---

## 10. Code Comments

### Comment Clarity
Be clear and concise while writing the comment. Compose comments that are straightforward and clear, directly addressing the essence of the subject.

### Simple Language
Use simple and straightforward language in your comments. When annotating classes or methods, ensure that the comment describes their functionality in plain language.

### Method Documentation
The method comments should capture the description of the parameters, description of return type and the exception it throws.

### Self-Documenting Code
Define a method by using proper terminology, so that inline comments are not required. But there must be comment on the method definition.

**Example:**
```java
public class Calculator{
    /**
     * Calculates the sum of two integers.
     *
     * @param number1 The first integer to be added.
     * @param number2 The second integer to be added.
     * @return The sum of number1 and number2.
     */
    public int calculateSum(int number1, int number2) {
        return number1 + number2;
    }
}
```

When using the above method in another class:
```java
public class SumExample {
    public static void main(String[] args) {
       Calculator calculator = new Calculator();
       //Avoid: Calculates the sum of two integers.
       int sum = calculator.calculateSum(10, 20);
    }
}
```

### Class Level Comments
Comment on the class level must follow the given template. Class comment should include the purpose of the class, the initial author.

**Javadoc Class Comment Template:**
```java
/**
 * [Brief one-sentence description of the class]
 *
 * [More detailed description of the class. This may include the class's responsibility,
 * how it fits in with other parts of the system, any important relationships or interactions
 * with other classes, and any other relevant information.]
 *
 * [If applicable, mention any important usage notes or recommendations.]
 *
 * @author [Your Name]
 */
public class [ClassName] {
    // class body
}
```

**Example for SwitchProductProcessor Class:**
```java
/**
 * Handles the processing of product switching requests in an e-commerce system.
 *
 * This class is responsible for managing the lifecycle of a product switch request.
 * It interfaces with the inventory management to update product availability, adjusts
 * user's orders, and manages notifications related to the product switch. It is designed
 * to work closely with the OrderManagement and InventoryControl classes.
 *
 * @author [Your Name]
 */
public class SwitchProductProcessor {
    // class implementation
}
```

### Method Comments Template
**Javadoc Method Comment Template:**
```java
/**
 * [Brief description of the method]
 *
 * [Detailed description of the method's purpose and functionality. Mention anything that is not immediately obvious from the method signature]
 *
 * @param [param_name] [description of the parameter]
 * @return [description of the return value]
 * @throws [exception_name] [circumstances under which the exception is thrown]
 */
public [return_type] [method_name]([parameters]) [throws exceptions] {
    // method body
}
```

**Example for validateDependencies method:**
```java
/**
 * Validates the dependencies of database records based on a system configuration key. 
 * This method takes a systemConfigurationKey, identifies dependent records using the
 * dependentCheckQueryIds configuration, and validates these dependencies. It ensures
 * that the entity adheres to the constraints defined in the system's configuration.
 *
 * @param systemConfigurationKey the key used to retrieve configuration settings related to dependency checks.
 * @param entityIdentifier a unique identifier for the entity whose dependencies are being validated.
 * @param entity the object representing the entity whose dependencies are to be checked.
 * @throws AlepoRollBackException if the validation fails, indicating that a rollback of the transaction is required.
 */
public void validateDependencies(String systemConfigurationKey, String entityIdentifier, Object entity) throws AlepoRollBackException {
    // method implementation
}
```

### Comment Maintenance
- Always keep the comments updated. Regularly review and update your comments to ensure they match the current state of the code.
- Explain Complex Parts. For complex algorithms or logic, provide a high-level explanation to make the code easier to understand. As required add inline comments also for complex part of the code.
- Mark Areas Needing Work. Use 'TODO' and 'FIXME' tags to highlight areas that need further development or fixing.

---

## 11. Exception Handling

### Runtime Exception Handling
Catch all the possible runtime exception on method level and convert them to proper error code. Specially, In case of custom implementation, which does not fall under the scope of DelegateHandler or GenericAction runtime exceptions must be handled.

### Exception Delegation
Under certain conditions the method itself is not in a position to handle the exception in a meaningful way, or different callers might need to handle the exception in different ways. The method should delegates the responsibility of exception handling to its caller, which is better equipped to decide how to handle the error, whether retries, logging, or other error recovery mechanisms.

**Scenarios for exception delegation:**

1. **Interfaces or API code:**
```java
public int divide(int numerator, int denominator) throws ArithmeticException {
    if (denominator == 0) {
        throw new ArithmeticException("Cannot divide by zero");
    }
    return numerator / denominator;
}
```

2. **File operations:**
```java
public void readFile(String fileName) throws IOException {
    FileReader fileReader = new FileReader(fileName);
    //reading logic for file
}
```

3. **Database operations:**
```java
// Database operations can throw SQLException
public void connectToDatabase(String url, String user, String password) throws SQLException {
    Connection conn = DriverManager.getConnection(url, user, password);
    // Additional code for database operations
}
```

4. **Network operations:**
```java
// Establishing a network connection can throw various exceptions
public void connectToServer(String address) throws UnknownHostException, IOException {
    Socket socket = new Socket(address, 80);
    // Additional code to handle the connection
}
```

5. **Parsing data:**
```java
// Parsing date strings can throw ParseException
public Date parseDate(String dateString) throws ParseException {
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    return dateFormat.parse(dateString);
}
```

### Try-with-Resources
Use the try-with-resources block. With try-with-resources, sometimes two exceptions can pop up at once. Keep an eye out for any suppressed ones.

**Example:**
```java
// try-with-resources statement
try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
    writer.write(content);
} catch (IOException e) {
    //Handle the exception
}
```

### Exception Best Practices
- Don't ignore or suppress exceptions. Toss exceptions early on when you spot trouble, and catch them near the end of your methods and handle them.
- Avoid handling the generic Exception as it will be a warning in static code analysis. Also generic Exception must not be in the throws clause.

**Avoid following examples:**
```java
// Catch example - NEVER use:
try {
    // code block
} catch (Exception e) {
    // Handle exception
}

// Throws example - NEVER use:
public void process() throws Exception{
  // code block
}
```

### Multiple Exception Handling
Code for catching multiple exceptions in a single block:
```java
try{
    // code block
} catch (IOException | NullPointerException e) {  // Catching multiple exceptions
    // do some processing 
}
```

### Custom Exceptions
Use custom exceptions like AlepoCustomException consistently. Use specific error key for clarity and precision. For Error keys and respective language translations should be created as per the requirements, and should be added to Error_message.properties and Language.properties respectively.

**Example:**
```java
public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity) throws AlepoCustomException {
    DelegateResponse delegateResponse = new DelegateResponse();
    try {
        //Implementation
    }
    catch (SystemException | AlepoRollBackException e) {
        throw new AlepoCustomException(ctx.getOperationCode(), BillingErrorKeys.KEY_FAILED_TO_DELETE, e.getMessage());
    }
    return delegateResponse;
}
```

### Exception Handling Strategy
Decide wisely where to handle exceptions – locally or up the chain.

**Example:** Determine if the exception should be handled within the method or propagated up to be handled at a higher level.
```java
public void processData() throws DataProcessingException {
    // If the exception is specific to data processing, throw it to be handled where processData is called
}
```

### Return Values
Return an empty collection or throw an exception as opposed to returning a null.

---

## 12. Logging Guidelines

### Log Level Selection
Purposeful Level Selection: Choose the right logging level (ERROR, WARN, INFO, DEBUG, TRACE) based on the significance of the event. This helps in filtering logs based on the severity or importance.

**Examples:**
```java
logger.error("Severe error occurring here!");
logger.warn("Something to be cautious about.");
logger.info("General information.");
logger.debug("Debugging information.");
logger.trace("Detailed tracing information.");
```

### Contextual Logging
Enhance Clarity and Improve Traceability: It is good practice to log contextual information in logs, such as user IDs, transaction IDs, or relevant identifiers. It is already handled in the framework which significantly aids in troubleshooting. (No Action).

**Template:** `2023-11-02 02:22:02.649 INFO [http-nio-8090-exec-7 - <INSTANCE_ID> - <RequestId> - <subscriberId> - <subscriberIndex>][DelegateHandler:370] <message>`

**Explanation:**
- **INSTANCE_ID:** It is set as the environment variable on the application server node.
- **RequestId:** RequestId/transactionId is set when the request starts processing. If the transactionId is received in the request body, it is set as the RequestID and printed in the log.
- **subscriberId:** If the request body contains subscriberId/userId key then it is printed in the logs.
- **subscriberIndex:** If the request body contains subscriberIndex/userIndex key then it is printed in the logs
- **message:** The message given in the log

**Example:**
`2023-11-02 02:22:02.649 INFO [http-nio-8090-exec-7 - CRM1 - 31132b30-7d65-4079-b88d-16f5b463c49d`

### Data Security in Logging
Be mindful not to log sensitive information like passwords, personal identification numbers, or any confidential data. For the generic entities the sensitive information is masked in the toString method the entity. But in case of custom fields which are part of the sensitive information must be masked.

### Performance Considerations
Minimize logging in performance-critical sections of the code. Excessive logging can impact performance.

### Exception Logging
Don't use logging to print the exception details – they're invaluable for debugging.

**Avoid:**
```java
catch (AlepoCustomException e) {
    logger.error("Error occurred: " + e);
}
```

**Instead Use:**
```java
catch (AlepoCustomException e) {
    logger.error("Error occurred: " + e.getMessage());
}
```