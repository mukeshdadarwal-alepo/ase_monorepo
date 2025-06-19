# Configuration Management Service Module

![Liferay 7.4](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java Version](https://img.shields.io/badge/Java-11-orange.svg)

Centralized configuration management service for distributed node management via JMX with SVN version control integration.

## Module Overview

The Configuration Management service module provides a comprehensive solution for managing configurations across distributed nodes in the Alepo Service Enabler (ASE) architecture. It enables centralized control of configuration files, operations, and logging across multiple servers through JMX (Java Management Extensions) connectivity.

This module solves the challenge of maintaining consistent configurations across a distributed deployment, providing version control, change tracking, and automated synchronization of configuration updates. It supports both synchronous and asynchronous operations, making it suitable for real-time configuration changes and scheduled batch updates.

## Module Features

- **JMX-based Remote Management**: Connect to and manage remote nodes through JMX protocols
- **SVN Version Control Integration**: Track configuration changes with full version history
- **Multi-Node Configuration Deployment**: Apply configurations across multiple nodes simultaneously
- **Configuration File Management**: Centralized storage and distribution of configuration files
- **Operation Execution**: Run predefined operations/commands on remote nodes
- **Log File Access**: Read and monitor log files from remote nodes
- **License Management**: Manage and deploy license files across nodes
- **Real-time Monitoring**: Background thread monitors and applies pending configurations
- **DSC Notification Support**: UDP-based notifications for Diameter Signaling Controller components
- **Multi-tenancy Support**: Complete isolation between different companies/tenants

## Architecture & Components

### Module Structure
```
config-management/
├── config-management-api/          # Service interfaces and model definitions
├── config-management-service/      # Service implementations and persistence
└── config-management-web/          # Web portlets (separate module)
```

### Key Components

#### CMProcessingFactory
Central factory class managing all configuration operations:
```java
private static CMProcessingFactory factory = new CMProcessingFactory();
private Map<String, MBeanServerConnection> connectionMap = new HashMap<String, MBeanServerConnection>();
```

#### CMConfUpdateHelper
Background thread monitoring and applying configurations:
```java
public final class CMConfUpdateHelper extends Thread {
    private static CMConfUpdateHelper instance = new CMConfUpdateHelper();
    CMProcessingFactory factory = CMProcessingFactory.getInstance();
}
```

#### SVNHelper
SVN integration for version control:
```java
public final class SVNHelper {
    private static final SVNHelper instance = new SVNHelper();
    private boolean svnEnabled;
    private String svnURL;
}
```

## Model Entities

### ConfNodeType
Defines types of configuration nodes (e.g., server types):
```xml
<entity name="ConfNodeType" table="confnodetypes" local-service="true" cache-enabled="false">
    <column name="recId" type="long" primary="true" db-name="recid" />
    <column name="typeName" type="String" />
    <column name="description" type="String" />
    <column name="installationPath" type="String" />
</entity>
```

### ConfNode
Individual nodes/servers with JMX connectivity:
```xml
<entity name="ConfNode" table="confnodes" local-service="true" cache-enabled="false">
    <column name="recId" type="long" primary="true" db-name="recid" />
    <column name="nodeType" type="long" />
    <column name="host" type="String" />
    <column name="jmxUri" type="String" />
    <column name="jmxUser" type="String" />
    <column name="jmxPassword" type="String" />
    <column name="isMaster" type="int" />
</entity>
```

### Configurations
Main configuration change records:
```xml
<entity name="Configurations" table="configurations" local-service="true" cache-enabled="false">
    <column name="configId" type="long" primary="true" db-name="configId" />
    <column name="operationIds" type="String" />
    <column name="confPathId" type="long" />
    <column name="configurationFile" type="String" />
    <column name="dateAdded" type="Date" />
    <column name="clusterOperation" type="int" />
</entity>
```

### ConfigurationNodes
Tracks configuration status per node:
```xml
<entity name="ConfigurationNodes" table="configurationnodes" local-service="true" cache-enabled="false">
    <column name="nodeId" type="long" />
    <column name="svnVersion" type="long" />
    <column name="configId" type="long" />
    <column name="isProcessed" type="int" />
    <column name="updatedDate" type="Date" />
</entity>
```

## Service Layer Implementation

### LocalService Methods
The module generates standard CRUD operations for each entity:
```java
// Example: ConfNodeLocalServiceUtil
ConfNode node = ConfNodeLocalServiceUtil.createConfNode(0L);
node.setHost("server1.example.com");
node.setJmxUri("service:jmx:rmi:///jndi/rmi://server1:9999/jmxrmi");
ConfNodeLocalServiceUtil.addConfNode(node);

// Finder method usage
List<ConfNode> nodes = ConfNodeLocalServiceUtil.getConfNodesByCompanyId(companyId);
```

### Custom Service Methods
Currently, all LocalServiceImpl classes are empty shells awaiting custom implementation:
```java
@Component(
    property = "model.class.name=com.alepo.se.config.management.model.ConfNode",
    service = AopService.class
)
public class ConfNodeLocalServiceImpl extends ConfNodeLocalServiceBaseImpl {
    // Custom business logic to be implemented here
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml
To add new entities or modify existing ones:
```xml
<!-- Add new finder method -->
<finder name="NodeTypeAndMaster" return-type="Collection">
    <finder-column name="nodeType" />
    <finder-column name="isMaster" />
    <finder-column name="companyId" />
</finder>
```

### Customizing *Impl.java files
Add business logic to model implementations:
```java
public class ConfNodeImpl extends ConfNodeBaseImpl {
    @Override
    public void setJmxPassword(String jmxPassword) {
        // Encrypt password before storing
        String encrypted = EncryptionUtil.encrypt(jmxPassword);
        super.setJmxPassword(encrypted);
    }
}
```

Add custom service methods:
```java
public class ConfNodeLocalServiceImpl extends ConfNodeLocalServiceBaseImpl {
    public List<ConfNode> getMasterNodes(long companyId) throws SystemException {
        return confNodePersistence.findByCompanyId_IsMaster(companyId, 1);
    }
    
    public boolean testJMXConnection(long nodeId) throws CMException {
        ConfNode node = getConfNode(nodeId);
        return CMProcessingFactory.getInstance().testConnection(node);
    }
}
```

## Pipeline Workflow Documentation

**Note**: This module does NOT use the pipeline framework. Instead, it uses direct service implementation patterns with the factory and helper classes.

### Configuration Processing Flow
1. Configuration changes are saved to the database
2. CMConfUpdateHelper thread monitors for unprocessed configurations
3. CMProcessingFactory applies configurations to nodes via JMX
4. Configuration status is updated in ConfigurationNodes table

## API Documentation

### CMProcessingFactory Methods
```java
// Get singleton instance
CMProcessingFactory factory = CMProcessingFactory.getInstance();

// Get JMX configuration bean
AlepoConfigurationMBean bean = factory.getConfigurationBean(node);

// Read configuration file
String content = factory.readFile(node, filePath);

// Apply configuration
factory.applyConfiguration(node, configuration);

// Check if configuration is updated
boolean updated = factory.isConfigurationUpdated(node, configuration);
```

### CMConfUpdateHelper Usage
```java
// Start monitoring thread
CMConfUpdateHelper helper = CMConfUpdateHelper.getInstance();
helper.start();

// Configure schedule time (in admin.conf)
// [ConfigurationManagement]
// failedConfigurationProcessTimeInMin=5
```

### SVNHelper Methods
```java
// Get SVN helper instance
SVNHelper svn = SVNHelper.getInstance();

// Create/update file in SVN
long revision = svn.createFile(filePath, content, commitMessage);

// Read file from SVN
String content = svn.readFile(filePath, revision);

// Get file history
List<SVNLogEntry> history = svn.getFileHistory(filePath);
```

## Implementation Details

### CMProcessingFactory
Manages JMX connections and configuration operations:
- Maintains connection pool for JMX connections
- Handles JMX authentication with encrypted credentials
- Provides methods for file operations, license management, and configuration deployment
- Integrates with SVN for version control

### CMConfUpdateHelper
Background monitoring thread:
- Runs continuously with configurable schedule (default 5 minutes)
- Queries database for pending configurations
- Processes configurations in order
- Updates configuration status after processing

### SVNHelper
Version control integration:
- Supports file create, read, update operations
- Maintains revision history
- Configurable through admin.conf properties

### NotifyDSC
UDP notification service:
```java
public static void notifyDSC(long configurationId, long nodeId, String notifyURL, String operation, String data)
```

## Usage Examples

### Creating a Configuration Node
```java
// Create new node
ConfNode node = ConfNodeLocalServiceUtil.createConfNode(0L);
node.setHost("app-server-01");
node.setHostAddress("192.168.1.100");
node.setJmxUri("service:jmx:rmi:///jndi/rmi://192.168.1.100:9999/jmxrmi");
node.setJmxUser("admin");
node.setJmxPassword("encrypted_password");
node.setNodeType(1L); // Server type ID
node.setIsMaster(0);
node.setCompanyId(companyId);

// Save node
node = ConfNodeLocalServiceUtil.addConfNode(node);
```

### Reading Configuration File from Node
```java
CMProcessingFactory factory = CMProcessingFactory.getInstance();
ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);
ConfFilePath filePath = ConfFilePathLocalServiceUtil.getConfFilePath(filePathId);

String content = factory.readFile(node, filePath);
```

### Applying Configuration to Nodes
```java
// Create configuration record
Configurations config = ConfigurationsLocalServiceUtil.createConfigurations(0L);
config.setConfPathId(filePathId);
config.setConfigurationFile(configContent);
config.setDateAdded(new Date());
config.setUpdatingHost(factory.getHostAddress());
config.setClusterOperation(1); // Apply to all nodes
config = ConfigurationsLocalServiceUtil.addConfigurations(config);

// Create node mapping
ConfigurationNodes nodeConfig = ConfigurationNodesLocalServiceUtil.createConfigurationNodes(0L);
nodeConfig.setNodeId(nodeId);
nodeConfig.setConfigId(config.getConfigId());
nodeConfig.setIsProcessed(0);
ConfigurationNodesLocalServiceUtil.addConfigurationNodes(nodeConfig);

// CMConfUpdateHelper will process it automatically
```

## Dependencies

### Module-specific Dependencies
- **administrator-api**: For CustomQueryLocalServiceUtil and utilities
- **jmxagent**: JMX connectivity components
- **utils**: Common utility classes
- **SVNKit (1.9.1)**: SVN repository operations
- **Apache Commons IO (2.8.0)**: File operations
- **JSON (20210307)**: JSON processing

### Liferay Dependencies
- Liferay Portal API
- Liferay Service Builder
- OSGi Declarative Services

## Configuration

### Build Configuration
```bash
cd ase/
./gradlew :modules:config-management:config-management-api:deploy
./gradlew :modules:config-management:config-management-service:deploy
```

### Runtime Configuration (admin.conf)
```properties
[ConfigurationManagement]
SVNEnabled=true
SVNRepositiryURL=http://svn.example.com/config
SVNUserName=svnuser
SVNPassword=svnpass
failedConfigurationProcessTimeInMin=5
```

### JMX Authentication
JMX credentials are read from:
```java
String path = System.getProperty("com.sun.management.jmxremote.password.file");
```

### OSGi Component Configuration
Service components use Declarative Services:
```java
@Component(
    property = "model.class.name=com.alepo.se.config.management.model.ConfNode",
    service = AopService.class
)
```

## Development & Deployment

### Build Commands
```bash
# Build entire module
./gradlew :modules:config-management:build

# Build and deploy API
./gradlew :modules:config-management:config-management-api:build
./gradlew :modules:config-management:config-management-api:deploy

# Build and deploy service
./gradlew :modules:config-management:config-management-service:build
./gradlew :modules:config-management:config-management-service:deploy

# Generate service layer after service.xml changes
./gradlew :modules:config-management:config-management-service:buildService
```

### Module Startup
The module initializes automatically via CMStartupEvents when Liferay starts:
- Starts CMConfUpdateHelper monitoring thread
- Initializes SVN connection if enabled
- Sets up JMX connection pools

### Deployment Structure
```
$LIFERAY_HOME/osgi/modules/
├── com.alepo.se.config.management.api-1.0.0.jar
└── com.alepo.se.config.management.service-1.0.0.jar
```