---
description: Repository Management Rules - When there is a change in code in root module or sub modules this rule should be executed
globs: 
alwaysApply: true
---


## 1. Branch Naming Conventions

### 1.1 Branch Type Patterns

#### **Feature Branches**
- **Pattern**: `feature/[JIRA-NUMBER]`
- **Purpose**: New functionality development
- **Base Branch**: `develop`
- **Example**: `feature/SBN-100`

#### **Bug Fix Branches**
- **Pattern**: `bugfix/[JIRA-NUMBER]`
- **Purpose**: Bug fixes and defect resolution
- **Base Branch**: `develop`
- **Example**: `bugfix/SBN-101`

#### **Hotfix Branches**
- **Pattern**: `hotfix/[JIRA-NUMBER]`
- **Purpose**: Critical production fixes
- **Base Branch**: `main` or `master`
- **Example**: `hotfix/SBN-102`

#### **Release Branches**
- **Pattern**: `release/[VERSION]`
- **Purpose**: Release preparation and stabilization
- **Base Branch**: `develop`
- **Example**: `release/12.3.4`

---

## 2. Feature Development Workflow

### 2.1 Feature Type Jira (Example: SBN-100)

#### **Step 1: Create Feature Branch**
Always create a new branch according to branch naming convention before starting any work
```bash
# Navigate to specific module repository
cd modules/subscriber-management

# Ensure you're on develop branch
git checkout develop

# Pull latest changes
git pull origin develop

# Create and switch to feature branch
git checkout -b feature/SBN-100
```

#### **Step 2: Development Work**
```bash
# create a new branch before start the work else ask if you want to create a new branch.
# Make required changes to code
# Run test cases or other instructions as per requirements 
# After testing , ask whether to push the changes to the new branch
# Example: Add new field in subscriber entity
# - Modify service.xml
# - Run buildService from specefic module **Pattern**: `./gradlew :modules:[module-name]:[module-name]-service:buildService`
# - Update implementation files

```

#### **Step 3: Commit and Push Changes**
```bash
# Stage all changes
git add .

# Commit with descriptive message
git commit -m "SBN-100: Added new field in the subscriber entity"

# Push feature branch to remote
git push origin feature/SBN-100
```

#### **Step 4: Create Pull Request**
```bash
# Create PR from feature/SBN-100 to develop
# Include JIRA number in PR title: "SBN-100: Add new field in subscriber entity"
# Add detailed description of changes
# Assign reviewers
# Link to JIRA ticket
```

---

## 3. Bug Fix Workflow

### 3.1 Bug Type Jira (Example: SBN-101)

#### **Step 1: Create Bug Fix Branch**
```bash
# Navigate to specific module repository
cd modules/subscriber-management

# Ensure you're on develop branch
git checkout develop

# Pull latest changes
git pull origin develop

# Create and switch to bugfix branch
git checkout -b bugfix/SBN-101
```

#### **Step 2: Bug Fix Development**
```bash
# Identify and fix the bug
# Example: Fix mandatory validation on field
# - Update validation logic
# - Modify error handling
# - Add/update tests
# - Verify fix works
```

#### **Step 3: Commit and Push Changes**
```bash
# Stage all changes
git add .

# Commit with descriptive message
git commit -m "SBN-101: Fixed the mandatory validation on the field"

# Push bugfix branch to remote
git push origin bugfix/SBN-101
```

#### **Step 4: Create Pull Request**
```bash
# Create PR from bugfix/SBN-101 to develop
# Include JIRA number in PR title: "SBN-101: Fix mandatory validation on field"
# Add detailed description of bug and fix
# Include test results
# Assign reviewers
```

---

## 4. Hotfix Workflow

### 4.1 Critical Production Fix (Example: SBN-102)

#### **Step 1: Create Hotfix Branch from Main**
```bash
# Navigate to specific module repository
cd modules/subscriber-management

# Ensure you're on main branch
git checkout main

# Pull latest changes
git pull origin main

# Create and switch to hotfix branch
git checkout -b hotfix/SBN-102
```

#### **Step 2: Critical Fix Development**
```bash
# Implement critical fix
# Keep changes minimal and focused
# Test thoroughly
```

#### **Step 3: Commit and Push**
```bash
# Stage changes
git add .

# Commit with critical fix message
git commit -m "SBN-102: HOTFIX - Fixed critical payment processing issue"

# Push hotfix branch
git push origin hotfix/SBN-102
```

#### **Step 4: Create Multiple Pull Requests**
```bash
# Create PR to main branch for immediate deployment
# Create PR to develop branch to sync changes
```

---

## 5. Commit Message Standards

### 5.1 Commit Message Format

#### **Standard Format**
```
[JIRA-NUMBER]: [Action] [Brief description]

[Optional detailed description]
[Optional additional context]
```

#### **Action Keywords**
- **Added**: New functionality or features
- **Fixed**: Bug fixes and corrections
- **Updated**: Modifications to existing features
- **Removed**: Deleted functionality or code
- **Refactored**: Code restructuring without functional changes
- **Improved**: Performance or quality enhancements

### 5.2 Commit Message Examples

#### **Feature Commits**
```bash
git commit -m "SBN-100: Added new subscriber status field with validation"
git commit -m "SBN-103: Added REST API endpoint for subscriber search"
git commit -m "SBN-105: Added email notification for service activation"
```

#### **Bug Fix Commits**
```bash
git commit -m "SBN-101: Fixed mandatory validation on subscriber email field"
git commit -m "SBN-104: Fixed NPE in service transaction processing"
git commit -m "SBN-106: Fixed incorrect balance calculation in wallet operations"
```

#### **Refactoring Commits**
```bash
git commit -m "SBN-107: Refactored subscriber service layer for better performance"
git commit -m "SBN-108: Updated error handling to use custom exceptions"
git commit -m "SBN-109: Improved code formatting and removed unused imports"
```

---

## 6. Multi-Module Development

### 6.1 Cross-Module Changes

#### **When Changes Affect Multiple Modules**
```bash
# For changes affecting multiple modules, create branches in each affected module

# Example: Feature affects subscriber-management and billing modules
cd modules/subscriber-management
git checkout develop
git checkout -b feature/SBN-110

cd ../billing
git checkout develop
git checkout -b feature/SBN-110

# Make changes in both modules
# Commit changes in each module separately
# Create PRs for each module
# Coordinate merging to ensure compatibility
```

### 6.2 Module Dependency Updates

#### **When Updating Dependencies Between Modules**
```bash
# Update API module first
cd modules/subscriber-management/subscriber-management-api
git checkout -b feature/SBN-111

# Make API changes
git commit -m "SBN-111: Added new method in subscriber service interface"
git push origin feature/SBN-111

# Update dependent modules
cd ../../billing
git checkout -b feature/SBN-111

# Update to use new API
git commit -m "SBN-111: Updated billing to use new subscriber service method"
git push origin feature/SBN-111
```

---

## 7. Repository Management Best Practices

### 7.1 Before Starting Work

#### **Pre-Development Checklist**
```bash
# 1. Ensure you're on the correct base branch
git branch --show-current

# 2. Pull latest changes
git pull origin develop

# 3. Check for conflicts or pending changes
git status

# 4. Verify JIRA ticket details
# - Read requirements thoroughly
# - Understand acceptance criteria
# - Check for dependencies
```

### 7.2 During Development

#### **Development Best Practices**
```bash
# 1. Commit frequently with meaningful messages
git add [specific-files]
git commit -m "SBN-100: Added validation logic for new field"

# 2. Push regularly to backup work
git push origin feature/SBN-100

# 3. Keep branch updated with develop
git fetch origin
git rebase origin/develop

# 4. Run tests before committing
./gradlew test
./gradlew check
```

### 7.3 Code Review Preparation

#### **Before Creating Pull Request**
```bash
# 1. Run full build and tests
./gradlew clean build

# 2. Run code quality checks
./gradlew check

# 3. Verify buildService from specific module if service.xml changed
cd ase/
./gradlew :modules:[module-name]:[module-name]-service:buildService
```

# 4. Check for code formatting
# - Use IDE formatter
# - Remove unused imports
# - Check for PMD/Checkstyle violations

# 5. Update documentation if needed
# - Update README files
# - Add JavaDoc comments
# - Update API documentation
```

---

## 8. Branch Management Rules

### 8.1 Branch Lifecycle

#### **Branch Creation Rules**
- Always create branches from the latest `develop` branch
- Use descriptive branch names with JIRA numbers
- Never work directly on `develop` or `main` branches
- Keep branches focused on single JIRA tickets

#### **Branch Maintenance**
```bash
# Keep feature branch updated with develop
git checkout feature/SBN-100
git fetch origin
git rebase origin/develop

# Resolve conflicts if any
git add [resolved-files]
git rebase --continue

# Push updated branch
git push origin feature/SBN-100 --force-with-lease
```

### 8.2 Branch Cleanup

#### **After Merge Completion**
```bash
# Delete local feature branch
git checkout develop
git branch -d feature/SBN-100

# Delete remote feature branch
git push origin --delete feature/SBN-100

# Clean up local references
git remote prune origin
```





---