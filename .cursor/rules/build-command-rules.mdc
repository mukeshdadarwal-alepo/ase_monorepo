---
description: Alepo Service Enabler (ASE) Build Commands Rules
globs:
alwaysApply: false
---

## 1. Initial Setup Commands

### 1.1 Bundle Initialization

**Initialize Liferay Bundle:**
```bash
./gradlew initBundle
```
**Purpose**: Downloads and sets up the Liferay portal bundle with Tomcat server
**When to use**: First time setup or when resetting the development environment

---

## 2. Core Build Commands

### 2.1 Full Project Build

**Build All Modules:**
```bash
./gradlew build
```
**Purpose**: Compiles all modules, runs tests, and creates JAR files
**Output**: JAR files in each module's `build/libs/` directory
**Time**: Complete build of all modules

**Build with Dependency Check:**
```bash
./gradlew check
```
**Purpose**: Builds project and runs code quality checks (PMD, Checkstyle, tests)
**When to use**: Before committing code or creating production builds

### 2.2 Module-Specific Build Commands

**Build Specific Module:**
```bash
./gradlew :modules:subscriber-management:build
```
**Purpose**: Builds only the specified module and its dependencies
**Pattern**: `./gradlew :modules:[module-name]:build`

**Build API Module:**
```bash
./gradlew :modules:subscriber-management:subscriber-management-api:build
```
**Purpose**: Builds only the API component of a module
**Pattern**: `./gradlew :modules:[module-name]:[module-name]-api:build`

**Build Service Module:**
```bash
./gradlew :modules:subscriber-management:subscriber-management-service:build
```
**Purpose**: Builds only the service implementation component
**Pattern**: `./gradlew :modules:[module-name]:[module-name]-service:build`

**Build Web Module:**
```bash
./gradlew :modules:subscriber-management-web:build
```
**Purpose**: Builds only the web/portlet component
**Pattern**: `./gradlew :modules:[module-name]-web:build`

---

## 3. Deployment Commands

### 3.1 Full Deployment

**Deploy All Modules:**
```bash
./gradlew deploy
```
**Purpose**: Deploys all built modules to the configured Liferay environment
**Requirement**: `LIFERAY_HOME` environment variable must be set
**Output**: JAR files copied to `$LIFERAY_HOME/osgi/modules/`

### 3.2 Module-Specific Deployment

**Deploy Specific Module:**
```bash
./gradlew :modules:subscriber-management:deploy
```
**Purpose**: Deploys only the specified module
**Pattern**: `./gradlew :modules:[module-name]:deploy`
**Use case**: Hot deployment during development

**Deploy Single Component:**
```bash
./gradlew :modules:subscriber-management:subscriber-management-api:deploy
./gradlew :modules:subscriber-management:subscriber-management-service:deploy
./gradlew :modules:subscriber-management-web:deploy
```
**Purpose**: Deploys individual module components
**Use case**: Incremental deployment of specific changes

---

## 4. Distribution Bundle Creation

### 4.1 Basic Distribution Commands

**Create ZIP Distribution:**
```bash
./gradlew distBundleZip
```
**Purpose**: Creates complete deployment package as ZIP file
**Output**: ZIP file in `build/distributions/`
**Contains**: Liferay bundle + all modules + configurations

**Create TAR Distribution:**
```bash
./gradlew distBundleTar
```
**Purpose**: Creates complete deployment package as TAR file
**Output**: TAR file in `build/distributions/`
**Preferred**: For Unix/Linux deployments

### 4.2 Environment-Specific Distributions

**Production Distribution:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=prod
```
**Purpose**: Creates production-ready distribution with prod configurations
**Configurations**: Uses settings from `configs/prod/`

**UAT Distribution:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=uat
```
**Purpose**: Creates UAT environment distribution
**Configurations**: Uses settings from `configs/uat/`

**Development Distribution:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=dev
```
**Purpose**: Creates development environment distribution
**Configurations**: Uses settings from `configs/dev/`

**Local Distribution:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=local
```
**Purpose**: Creates local development distribution
**Configurations**: Uses settings from `configs/local/`

### 4.3 Database-Specific Distributions

**MySQL/MariaDB Distribution:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=MySQL
```
**Purpose**: Creates distribution with MySQL/MariaDB configurations
**Includes**: MySQL JDBC drivers and database-specific settings

**Oracle Distribution:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=Oracle
```
**Purpose**: Creates distribution with Oracle database configurations
**Includes**: Oracle JDBC drivers and database-specific settings

### 4.4 Fast Build Options

**Skip Quality Checks:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=prod -PskipCheck=true
```
**Purpose**: Creates distribution bundle without running quality checks
**Use case**: Faster builds when quality checks have already passed
**Warning**: Should not be used for production releases

**Combined Fast Production Build:**
```bash
./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=MySQL -PskipCheck=true
```
**Purpose**: Fast production build for MySQL with quality checks skipped

---

## 5. Development Support Commands

### 5.1 IDE Integration

**Generate Eclipse Project Files:**
```bash
./gradlew eclipse
```
**Purpose**: Creates Eclipse IDE project configuration files
**Output**: `.project`, `.classpath`, and `.settings/` files

**Generate IntelliJ IDEA Project Files:**
```bash
./gradlew idea
```
**Purpose**: Creates IntelliJ IDEA project configuration files
**Output**: `.iml` and `.idea/` files

### 5.2 Code Quality Commands

**Run Code Quality Checks:**
```bash
./gradlew check
```
**Purpose**: Runs PMD, Checkstyle, and unit tests
**Includes**: Static code analysis and test execution

**SonarQube Analysis:**
```bash
./gradlew sonarqube
```
**Purpose**: Performs SonarQube code quality analysis
**Requirement**: SonarQube server must be configured

### 5.3 Testing Commands

**Run All Tests:**
```bash
./gradlew test
```
**Purpose**: Executes all unit tests across all modules
**Output**: Test reports in `build/reports/tests/`

**Run Tests for Specific Module:**
```bash
./gradlew :modules:subscriber-management:test
```
**Purpose**: Runs tests only for specified module

### 5.4 Documentation Commands

**Generate JavaDoc:**
```bash
./gradlew javadoc
```
**Purpose**: Creates API documentation from Javadoc comments
**Output**: HTML documentation in `build/docs/javadoc/`

---

## 6. Build Command Patterns

### 6.1 Module Path Patterns

**Standard Module Pattern:**
```bash
./gradlew :modules:[module-name]:[task]
```
**Examples:**
- `:modules:subscriber-management:build`
- `:modules:product-catalog:deploy`
- `:modules:billing:test`

**Sub-Module Pattern:**
```bash
./gradlew :modules:[module-name]:[sub-module]:[task]
```
**Examples:**
- `:modules:subscriber-management:subscriber-management-api:build`
- `:modules:product-catalog:product-catalog-service:deploy`

**Web Module Pattern:**
```bash
./gradlew :modules:[module-name]-web:[task]
```
**Examples:**
- `:modules:subscriber-management-web:build`
- `:modules:billing-web:deploy`

### 6.2 Environment Property Patterns

**Environment Selection:**
```bash
-Pliferay.workspace.environment=[environment]
```
**Valid Environments:**
- `local` - Local development
- `dev` - Development server
- `uat` - User acceptance testing
- `prod` - Production

**Database Vendor Selection:**
```bash
-Pdbvendor=[vendor]
```
**Valid Vendors:**
- `MySQL` - MySQL/MariaDB
- `Oracle` - Oracle Database

**Build Options:**
```bash
-PskipCheck=true    # Skip quality checks
-PskipTests=true    # Skip unit tests
```

---

## 7. Common Build Scenarios

### 7.1 Development Workflow

**Daily Development:**
```bash
# 1. Build specific module you're working on
./gradlew :modules:subscriber-management:build

# 2. Deploy for testing
./gradlew :modules:subscriber-management:deploy

# 3. Run tests
./gradlew :modules:subscriber-management:test
```

### 7.2 Integration Testing

**Full Integration Build:**
```bash
# 1. Clean build all modules
./gradlew clean build

# 2. Run all tests
./gradlew test

# 3. Deploy all modules
./gradlew deploy
```

### 7.3 Production Release

**Production Release Process:**
```bash
# 1. Run quality checks
./gradlew check

# 2. Create production distribution
./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=MySQL

# 3. Generate documentation
./gradlew javadoc
```

### 7.4 Hot Deployment

**Quick Module Update:**
```bash
# Build and deploy specific module
./gradlew :modules:subscriber-management:clean :modules:subscriber-management:build :modules:subscriber-management:deploy
```

---

## 8. Build Output Locations

### 8.1 Standard Build Outputs

**Module JAR Files:**
- `modules/[module-name]/build/libs/[module-name]-[version].jar`
- `modules/[module-name]/[sub-module]/build/libs/[sub-module]-[version].jar`

**Distribution Bundles:**
- `build/distributions/ase-[version]-[environment].tar`
- `build/distributions/ase-[version]-[environment].zip`

**Test Reports:**
- `modules/[module-name]/build/reports/tests/test/index.html`
- `build/reports/tests/test/index.html` (aggregated)

**Documentation:**
- `build/docs/javadoc/index.html`
- `modules/[module-name]/build/docs/javadoc/index.html`

### 8.2 Deployment Locations

**OSGi Modules:**
- `$LIFERAY_HOME/osgi/modules/[module-name]-[version].jar`

**Configuration Files:**
- `$LIFERAY_HOME/tomcat-9.0.43/conf/` (server configurations)
- `$LIFERAY_HOME/` (portal configurations)
