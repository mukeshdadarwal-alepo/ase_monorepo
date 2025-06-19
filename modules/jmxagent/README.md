# JMX Agent Module

Remote management and monitoring agent for Alepo Service Enabler (ASE) platform via Java Management Extensions (JMX)

![Java Version](https://img.shields.io/badge/Java-11-blue.svg)
![Liferay Version](https://img.shields.io/badge/Liferay-7.4.2-green.svg)

## Module Overview

The JMX Agent module provides a comprehensive remote management interface for the Alepo Service Enabler platform. It exposes JMX MBeans that enable administrators to perform various management operations remotely without requiring direct server access. This standalone Java application runs independently of the Liferay portal, offering secure remote access to system administration functions through standard JMX protocols.

The module addresses the critical need for remote system administration in telecom environments, where physical access to servers may be limited or impractical. It provides a centralized management interface for monitoring, configuring, and controlling various ASE components including CRM, EMS, OCS, PCRF, and other telecom services.

## Module Features

- **Remote File Management**
  - Read and tail log files in real-time
  - Upload and manage configuration files
  - List directory contents and file metadata
  - View file content with pagination support

- **Command Execution**
  - Execute predefined shell scripts for service management
  - Run custom BeanShell scripts dynamically
  - Queue-based command execution with status tracking
  - Support for both synchronous and asynchronous operations

- **Configuration Management**
  - Monitor configuration file changes with polling mechanism
  - Update application properties remotely
  - Validate configuration syntax before applying changes
  - Track configuration history and rollback capabilities

- **System Monitoring**
  - View application version information
  - Monitor service status across different components
  - Track system health metrics
  - License file management and validation

- **Service Control**
  - Start/stop/restart various ASE services
  - Manage Tomcat server lifecycle
  - Control individual telecom service components
  - Batch operations for multiple services

## Architecture & Components

### Core Components

**ListenerServer**
- Main entry point that initializes the JMX server
- Creates RMI registry and JMX connector server
- Manages the lifecycle of MBeans
- Handles port binding and network configuration

```java
public class ListenerServer {
    private Registry registry;
    private JMXConnectorServer jmxConnectorServer;
    
    public ListenerServer(int namingPort, int rmiPort, String hostIp) {
        this.namingPort = namingPort;
        this.rmiPort = rmiPort;
        this.hostIp = hostIp;
    }
}
```

**AlepoConfiguration / AlepoConfigurationMBean**
- Primary MBean implementation for remote operations
- Implements all management operations exposed via JMX
- Handles request routing to appropriate helper classes
- Manages authentication and authorization

```java
public interface AlepoConfigurationMBean {
    String callTest();
    List<String> listFiles(String targetFolder);
    TailReturn tailFile(String path, int lineCount);
    String runCommand(String commandName);
    String uploadFile(byte[] bytes, String fileName, String destPath);
}
```

**CommandHelper**
- Executes shell commands and manages operation queues
- Tracks command execution status
- Handles command output and error streams
- Implements timeout and retry mechanisms

```java
public class CommandHelper {
    private Map<String, Hashtable<String, String>> queueIdCommandNameMap = new Hashtable<>();
    private Map<String, ProcessDefinitionV2> commands;
    
    public String runCommand(String command) {
        return runCommand(command, null);
    }
}
```

**ConfigPollingHelper**
- Monitors configuration file changes
- Implements efficient file watching mechanisms
- Triggers reload operations on configuration updates
- Maintains configuration state consistency

### Data Flow

1. **Client Connection Flow**
   ```
   JMX Client → RMI Registry (port 9001) → JMX Connector Server (port 9002) → AlepoConfiguration MBean
   ```

2. **Command Execution Flow**
   ```
   MBean Request → CommandHelper → Shell Script → Process Output → Response to Client
   ```

3. **File Operation Flow**
   ```
   File Request → FilePaginator → File System → Paginated Response → Client
   ```

## Implementation Details

### File and Class Organization

**Main Classes**
- `ListenerServer.java`: JMX server initialization and lifecycle management
- `AlepoConfiguration.java`: MBean implementation with all management operations
- `AlepoConfigurationMBean.java`: JMX interface defining available operations
- `CommandHelper.java`: Command execution engine with queue management
- `BeanShellExecuter.java`: Dynamic script execution support
- `ConfigPollingHelper.java`: Configuration file monitoring service
- `FilePaginator.java`: Efficient large file reading with pagination
- `TailReturn.java`: Data structure for file tail operations

### Key Methods and APIs

**Remote Operations API**

```java
// List files in a directory
public List<String> listFiles(String targetFolder) {
    File folder = new File(targetFolder);
    File[] fList = folder.listFiles();
    List<String> lstFileNames = new ArrayList<String>();
    for (File file : fList) {
        // ... file metadata collection
    }
    return lstFileNames;
}

// Tail log files
public TailReturn tailFile(String path, int lineCount) {
    FilePaginator filePaginator = new FilePaginator();
    return filePaginator.readFile(path, lineCount);
}

// Execute commands
public String runCommand(String commandName) {
    JSONObject response = new JSONObject();
    String message = CommandHelper.getInstance().runCommand(commandName);
    response.put("response", message);
    return response.toString();
}
```

**Configuration Management**

```java
// Upload configuration files
public String uploadFile(byte[] bytes, String fileName, String destPath) {
    FileOutputStream fop = null;
    File file;
    try {
        file = new File(destPath + "/" + fileName);
        fop = new FileOutputStream(file);
        fop.write(bytes);
        fop.flush();
    }
    // ... error handling
}

// View configuration
public String viewConfiguration(String filePath) {
    PropertiesConfiguration propertiesConfiguration = new PropertiesConfiguration(filePath);
    Iterator<String> iterator = propertiesConfiguration.getKeys();
    // ... property iteration
}
```

### Shell Script Integration

The module includes predefined shell scripts for managing various services:

```properties
# From cm.properties
stop_tomcat_command=scripts/tomcatstop.sh
start_tomcat_command=scripts/tomcatstart.sh
stop_rbs_command=scripts/rbsstop.sh
start_rbs_command=scripts/rbsstart.sh
view_license_command=scripts/viewlicense.sh
upload_license_command=scripts/uploadlicense.sh
```

## Usage Examples

### Connecting to JMX Agent

```java
// JMX client connection example
String serviceUrl = "service:jmx:rmi://localhost:9002/jndi/rmi://localhost:9001/jmxrmi";
JMXServiceURL url = new JMXServiceURL(serviceUrl);
JMXConnector jmxc = JMXConnectorFactory.connect(url, null);
MBeanServerConnection mbsc = jmxc.getMBeanServerConnection();

// Create proxy for the MBean
ObjectName mbeanName = new ObjectName("bean:name=alepoConfiguration");
AlepoConfigurationMBean proxy = JMX.newMBeanProxy(mbsc, mbeanName, AlepoConfigurationMBean.class, true);
```

### Common Operations

```java
// List log files
List<String> logFiles = proxy.listFiles("/opt/alepo/logs");

// Tail application log
TailReturn logTail = proxy.tailFile("/opt/alepo/logs/application.log", 100);

// Restart a service
String result = proxy.runCommand("restart_crm");

// Upload configuration
byte[] configData = Files.readAllBytes(Paths.get("config.properties"));
proxy.uploadFile(configData, "config.properties", "/opt/alepo/config");
```

### BeanShell Script Execution

```java
// Execute custom BeanShell script
String script = "import java.util.*; Date now = new Date(); return now.toString();";
String result = proxy.runBeanShellCommand(script);
```

## Dependencies

### Core Dependencies
- **JMX (Java Management Extensions)**: Core framework for remote management
- **Apache Commons Configuration**: Configuration file handling
- **BeanShell**: Dynamic script execution
- **JSON**: Response formatting
- **Log4j**: Logging framework
- **Liferay Portal API**: Logging utilities

### Runtime Dependencies
- Java 11 or higher
- Network access to configured JMX ports (9001, 9002 by default)
- File system permissions for managed directories
- Shell environment for script execution

## Configuration

### Main Configuration (cm.properties)

```properties
# JMX Server Configuration
cmhostip=localhost
namingPort=9001
rmiPort=9002

# Polling Configuration
CONFIG_POLL=true
CONFIG_POLL_INTERVAL=5

# Command Definitions
stop_tomcat_command=scripts/tomcatstop.sh
start_tomcat_command=scripts/tomcatstart.sh
view_logs_command=scripts/viewlogs.sh
check_version_command=scripts/checkversion.sh

# Service Management Commands
start_crm=scripts/crmstart.sh
stop_crm=scripts/crmstop.sh
restart_crm=scripts/crmrestart.sh
# ... additional service commands
```

### Logging Configuration (log4j.xml)

```xml
<log4j:configuration>
    <appender name="FILE" class="org.apache.log4j.DailyRollingFileAppender">
        <param name="File" value="logs/jmxagent.log"/>
        <param name="DatePattern" value="'.'yyyy-MM-dd"/>
        <layout class="org.apache.log4j.PatternLayout">
            <param name="ConversionPattern" value="%d{ISO8601} %-5p [%c] %m%n"/>
        </layout>
    </appender>
</log4j:configuration>
```

### Security Configuration

The module supports various security configurations:
- RMI authentication settings
- SSL/TLS support for secure connections
- Access control lists for operations
- Command execution restrictions

## Development & Deployment

### Building the Module

```bash
cd ase/
./gradlew :modules:jmxagent:build
```

### Creating Distribution Package

```bash
cd ase/
./gradlew :modules:jmxagent:jar
```

### Installation

1. Copy the generated JAR file to the target server:
   ```bash
   cp build/libs/jmxagent-*.jar /opt/alepo/jmxagent/
   ```

2. Copy configuration files:
   ```bash
   cp src/main/resources/*.properties /opt/alepo/jmxagent/
   cp src/main/resources/log4j.xml /opt/alepo/jmxagent/
   ```

3. Copy shell scripts:
   ```bash
   cp -r scripts/ /opt/alepo/jmxagent/
   chmod +x /opt/alepo/jmxagent/scripts/*.sh
   ```

### Starting the JMX Agent

```bash
cd /opt/alepo/jmxagent
./jmxagent.sh start
```

### Stopping the JMX Agent

```bash
cd /opt/alepo/jmxagent
./jmxagent.sh stop
```

### Monitoring

Check the agent status:
```bash
./jmxagent.sh status
```

View logs:
```bash
tail -f logs/jmxagent.log
```

## Troubleshooting

### Common Issues

1. **Port Binding Errors**
   - Check if ports 9001 and 9002 are available
   - Verify no other JMX agents are running
   - Check firewall settings

2. **Connection Refused**
   - Verify the agent is running
   - Check network connectivity
   - Ensure correct host IP in configuration

3. **Command Execution Failures**
   - Verify shell scripts have execute permissions
   - Check script paths in cm.properties
   - Review command output in logs

4. **Memory Issues**
   - Adjust JVM heap settings in startup script
   - Monitor memory usage via JMX
   - Enable garbage collection logging

### Debug Mode

Enable debug logging by modifying log4j.xml:
```xml
<logger name="com.alepo.jmxagent">
    <level value="DEBUG"/>
</logger>
```

## Security Considerations

- **Network Security**: Always use firewall rules to restrict access to JMX ports
- **Authentication**: Enable JMX authentication in production environments
- **Command Execution**: Restrict available commands and validate inputs
- **File Access**: Implement proper file access controls
- **SSL/TLS**: Enable secure connections for production deployments
- **Audit Logging**: Enable comprehensive audit trails for all operations