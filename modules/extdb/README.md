# External Database (ExtDB) Service Module

![Liferay](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java](https://img.shields.io/badge/Java-11-orange.svg)

The **External Database (ExtDB) Service Module** provides secondary database access functionality for the Alepo Service Enabler (ASE) platform. This module enables specific database queries to be routed to an external database instance instead of the primary CRM database, optimizing performance for heavy reporting and analytical workloads.

## Module Overview

The ExtDB module is a critical infrastructure component that implements **database load balancing** and **query routing** capabilities within the ASE architecture. It allows the system to seamlessly direct resource-intensive queries (such as reporting, analytics, and historical data retrieval) to a dedicated external database while maintaining transactional operations on the primary database.

**Problem it solves**: In enterprise telecommunications systems, heavy analytical queries can significantly impact the performance of real-time transactional operations. The ExtDB module solves this by providing a transparent mechanism to route specific queries to a secondary database instance, ensuring optimal performance for both operational and analytical workloads.

**Business domain**: This module handles **Data Access Layer optimization** and **Database Load Distribution** across the entire ASE platform.

## Module Features

- **Transparent Database Routing**: Automatically routes configured queries to external database based on system configuration
- **Configuration-Driven Query Selection**: Uses system configurations to determine which queries should use the external database
- **Seamless Integration**: Works transparently with existing DataTable and query processing infrastructure
- **Performance Optimization**: Offloads heavy reporting queries from the primary CRM database
- **Load Distribution**: Separates transactional and analytical workloads
- **JNDI-Based Connection Management**: Utilizes Tomcat JNDI for external database connection pooling

## Architecture & Components

### Module-Level Architecture

```
extdb/
├── extdb-api/                          # Public interfaces and models
│   ├── CustomQuery (Entity)           # External query entity
│   ├── CustomQueryLocalService        # Service interface
│   └── Persistence interfaces         # Data access interfaces
└── extdb-service/                      # Service implementations
    ├── DataSourceProviderImpl         # External database configuration
    ├── CustomQueryLocalServiceImpl    # Service implementation
    └── Persistence implementations    # Data access implementations
```

### Key Classes and Responsibilities

| Component | Responsibility |
|-----------|---------------|
| `DataSourceProviderImpl` | Configures and provides external database connection using `jdbc.ext.*` properties |
| `CustomQueryLocalService` | Provides session management for external database access |
| `CustomQuery` | Entity representing external database query capabilities |
| `CustomQueryPersistence` | Handles data access operations for external database |

### Data Flow

1. **Query Request**: Application requests data through standard service calls
2. **Route Decision**: `QueryContextImpl` determines database routing based on configuration
3. **Session Selection**: `getSecondarySessionIfConfigured()` selects appropriate database session
4. **Query Execution**: Query executes against primary or external database
5. **Result Return**: Results returned transparently to calling application

## Model Entities

### CustomQuery Entity

The `CustomQuery` entity is defined in `service.xml` with minimal structure to provide external database session access:

```xml
<entity name="CustomQuery" table="QustomQuery" data-source="extDataSource"
    local-service="true" remote-service="false">
    <column name="companyId" type="long"/>
    <column name="queryId" type="long" primary="true" />
</entity>
```

**Key Features**:
- Maps to `QustomQuery` table in external database
- Uses `extDataSource` configured through `DataSourceProviderImpl`
- Provides session management capabilities for external database access
- Primary purpose is session provisioning rather than data storage

## Service Layer Implementation

### CustomQueryLocalService Interface

The service provides essential session management for external database access:

```java
@Transactional(propagation = Propagation.SUPPORTS, readOnly = true)
public Session getPrimarySession();
```

### Core Service Methods

| Method | Purpose | Usage |
|--------|---------|-------|
| `getPrimarySession()` | Returns Hibernate session for external database | Used by administrator module for heavy queries |
| `createCustomQuery()` | Creates new CustomQuery instance | Standard CRUD operation |
| `addCustomQuery()` | Persists CustomQuery to external database | Standard CRUD operation |
| `updateCustomQuery()` | Updates existing CustomQuery | Standard CRUD operation |
| `deleteCustomQuery()` | Removes CustomQuery from external database | Standard CRUD operation |

## Customizing Service Implementation

### Writing/Modifying service.xml

The `service.xml` for ExtDB is intentionally minimal, focusing on session management:

```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.extdb">
    <namespace>extdb</namespace>
    <entity name="CustomQuery" table="QustomQuery" data-source="extDataSource"
        local-service="true" remote-service="false">
        <column name="companyId" type="long"/>
        <column name="queryId" type="long" primary="true" />
    </entity>
</service-builder>
```

**Key Configuration Elements**:
- `data-source="extDataSource"`: References external data source
- `remote-service="false"`: Service is for internal use only
- Minimal column structure for session management purposes

### Customizing CustomQueryLocalServiceImpl

The service implementation provides the critical `getPrimarySession()` method:

```java
@Component(property = "model.class.name=com.alepo.se.extdb.model.CustomQuery", service = AopService.class)
public class CustomQueryLocalServiceImpl extends CustomQueryLocalServiceBaseImpl {
    
    public Session getPrimarySession() {
        return customQueryPersistence.openSession();
    }
}
```

**Extension Points**:
- Add custom session management logic
- Implement connection pooling strategies
- Add session monitoring and logging
- Implement failover mechanisms

## External Database Configuration

### DataSourceProviderImpl Implementation

The core configuration class that connects to external database:

```java
public class DataSourceProviderImpl implements DataSourceProvider {
    @Override
    public DataSource getDataSource() {
        try {
            return DataSourceFactoryUtil.initDataSource(
                PropsUtil.getProperties("jdbc.ext.", true)
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
```

### OSGi Service Registration

The service is registered via `/META-INF/services/com.liferay.portal.kernel.dao.jdbc.DataSourceProvider`:

```
com.alepo.se.extdb.config.DataSourceProviderImpl
```

## Integration with Administrator Module

### Query Routing Logic

The ExtDB module integrates with the administrator module through `CustomQueryFinderImpl`:

```java
private Session getSecondarySessionIfConfigured(String hibernateSessionId) {
    Session openSession = null;
    try {
        if ("secondarySessionFactory".equalsIgnoreCase(hibernateSessionId)) {
            // Routes to external database via ExtDB module
            openSession = com.alepo.se.extdb.service.CustomQueryLocalServiceUtil.getPrimarySession();
        } else {
            openSession = openSession(); // Primary database
        }
    } catch (Exception e) {
        logger.error("Error occurred " + e.getMessage());
    }
    return openSession;
}
```

### Configuration-Driven Routing

The system uses configuration to determine which queries use external database:

```java
// In QueryContextImpl.java
configuredQueryList = Arrays.asList(SystemConfigurationsLocalServiceUtil
    .getSystemConfigurationValue("admin", "SECONDARY_DATA_SOURCE", "secondaryDataSource").split(","));

if (configuredQueryList.contains(queryId)) {
    this.hibernateSessionId = "secondarySessionFactory"; // Use ExtDB
} else {
    this.hibernateSessionId = "liferaySessionFactory";   // Use primary DB
}
```

## API Documentation

### CustomQueryLocalService Interface

| Method | Parameters | Return Type | Description |
|--------|------------|-------------|-------------|
| `getPrimarySession()` | None | `Session` | Returns Hibernate session for external database access |
| `createCustomQuery(long queryId)` | `queryId` | `CustomQuery` | Creates new CustomQuery instance |
| `addCustomQuery(CustomQuery customQuery)` | `customQuery` | `CustomQuery` | Adds CustomQuery to database |
| `updateCustomQuery(CustomQuery customQuery)` | `customQuery` | `CustomQuery` | Updates existing CustomQuery |
| `deleteCustomQuery(long queryId)` | `queryId` | `CustomQuery` | Deletes CustomQuery by ID |
| `getCustomQuery(long queryId)` | `queryId` | `CustomQuery` | Retrieves CustomQuery by ID |

### Service Utility Usage

```java
// Get external database session
Session externalSession = CustomQueryLocalServiceUtil.getPrimarySession();

// Execute custom query against external database
Query query = externalSession.createSQLQuery("SELECT * FROM reporting_table");
List<Object[]> results = query.list();
```

## Usage Examples

### Basic External Database Access

```java
import com.alepo.se.extdb.service.CustomQueryLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.Session;

// Access external database session
Session externalSession = CustomQueryLocalServiceUtil.getPrimarySession();
try {
    // Execute reporting query on external database
    String sql = "SELECT COUNT(*) FROM accounting_logs WHERE date >= ?";
    Query query = externalSession.createSQLQuery(sql);
    query.setParameter(0, startDate);
    
    Long count = (Long) query.uniqueResult();
    return count;
} finally {
    if (externalSession != null) {
        externalSession.close();
    }
}
```

### Integration with DataTable Processing

```java
// DataTable automatically routes to external database based on configuration
QueryContext queryContext = new QueryContextImpl("ACCOUNTINGLOG.LIST");
queryContext.setCustomQuery(customQuery);
queryContext.setStartCount(startIndex);
queryContext.setMaxCount(pageSize);

// This uses ExtDB if query ID is configured for external database
List<Object> results = CustomQueryLocalServiceUtil.queryResultSet(queryContext);
```

### Configuration-Based Query Routing

System configurations determine which queries use external database:

```sql
-- Configure queries to use external database
INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, CONFIGGROUP) 
VALUES ('secondaryDataSource', 'ACCOUNTINGLOG.LIST,VOUCHERREFILLHISTORY.LIST,AAA.CDR.LIST', 'admin');
```

## Dependencies

### Module Dependencies

```gradle
// extdb-service/build.gradle
dependencies {
    compile project(":modules:extdb:extdb-api")
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
}
```

### Inter-Module Dependencies

- **administrator-service**: Primary consumer for heavy reporting queries
- **Database Module**: Schema definitions for external database tables
- **Liferay Portal API**: Core framework services

### Required Liferay Services

- `DataSourceFactoryUtil`: Database connection management
- `PropsUtil`: Configuration property access
- `SessionFactoryUtil`: Hibernate session management
- Service Builder generated services

## Configuration

### Portal Properties Configuration

Configure external database connection in `portal-ext.properties`:

```properties
# External database JNDI configuration
jdbc.ext.jndi.name=jdbc/SecondaryLiferayPool
```

### Tomcat Server Configuration

Configure data source in `server.xml`:

```xml
<Resource name="jdbc/SecondaryLiferayPool" 
          auth="Container" 
          connectionTestQuery="Select 1"
          factory="com.alepo.se.security.AlepoJNDIFactory"
          type="javax.sql.DataSource"
          minimumIdle="0" 
          maximumPoolSize="200"
          connectionTimeout="300000"
          dataSourceClassName="org.mariadb.jdbc.MariaDbDataSource"
          dataSource.url="jdbc:mariadb://secondary-db:3306/reporting_db"
          dataSource.user="reporting_user"
          dataSource.password="reporting_password" />
```

### System Configuration Setup

```sql
-- Configure which queries use external database
INSERT INTO systemconfigurations (
    CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION
) VALUES (
    'secondaryDataSource', 
    'ACCOUNTINGLOG.LIST,VOUCHERREFILLHISTORY.LIST,AAA.CDR.LIST', 
    'text', 
    1, 
    'admin', 
    'Queries that should use external database for better performance'
);
```

### OSGi Component Configurations

**Bundle Configuration (bnd.bnd)**:
```properties
Bundle-Name: extdb-service
Bundle-SymbolicName: com.alepo.se.extdb.service
Bundle-Version: 12.3.0
Liferay-Require-SchemaVersion: 1.0.0
Liferay-Service: true
```

## Development & Deployment

### Module Build and Deployment

```bash
# Build ExtDB API module
cd ase/
./gradlew :modules:extdb:extdb-api:build

# Build ExtDB Service module  
./gradlew :modules:extdb:extdb-service:build
```

### Service Builder Regeneration

After modifying `service.xml`:

```bash
# Regenerate service layer
./gradlew :modules:extdb:extdb-service:buildService

# Build and deploy updated services
./gradlew :modules:extdb:build :modules:extdb:deploy
```

### Integration Testing

Verify external database connectivity:

```java
@Test
public void testExternalDatabaseConnection() {
    Session session = null;
    try {
        session = CustomQueryLocalServiceUtil.getPrimarySession();
        assertNotNull("External database session should not be null", session);
        
        // Test basic connectivity
        Query query = session.createSQLQuery("SELECT 1");
        Object result = query.uniqueResult();
        assertEquals("Connection test failed", 1, ((Number) result).intValue());
    } finally {
        if (session != null) {
            session.close();
        }
    }
}
```

## Implementation Details

### DataSourceProvider Pattern

The module implements Liferay's `DataSourceProvider` interface to integrate with the portal's data source management:

```java
public class DataSourceProviderImpl implements DataSourceProvider {
    @Override
    public DataSource getDataSource() {
        try {
            // Uses jdbc.ext.* properties for configuration
            return DataSourceFactoryUtil.initDataSource(
                PropsUtil.getProperties("jdbc.ext.", true)
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
```

### Session Management Strategy

The module provides session management through the `getPrimarySession()` method:

```java
public Session getPrimarySession() {
    return customQueryPersistence.openSession();
}
```

**Key Features**:
- Returns new session for each request
- Caller responsible for session lifecycle management
- Integrates with Hibernate's session management
- Supports transaction boundaries

### External Database Routing

Integration with query processing infrastructure:

1. **Query ID Check**: System checks if query ID is configured for external database
2. **Session Selection**: Routes to appropriate database based on configuration
3. **Transparent Execution**: Query executes without application code changes
4. **Result Processing**: Results processed identically regardless of database source

## Common Use Cases

### Heavy Reporting Queries

```java
// Configure heavy reports to use external database
String[] externalQueries = {
    "ACCOUNTINGLOG.LIST",           // CDR and usage reports
    "VOUCHERREFILLHISTORY.LIST",    // Recharge history reports  
    "CUSTOMER360.ANALYTICS",        // Customer analytics
    "REVENUE.DASHBOARD"             // Revenue reporting
};
```

### Data Archival Access

```java
// Access archived data from external database
Session archiveSession = CustomQueryLocalServiceUtil.getPrimarySession();
Query archiveQuery = archiveSession.createSQLQuery(
    "SELECT * FROM archived_transactions WHERE date BETWEEN ? AND ?"
);
```

### Performance Optimization

```java
// Route large result set queries to external database
if (expectedResultSize > LARGE_RESULT_THRESHOLD) {
    // Configure query to use external database
    configureExternalDatabase(queryId);
}
```

## Best Practices

1. **Session Management**: Always close sessions in finally blocks
2. **Query Configuration**: Use system configurations for query routing decisions
3. **Performance Monitoring**: Monitor both primary and external database performance
4. **Failover Strategy**: Implement graceful fallback to primary database
5. **Data Consistency**: Ensure external database synchronization with primary database
6. **Connection Pooling**: Configure appropriate connection pool sizes for external database

## Troubleshooting

### Common Issues

1. **Connection Failures**: Verify JNDI configuration and network connectivity
2. **Performance Issues**: Check connection pool configuration and query optimization
3. **Session Leaks**: Ensure proper session cleanup in application code
4. **Configuration Errors**: Verify `jdbc.ext.*` properties and system configurations

### Debug Configuration

Enable debug logging for external database operations:

```properties
# Add to portal-ext.properties
log4j.logger.com.alepo.se.extdb=DEBUG
log4j.logger.com.alepo.se.administrator.service.persistence.impl.CustomQueryFinderImpl=DEBUG
```

The ExtDB module is essential for maintaining ASE platform performance while supporting complex analytical and reporting requirements through dedicated external database infrastructure.