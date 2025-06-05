---
description: Java Commenting Guidelines
globs: **/src/main/java/com/alepo/**/*.java
alwaysApply: false
---

# Ensure methods have Javadoc comments with business logic explanation
pattern: '^[ \t]*(public|protected|private|static|final|synchronized|abstract|native|strictfp)?[ \t]*(<[^>]+>[ \t]*)?(void|[A-Za-z0-9_\[\]]+)[ \t]+[A-Za-z0-9_]+\([^)]*\)[ \t]*(throws [A-Za-z0-9_, \t]*)?\s*\{'
message: "Add a Javadoc comment above each method, explaining the business logic, parameters, return type, and exceptions, following the provided template."
level: warning

# Ensure classes have Javadoc comments with purpose and author
pattern: '^[ \t]*(public|protected|private)?[ \t]*(abstract|final)?[ \t]*(class|interface|enum)[ \t]+[A-Za-z0-9_]+'
message: "Add a Javadoc comment above each class, interface, or enum, describing its purpose and including the @author tag."
level: warning

# Javadoc comments must use /** ... */ syntax
pattern: '^[ \t]*//'
message: "Use Javadoc comments (/** ... */) instead of single-line comments for classes and methods."
level: info

# Method Javadoc must include @param for each parameter
pattern: '@param'
message: "Ensure each method Javadoc includes @param tags for all parameters."
level: info

# Method Javadoc must include @return for non-void methods
pattern: '@return'
message: "Ensure each non-void method Javadoc includes an @return tag describing the return value."
level: info

# Method Javadoc must include @throws for thrown exceptions
pattern: '@throws'
message: "Ensure each method Javadoc includes @throws tags for all declared exceptions."
level: info

# Method Javadoc must mention the method name in the description
pattern: '[A-Za-z0-9_]+\([^)]*\)'
message: "Include the method name in the Javadoc comment description."
level: info

# Class/interface Javadoc must include @author
pattern: '@author'
message: "Ensure all class and interface Javadoc comments include an @author tag."
level: info



