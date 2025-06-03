# Alepo Service Enabler (ASE)

A comprehensive telecommunications service management platform built on Liferay 7.4.2 framework, providing modular solutions for Customer Relationship Management (CRM), and AAA-EMS functionalities.

[![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue)](https://www.liferay.com/)
[![Java](https://img.shields.io/badge/Java-11-orange)](https://openjdk.java.net/projects/jdk/11/)
[![Gradle](https://img.shields.io/badge/Gradle-Build-green)](https://gradle.org/)

## 1. Overview

Alepo Service Enabler (ASE) is a modular enterprise solution designed for telecommunications service providers to manage their complete business operations. The platform provides a unified interface for managing subscribers, services, billing, inventory, and administrative functions.

The system is composed of two main products:
- **AAA EMS (Entity Management System)**: Manages AAA server configurations and operations
- **CRM (Customer Relationship Management)**: Handles customer lifecycle, billing, products, and services


The platform is designed for high-availability deployments in carrier-grade environments with support for multi-tenancy, clustering, and extensive customization capabilities.

## 2. Features

- **Multi-Product Architecture**: Supports AAA/EMS and CRM as separate deployable products
- **Modular Design**: OSGi-based microservices architecture with clear API/Service/Web separation
- **High Availability**: Clustering support with configurable load balancing
- **Multi-Database Support**: MariaDB/MySQL and Oracle with read/write separation
- **Security**: SSO integration (Keycloak/OKTA), role-based access control, and data encryption
- **Multi-tenancy**: Support for multiple organizations and resellers
- **Internationalization**: Multi-language support
- **Theme Customization**: Wintersky theme with responsive design

## 3. Architecture

### 3.1 High-Level Architecture
```
┌─────────────────────────────────────────────────────────────┐
│                    Web Layer (Portlets)                     │
├─────────────────────────────────────────────────────────────┤
│                    Service Layer (APIs)                     │
├─────────────────────────────────────────────────────────────┤
│                 Data Access Layer (Models)                  │
├─────────────────────────────────────────────────────────────┤
│                    Database Layer                           │
│           (MariaDB/MySQL, Oracle, External DBs)             │
└─────────────────────────────────────────────────────────────┘
```

### 3.2 Module Organization
- **API Modules**: Service interfaces and model definitions (`*-api`)
- **Service Modules**: Business logic implementation (`*-service`)
- **Web Modules**: User interface portlets (`*-web`)
- **Extension Modules**: Liferay platform extensions and customizations
- **Utility Modules**: Shared libraries and common functionality

### 3.3 Key Components

#### 3.3.1 Core Modules
- **Administrator**: System administration, audit trails, pipeline management
- **Utils**: Common utilities and helper functions
- **Liferay Extension**: Custom Liferay extensions and hooks
- **Notification**: Multi-channel notification delivery (SMS, Email, Web)
- **Rest Service**: REST web service implementations
- **Import/Export**: Batch processing and data migration utilities
- **Reports**: BIRT-based reporting with custom report generation

#### 3.3.2 Business Modules
- **Subscriber Management**: Complete subscriber lifecycle management
- **Product Catalog**: Product, service, and pricing configuration with discount policies and tax management
- **Billing**: Invoice generation, payment processing, and financial reporting
- **Rating & Charging**: Real-time rating engine
- **Inventory Management**: Resource allocation, transfer and tracking
- **Reseller Management**: Distributor and reseller operations
- **Provisioning**: Service provisioning workflows
- **Trouble Ticket**: Issue tracking and management
- **Payment Gateway**: Integration with payment providers

#### 3.3.3 UI Components
- **Web Portlets**: Liferay portlets for each functional area
- **Themes**: Wintersky theme and Alepo theme
- **Taglibs**: Custom tag libraries (core, datatable, customfields)

#### 3.3.4 Database Configuration
The system supports multiple database configurations:
- **Read Database**: `jdbc/ReadLiferayPool` - Optimized for read operations
- **Write Database**: `jdbc/WriteLiferayPool` - Primary transaction database
- **Secondary Database**: `jdbc/SecondaryLiferayPool` - Load balancing and reporting
- **External Database**: `jdbc/SecondaryLiferayPool` - External system integration

#### 3.3.5 Logging Architecture
Structured logging with multiple appenders:
- **ASE Logger**: Application-specific logging (`ase.%date%.log`)
- **Notification Logger**: Communication tracking (`notification.%date%.log`)
- **Performance Logger**: Performance metrics (`performance.%date%.log`)
- **Web Service Logger**: API call logging (`webservice.%date%.log`)

## 4. Installation

### 4.1 Prerequisites
- Java 11
- MariaDB 10.x or Oracle 19c
- Minimum 8GB RAM, 16GB recommended
- 20GB+ disk space for full installation

### 4.2 Environment Setup
To start development work, a developer clones this repository and configures the `CRM_Dev.properties` file. This file lists the submodules that make up the CRM product. Each product (such as CRM or AAAEMS) is defined by a specific set of submodules, and these are enumerated in their respective properties files (e.g., `CRM_Dev.properties` for CRM, `AAAEMS_Dev.properties` for AAAEMS).

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd ase
   ```

   After configuring the properties file, the developer executes the following command to check out the relevant submodules:

   For CRM:
   ```bash
   sh checkout.sh CRM_Dev
   ```

   Once this command is executed, the code for the CRM-related submodules is checked out into the `modules` folder.

   - `CRM_Dev.properties` defines the submodules for the CRM product.
   - `AAAEMS_Dev.properties` defines the submodules for the AAAEMS product.


2. **Set environment properties**
   ```bash
   # Edit gradle.properties
   vi gradle.properties

   # Set your environment
   liferay.workspace.environment=<environment>
   ```
3. **Initialize bundle**
   ```bash
   ./gradlew initBundle
   ```

4. **Set environment variables**
   ```bash
   export LIFERAY_HOME=<liferay server bundle path>
   export CATALINA_HOME=$LIFERAY_HOME/tomcat-9.0.43
   export ASE_HOME=$LIFERAY_HOME/tomcat-9.0.43
   ```

5. **Configure database**
   ```bash
   # For MySQL/MariaDB
   cp configs/common/tomcat-9.0.43/conf/server.xml.MariaDB configs/common/tomcat-9.0.43/conf/server.xml

   # For Oracle
   cp configs/common/tomcat-9.0.43/conf/server.xml.Oracle configs/common/tomcat-9.0.43/conf/server.xml
   ```

6. **Initialize database schema**
   ```bash
   # Navigate to database scripts
   cd modules/database/MySQL  # or Oracle

   # Run Liquibase migrations
   java -jar liquibase.jar --defaultsFile=liquibase.properties update
   ```

7. **Build the project**
   ```bash
   # Build all modules
   ./gradlew build

   # Create distribution bundle
   ./gradlew distBundleZip # For Zip file
   ./gradlew distBundleTar # For Tar file
   ```

8. **Deploy modules**
   ```bash
   ./gradlew deploy
   ```

9. **Start the server**
   ```bash
   # Start server
   cd $ASE_HOME
   ./bin/startup.sh
   ```


## 5. Usage

### 5.1 Access the application
   - URL: `http://localhost:8080`
   - Admin user: `master` / `admin`

### 5.2 Production Deployment

1. **Environment-specific builds**
   ```bash
   # Production build
   ./gradlew distBundleTar -Pliferay.workspace.environment=prod

   # UAT build
   ./gradlew distBundleTar -Pliferay.workspace.environment=uat

   # Skip quality checks for faster builds
   ./gradlew distBundleTar -Pliferay.workspace.environment=prod -PskipCheck=true

   # Database vendor selection
   ./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=Oracle
   ./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=MySQL
   ```

### 5.3 Module Management

Individual modules can be built and deployed separately:

```bash
# Build specific module
./gradlew :modules:subscriber-management:build

# Build API or service module
./gradlew :modules:subscriber-management:subscriber-management-api:build

# Build web module
./gradlew :modules:subscriber-management-web:build

# Deploy single module
./gradlew :modules:subscriber-management:deploy
```

## 6. Configuration

### 6.1 Environment Configuration

The platform supports multiple deployment environments configured in the `configs/` directory:

- **common/**: Shared configuration across all environments
- **local/**: Local development settings
- **dev/**: Development environment configuration
- **uat/**: User acceptance testing environment
- **prod/**: Production environment settings

### 6.2 Key Configuration Files

#### 6.2.1 Portal Configuration (`portal-ext.properties`)
- **Database**: Connection pool settings via JNDI
- **Authentication**: Auth type, SSO configuration
- **Session**: Timeout, concurrent login settings
- **Clustering**: Channel names and properties
- **Roles**: System roles and permissions

```properties
# Database configuration
jdbc.default.jndi.name=jdbc/ReadLiferayPool
jdbc.write.jndi.name=jdbc/WriteLiferayPool

# Company settings
company.default.name=Alepo
company.default.web.id=alepo.com
company.security.auth.type=screenName

# Session management
session.timeout=15
session.timeout.redirect.on.expire=true

# SSO configuration
alepo.sso.enabled=false
alepo.sso.provider=keycloak
alepo.sso.issuerURL=http://localhost:9080/auth/realms/alepo
```

#### 6.2.2 Server Configuration (`server.xml`)
- **Connectors**: HTTP/HTTPS port configuration
- **Thread pools**: Max threads and connection settings
- **JNDI Resources**: Database connection pools
  - ReadLiferayPool: Read operations
  - WriteLiferayPool: Write operations
  - SecondaryLiferayPool: Heavy queries

### 6.3 ASE Configuration Folder (`configs/common/tomcat-9.0.43/conf/ase`)
- **Alepo-License.lic**: License file (required)
- **TPL/**: Template files
  - `ImportUser.txt`: User import template
  - `systemusers_ext.properties`: Import default System users
- **database/**: Database-specific SQL scripts (copied during build)
- **menu/**: LAR files for menu structure
  - `AdminSite.lar`: Admin portal menu
  - `GuestSite.lar`: Guest portal menu
- **tenant/**: Multi-tenant configuration settings

### 6.4 System Roles and Permissions

The platform includes predefined system roles:
- **API**: Service integration access
- **POS Admin/Agent**: Point of sale management
- **Co-Admin**: Administrative privileges
- **Customer Service**: Support operations
- **End Customer**: Customer portal access
- **Field Technician**: Field operations
- **Sales/Accountant**: Business operations
- **Supervisor**: Management oversight
- **Distributor Admin/Agent**: Channel management

## 7. Development

### 7.1 Setting Up Development Environment

1. **IDE Setup**
   - IntelliJ IDEA/Eclipse with Liferay plugin/Liferay Development Studio/VSCode or Cursor with Java and gradle extensions
   - Install Blade CLI:
   ```bash
   curl -L https://raw.githubusercontent.com/liferay/liferay-blade-cli/master/cli/installers/local | sh
   ```

   ```bash
   # Generate IDE project files
   ./gradlew eclipse  # for Eclipse
   ./gradlew idea     # for IntelliJ IDEA
   ```

2. **Code Quality Tools**
   ```bash
   # Run code quality checks
   ./gradlew check

   # SonarQube analysis
   ./gradlew sonarqube
   ```

3. **Testing**
   ```bash
   # Run all tests
   ./gradlew test
   ```

4. **Create JavaDoc**
   ```bash
   ./gradlew javadoc
   ```

### 7.2 Creating New Modules

1. **Service Builder Module**
   ```bash
   blade create -t service-builder subscriber-management
   ```

2. **MVC Portlet**
   ```bash
   blade create -t mvc-portlet "userdocuments"
   ```

3. **REST Service**
   ```bash
   blade create -t rest-builder "rest-services"
   ```

### 7.3 Code Standards

- **Java 11** compatibility required
- **OSGi** bundle structure for all modules
- **Service Builder** for data model generation
- **Liferay MVC Portlet** framework for web components
- **JAX-RS** for REST service implementation
- **Comprehensive Javadoc** for all public APIs

### 7.4 Build Customizations

The build system includes several custom tasks:

- **distBundle**: Creates complete deployment package
- **copyDatabase**: Copies database-specific configurations
- **copyRootGitProperties**: Adds build metadata

## 8. Dependencies

### 8.1 Core Platform Dependencies
- **Liferay Portal**: 7.4-ga2 (Base portal framework)
- **Apache Tomcat**: 9.0.43 (Application server)
- **HikariCP**: 3.1.0 (Database connection pooling)
- **MariaDB Client**: 3.0.11 / **Oracle JDBC**: 23.2.0.0
- **Log4j**: 2.17.2 (Logging framework)
- **Liquibase**: Database migration management
- **Keycloak**: 16.1.0 (SSO integration)

### 8.2 Business Logic Dependencies
- **Apache Axis**: Web service framework
- **Spring Framework**: Dependency injection and transaction management
- **Hibernate**: ORM and data persistence
- **BIRT**: Reporting engine
- **ActiveMQ**: Message queuing for notifications

### 8.3 Development Dependencies
- **Gradle**: 7.x (Build automation)
- **Blade CLI**: Liferay development tools
- **JUnit**: Unit testing framework
- **Checkstyle/PMD**: Code quality analysis

### 8.4 Debug Mode
Enable debug logging:
```xml
<!-- In portal-log4j.xml -->
<Logger level="DEBUG" name="com.alepo.se" />
```
### 8.5 Performance Tuning
1. Enable connection pool monitoring
2. Adjust thread pool sizes in `server.xml`
3. Configure proper JVM heap and GC settings
4. Use read/write database separation
5. Enable caching where appropriate

### 8.6 Getting Help
- Check application logs in `tomcat/logs/`
- Contact Alepo support with error details and logs

### 8.7 Log Locations

- **Application Logs**: `${CATALINA_HOME}/logs/ase.*.log`
- **Tomcat Logs**: `${CATALINA_HOME}/logs/catalina.out`
- **Performance Logs**: `${CATALINA_HOME}/logs/performance.*.log`
- **Notification Logs**: `${CATALINA_HOME}/logs/notification.*.log`
- **Web Service Logs**: `${CATALINA_HOME}/logs/webservice.*.log`