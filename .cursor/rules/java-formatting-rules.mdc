---
description: Alepo Java Code Formatting Rules
globs: "**/src/main/java/com/alepo/**/*.java"
alwaysApply: false
---

# Indentation size should be 4 spaces
pattern: '^(    )+[^ ]'
message: "Indentation should be 4 spaces per level."
level: info

# No tabs for indentation
pattern: '^\t+'
message: "Use spaces, not tabs, for indentation."
level: warning

# Two blank lines between type declarations
pattern: '\\n{3,}[ \\t]*((public|protected|private)?[ \\t]*(abstract|final)?[ \\t]*(class|interface|enum)[ \\t]+)'
message: "There should be exactly two blank lines between type declarations."
level: info

# One blank line after package declaration
pattern: 'package [^;]+;\\n(?!\\n)'
message: "There should be one blank line after the package declaration."
level: info

# Two blank lines after import statements
pattern: 'import [^;]+;\\n(?!\\n\\n)'
message: "There should be two blank lines after the import statements."
level: info

# No space before comma in method parameters, arguments, etc.
pattern: ' ,'
message: "Do not insert a space before a comma."
level: info

# Insert space after comma in parameters, arguments, etc.
pattern: ',[^ \n]'
message: "Insert a space after each comma."
level: info

# No space before closing parenthesis in method calls and declarations
pattern: ' \\)'
message: "Do not insert a space before a closing parenthesis."
level: info

# No space before opening parenthesis in method calls and declarations
pattern: '[a-zA-Z0-9_] \\('
message: "Do not insert a space before an opening parenthesis in method calls or declarations."
level: info

# Opening brace on next line for class, method, constructor, block, switch
pattern: '[^\\n{]*\\) ?\\{'
message: "Opening brace should be on the next line for classes, methods, constructors, blocks, and switch statements."
level: info

# Line length should not exceed 150 characters
pattern: '^.{151,}$'
message: "Line length should not exceed 150 characters."
level: info

# No space before semicolon
pattern: ' ;'
message: "Do not insert a space before a semicolon."
level: info

# Insert space after keywords (if, for, while, switch, catch, try, do, else, finally)
pattern: '\\b(if|for|while|switch|catch|try|do|else|finally)\\('
message: "Insert a space between the keyword and the opening parenthesis."
level: info

# No space between empty parentheses in method declarations and calls
pattern: '\\(\\s*\\)'
message: "Do not insert spaces between empty parentheses in method declarations and calls."
level: info