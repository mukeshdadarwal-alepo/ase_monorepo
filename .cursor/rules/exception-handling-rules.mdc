---
description: Alepo Error Handling Rules
globs: "**/src/main/java/com/alepo/**/*.java"
alwaysApply: false
---

When writing or refactoring Java code within the Alepo ASE Administrator module, strictly adhere to the following error handling guidelines:

## 1. Use Alepo Custom Exceptions

### Checked Exception: AlepoCustomException
- Use `AlepoCustomException` for recoverable errors that need to be handled by the caller
- Always provide operation code and specific error key from error constants interfaces (e.g., `AdminErrorCodes`, `BasicErrorCodes`)
- Include meaningful context parameters when throwing the exception

Example:
```java
throw new AlepoCustomException(
    ctx.getOperationCode(),
    AdminErrorCodes.KEY_ALREADY_EXISTS,
    columnNameDisplay,
    String.valueOf(columnValue)
);
```

### Runtime Exception: AlepoRollBackException
- Use `AlepoRollBackException` for non-recoverable errors that require transaction rollback
- This extends `RuntimeException` to ensure automatic transaction rollback
- Primarily used within pipeline operations and transaction handlers

Example:
```java
throw new AlepoRollBackException(AdminErrorCodes.KEY_FAILED_TO_DELETE, "User", userId);
```

## 2. Standard Exception Handling Pattern

Follow this consistent pattern in processors and service implementations:

```java
public DelegateResponse processRequest(DelegateContext ctx) {
    DelegateResponse delegateResponse = getNewResponseObject();
    try {
        // Business logic implementation

        // Set success status on completion
        delegateResponse.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
    }
    catch (AlepoCustomException ae) {
        // Log the localized error message
        logger_.error(ae.getErrorMessage());
        // Set exception status in response
        delegateResponse.setStatus(ae);
    }
    catch (Exception e) {
        // Log unexpected exceptions
        logger_.error(e);
        // Set generic error status
        delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_UNKNOWN_ERROR);
    }
    return delegateResponse;
}
```

## 3. Error Keys and Localization

- Always use predefined error keys from interfaces like `AdminErrorCodes` or `BasicErrorCodes`
- Never use hardcoded error messages
- Error messages are localized using `StatusCodeUtil` internally
- Common error keys:
  - `KEY_SUCCESS` - Operation completed successfully
  - `KEY_UNKNOWN_ERROR` - Unexpected error occurred
  - `KEY_ALREADY_EXISTS` - Entity already exists
  - `KEY_ENTITY_NOT_FOUND` - Entity not found
  - `KEY_FAILED_TO_DELETE` - Delete operation failed
  - `KEY_COUNT_VIOLATED_ERROR` - Constraint violation

## 4. Resource Management

Always use try-with-resources for AutoCloseable resources:

```java
try (Connection conn = getConnection();
     PreparedStatement stmt = conn.prepareStatement(sql)) {
    // Use resources
} catch (SQLException e) {
    throw new AlepoCustomException(operation, AdminErrorCodes.KEY_DATABASE_ERROR, e.getMessage());
}
```

## 5. Exception Logging

- Use appropriate logger instances (`logger_` or `_logger`)
- Log error messages from `AlepoCustomException` using `ae.getErrorMessage()`
- Log full stack traces for unexpected exceptions
- Never log and rethrow the same exception (choose one)

Example:
```java
catch (AlepoCustomException ae) {
    logger_.error(ae.getErrorMessage());
    // Don't rethrow if already logged
    delegateResponse.setStatus(ae);
}
```

## 6. Transaction Management

- Use `TransactionHandlerLocalServiceUtil.process()` for transaction management
- `AlepoRollBackException` triggers automatic rollback
- For controlled error flow, use `ErrorCodeProcessorException`
- Pipeline operations are processed sequentially with proper rollback support

## 7. Exception Order in Catch Blocks

Always catch exceptions from most specific to most generic:

```java
try {
    // Business logic
}
catch (LicenseValidationException lve) {
    // Handle license issues
}
catch (ErrorCodeProcessorException ecpe) {
    // Handle controlled error flow
}
catch (AlepoRollBackException are) {
    // Handle rollback scenarios
}
catch (ConstraintViolationException cve) {
    // Handle database constraints
}
catch (AlepoCustomException ace) {
    // Handle other custom exceptions
}
catch (Exception e) {
    // Handle unexpected exceptions
}
```

## 8. Avoid These Anti-Patterns

- **Never** throw or declare generic `Exception` in method signatures
- **Never** catch generic `Exception` where specific exceptions can be caught
- **Never** suppress or ignore exceptions without logging
- **Never** return null instead of throwing an exception or returning an empty collection
- **Never** log sensitive information in error messages
- **Never** use empty catch blocks

## 9. Method Documentation

Document all thrown exceptions in Javadoc:

```java
/**
 * Processes the delete operation for the given entity.
 *
 * @param ctx the delegate context
 * @param entity the entity class to delete
 * @return delegate response with operation status
 * @throws AlepoCustomException if deletion fails due to constraints or data issues
 */
public DelegateResponse processDelete(DelegateContext ctx, Class<?> entity)
    throws AlepoCustomException {
    // Implementation
}
```

## 10. Custom Exception Creation

When creating new custom exceptions:
- Extend `AlepoCustomException` for checked exceptions
- Extend `AlepoRollBackException` for runtime exceptions
- Add new error keys to appropriate error codes interface
- Ensure error messages are added to resource bundles for localization