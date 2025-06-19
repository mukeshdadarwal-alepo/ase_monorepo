# Notification Service Module

![Java](https://img.shields.io/badge/Java-11-blue) ![Liferay](https://img.shields.io/badge/Liferay-7.4-green)

A comprehensive notification service module for the Alepo Service Enabler (ASE) platform that provides multi-channel communication capabilities including email, SMS, push notifications, and WhatsApp messaging.

## Module Overview

The Notification Service Module serves as the central communication hub for the ASE ecosystem, providing reliable, scalable, and auditable notification delivery across multiple channels. It implements sophisticated template processing, rate limiting, scheduling capabilities, and comprehensive audit trails for all notification activities.

### Problem It Solves

In enterprise telecommunications environments, there's a critical need for:
- **Unified Communication**: Single interface for multiple notification channels (email, SMS, push, WhatsApp)
- **Dynamic Content**: Template-based messaging with variable substitution from entity data
- **Rate Management**: Configurable throttling to prevent system overload
- **Reliability**: Retry mechanisms and failure handling for mission-critical notifications
- **Audit Compliance**: Complete tracking and logging of all notification activities
- **Scheduled Delivery**: Time-based and rule-based notification scheduling

### Business Domain

This service module handles:
- **Customer Communications**: Service activation, billing notifications, promotional messages
- **System Alerts**: Technical notifications, threshold breaches, system status updates
- **Workflow Notifications**: Process completion, approval requests, status changes
- **Scheduled Reports**: Automated delivery of reports and statements

## Module Features

### Core Capabilities
- **Multi-Channel Support**: Email, SMS, Push, WhatsApp, and REST API notifications
- **Dynamic Templates**: Variable substitution with `[variable]` syntax from entity data
- **Rate Limiting**: Per-event-type throttling using Google Guava RateLimiter
- **Retry Logic**: Configurable retry attempts for failed notifications
- **Script Execution**: Before/after processing scripts using Groovy shell
- **Scheduled Notifications**: Email rules with cron-like scheduling
- **Message Queuing**: ActiveMQ integration for asynchronous processing
- **Audit Trail**: Complete notification processing history and logging

### Advanced Features
- **Attachment Support**: File attachments and inline content for emails
- **Message Segmentation**: Automatic SMS message splitting for long content
- **HTML Content Detection**: Automatic content type determination
- **Multi-Tenant Support**: Company-based data isolation
- **SMPP Protocol**: Direct SMS gateway integration
- **Pipeline Integration**: Workflow framework integration for complex processing

## Architecture & Components

### Module Structure
```
notification/
├── notification-api/          # Public interfaces and models
│   ├── processors/           # Notification processors
│   ├── model/               # Entity interfaces
│   ├── service/             # Service interfaces
│   └── constants/           # API constants
└── notification-service/     # Implementation layer
    ├── service/impl/        # Service implementations
    ├── model/impl/          # Entity implementations
    └── service/persistence/ # Data access layer
```

### Key Components

#### Service Layer
- **NotificationLocalService**: Main orchestration service for notification processing
- **EventLocalService**: Event definition and management
- **EmailRuleLocalService**: Email rule processing with scheduling
- **SMPPConfigurationLocalService**: SMS gateway configuration management

#### Processing Layer
- **Dispatcher**: Central notification dispatcher with rate limiting
- **NotificationMain**: Singleton consumer manager for message processing
- **EventConsumer**: ActiveMQ message queue consumer
- **Notification (Abstract)**: Base class with template method pattern

#### Processor Classes
- **EmailNotificationProcessor**: Email delivery with attachment support
- **SMSNotificationProcessor**: SMS delivery via SMPP protocol
- **PushNotificationProcessor**: Push notification handling
- **WhatsAppNotificationProcessor**: WhatsApp messaging integration
- **NotificationRestProcessor**: REST API notification processing

## Model Entities

The service.xml defines the following core entities:

### Core Entities

#### Event
```xml
<entity name="Event" table="event" local-service="true" cache-enabled="false">
    <column name="eventname" type="String"/>
    <column name="subject" type="String"/>
    <column name="contents" type="String"/>
    <column name="beforesc" type="String"/>
    <column name="aftersc" type="String"/>
    <!-- Additional columns for multi-tenancy and custom fields -->
</entity>
```
- **Purpose**: Event definitions with subject, content, and processing scripts
- **Key Features**: Before/after script execution, multi-tenant support
- **Finder Methods**: `findByEventNameAndCompanyId`, `findByCompanyId`

#### EventType
```xml
<entity name="EventType" table="eventtype" local-service="true" cache-enabled="false">
    <column name="typename" type="String"/>
    <column name="classname" type="String"/>
    <column name="htmlcontents" type="String"/>
</entity>
```
- **Purpose**: Event type classifications with processor mappings
- **Key Features**: HTML content templates, field configurations

#### NotificationObj
```xml
<entity name="NotificationObj" table="notifications" local-service="true" cache-enabled="false">
    <column name="notificationId" type="long" primary="true"/>
    <column name="eventName" type="String"/>
    <column name="retryCount" type="int"/>
    <column name="timetolive" type="long"/>
</entity>
```
- **Purpose**: Notification instances with retry logic and TTL
- **Key Features**: Retry tracking, expiration management, status monitoring

#### EventVariables
```xml
<entity name="EventVariables" table="eventvariables" local-service="true" cache-enabled="false">
    <column name="variableName" type="String" primary="true"/>
    <column name="executeScript" type="String"/>
</entity>
```
- **Purpose**: Dynamic variables with executable Groovy scripts
- **Key Features**: Runtime variable computation, context-aware execution

### Configuration Entities

#### SMPPConfiguration
- **Purpose**: SMS gateway configuration for SMPP protocol
- **Features**: Connection parameters, encoding settings, routing configuration

#### EmailRule
- **Purpose**: Scheduled email rule definitions
- **Features**: Cron-like scheduling, SQL-based recipient selection, delivery reports

#### Audit Entities
- **NotificationLog**: Processing history and status tracking
- **EmailRuleLog**: Email rule execution tracking
- **EmailRuleTransactionLog**: Individual transaction logging

## Service Layer Implementation

### LocalService Methods

#### Core Notification Operations
```java
// Event management
Event getEvent(String eventName, long companyId);
List<Event> getEventsByCompanyId(long companyId);

// Notification processing
NotificationObj addNotificationObj(NotificationObj notification);
List<NotificationLog> getNotificationLogsByNotificationId(long notificationId);

// Configuration management
List<SMPPConfiguration> getSMPPConfigurationsByCompanyId(long companyId);
```

### Service Layer Patterns

#### Multi-Tenant Data Access
```java
public List<Event> getEventsByCompanyId(long companyId) throws SystemException {
    return eventPersistence.findByCompanyId(companyId);
}
```

#### Audit Trail Integration
```java
public NotificationLog addNotificationLog(NotificationLog log) throws SystemException {
    log.setCreatedDate(new Date());
    return notificationLogPersistence.update(log);
}
```

## Customizing Service Implementation

### Writing/Modifying service.xml

#### Adding New Event Fields
```xml
<entity name="Event" table="event" local-service="true" cache-enabled="false">
    <!-- Existing columns -->
    <column name="priority" type="int"/>
    <column name="deliveryMode" type="String"/>
    
    <!-- New finder for priority-based queries -->
    <finder name="PriorityAndCompanyId" return-type="Collection">
        <finder-column name="priority"/>
        <finder-column name="companyId"/>
    </finder>
</entity>
```

#### Defining Custom Relationships
```xml
<entity name="CustomNotification" table="custom_notifications" local-service="true">
    <column name="customId" type="long" primary="true"/>
    <column name="eventName" type="String"/>
    <column name="companyId" type="long"/>
    
    <!-- Reference to Event entity -->
    <finder name="EventNameAndCompanyId" return-type="Collection">
        <finder-column name="eventName"/>
        <finder-column name="companyId"/>
    </finder>
</entity>
```

### Customizing *Impl.java Files

#### Extending EventImpl.java
```java
public class EventImpl extends EventBaseImpl {
    
    // Custom business logic
    public boolean isScheduled() {
        return getCustom1() != null && getCustom1().contains("SCHEDULE");
    }
    
    // Custom validation
    @Override
    public void setContents(String contents) {
        if (contents != null && contents.length() > 10000) {
            throw new IllegalArgumentException("Content too long");
        }
        super.setContents(contents);
    }
}
```

#### Customizing NotificationLocalServiceImpl.java
```java
@Component(property = "model.class.name=com.alepo.se.notification.model.Notification", 
           service = AopService.class)
public class NotificationLocalServiceImpl extends NotificationLocalServiceBaseImpl {
    
    public List<Event> getHighPriorityEvents(long companyId) throws SystemException {
        return eventPersistence.findByPriorityAndCompanyId(1, companyId);
    }
    
    @Override
    public Event addEvent(Event event) throws SystemException {
        // Custom business logic before saving
        event.setCreateDate(new Date());
        
        // Validation
        if (Validator.isNull(event.getEventname())) {
            throw new AlepoRollBackException("Event name is required");
        }
        
        return super.addEvent(event);
    }
}
```

## Pipeline Workflow Documentation

### Delegate Handler Implementation

The notification module integrates with the ASE pipeline framework through message bus integration rather than direct DelegateHandler usage. The workflow operates through:

1. **Message Bus Integration**: Events are published to ActiveMQ queues
2. **Parallel Processing**: Liferay message bus with parallel destination support
3. **Event Consumption**: Asynchronous processing via EventConsumer threads
4. **Rate Limiting**: Google Guava RateLimiter for throttling control

### Pipeline Components

#### Processor (Java Business Logic)
```java
@Component(service = Notification.class)
public class EmailNotificationProcessor extends Notification {
    
    @Override
    protected TriggerResponse process() throws TriggerProcessException {
        // Email-specific processing logic
        TriggerResponse response = new TriggerResponse();
        MailMessage mailMessage = new MailMessage();
        
        // Template processing
        String content = parseContents(event.getContents());
        String subject = parseContents(event.getSubject());
        
        // Email delivery
        MailServiceUtil.sendEmail(mailMessage);
        
        return response;
    }
}
```

#### Bean Shell (Script Processing)
```groovy
// Before script example (SEND_EMAIL_beforesc.txt)
if(!resultMap.containsKey("EMAIL_TO")) {
    resultMap.put("EMAIL_TO", "noreply@sts.com");
}
if(!resultMap.containsKey("CC") || resultMap.get("CC")==null) {
    resultMap.put("CC", resultMap.get("EMAIL_TO"));
}
```

#### Error Code (Condition Checking)
The notification framework uses response codes and status tracking:
- **Status Code 102**: Processing bypassed for specific conditions
- **Retry Logic**: Automatic retry for failed notifications with configurable attempts
- **TTL Management**: Time-to-live expiration for notification objects

#### Operation (Business Operations)
Message bus operations for notification processing:
```java
@Component(property = {"destination.name=" + NotificationAPIKeys.DESTINATION_PARALLEL}, 
           service = MessageListener.class)
public class LiferayMessageConsumer implements MessageListener {
    
    @Override
    public void receive(Message message) {
        TriggerNotificationRequest request = (TriggerNotificationRequest) message.getPayload();
        dispatcher.dispatchEvent(request);
    }
}
```

### Using Pipeline Workflow

#### Message Bus Integration
```java
// Publishing notification events
Message message = new Message();
message.setPayload(triggerNotificationRequest);
MessageBusUtil.sendMessage(NotificationAPIKeys.DESTINATION_PARALLEL, message);
```

#### Context Management
```java
// Data passing between processors
public abstract class Notification {
    protected Map<String, Object> resultMap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    
    protected String parseContents(String content) {
        List<String> variables = extractVariables(content);
        for (String var : variables) {
            if (resultMap.containsKey(var)) {
                String value = (String) resultMap.get(var);
                content = content.replace("[" + var + "]", value);
            }
        }
        return content;
    }
}
```

## Processor Classes

### Base Processor Structure

#### Abstract Notification Class
```java
@ProviderType
public abstract class Notification {
    protected TriggerRequest request;
    protected Event event;
    protected EventType eventType;
    protected Map<String, Object> resultMap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    
    protected abstract TriggerResponse process() throws TriggerProcessException;
    
    public TriggerResponse processEvent() throws TriggerProcessException {
        populateResultMap();
        
        // Execute before script
        Map<String, Object> events = (Map<String, Object>) execute("BEFORE", event.getBeforesc());
        
        // Process notification
        TriggerResponse response = process();
        
        // Execute after script
        execute("AFTER", event.getAftersc());
        
        return response;
    }
}
```

### Writing Custom Processors

#### Email Processor Pattern
```java
@Component(service = Notification.class)
public class EmailNotificationProcessor extends Notification {
    
    private InternetAddress emailFrom;
    private List<InternetAddress> addresses = new ArrayList<>();
    
    @Override
    public TriggerResponse process() throws TriggerProcessException {
        TriggerResponse response = new TriggerResponse();
        
        try {
            // Parse email addresses
            emailFrom = new InternetAddress(parseVariable(event.getSentfrom()));
            
            // Process content and subject
            String content = parseContents(event.getContents());
            String subject = parseContents(event.getSubject());
            
            // Handle attachments
            if (hasInlineAttachment(content)) {
                processInlineAttachments(content);
            }
            
            // Send email
            MailServiceUtil.sendEmail(mailMessage);
            
            response.setStatusCode(200);
            response.setStatusMessage("Email sent successfully");
            
        } catch (Exception e) {
            logger.error("Email processing failed", e);
            response.setStatusCode(500);
            response.setStatusMessage("Email delivery failed: " + e.getMessage());
        }
        
        return response;
    }
}
```

#### SMS Processor Pattern
```java
@Component(service = Notification.class)
public class SMSNotificationProcessor extends Notification {
    
    private SMSConnectionFactory factory = ProcessorObjectFactory.getSMSConnection();
    private final int splitSize = 200; // SMS message split size
    
    @Override
    protected TriggerResponse process() throws TriggerProcessException {
        TriggerResponse response = new TriggerResponse();
        
        try {
            String mobileNo = parseVariable(event.getSentfrom());
            String message = parseContents(event.getContents());
            
            // Handle message segmentation
            if (message.length() > splitSize) {
                sendSegmentedMessage(mobileNo, message);
            } else {
                sendSingleMessage(mobileNo, message);
            }
            
            response.setStatusCode(200);
            
        } catch (Exception e) {
            logger.error("SMS processing failed", e);
            response.setStatusCode(500);
        }
        
        return response;
    }
}
```

### Error Handling Patterns

#### Exception Management
```java
public TriggerResponse process() throws TriggerProcessException {
    TriggerResponse response = new TriggerResponse();
    
    try {
        // Processing logic
        
    } catch (InvalidDataEncoding e) {
        throw new TriggerProcessException("Data encoding error: " + e.getMessage());
    } catch (ResponseTimeoutException e) {
        response.setStatusCode(408);
        response.setStatusMessage("Request timeout");
    } catch (Exception e) {
        logger.error("Unexpected error in processor", e);
        response.setStatusCode(500);
        response.setStatusMessage("Internal processing error");
    }
    
    return response;
}
```

#### Context Usage Patterns
```java
// Input data extraction
protected void populateResultMap() {
    if (request.getDataItems() != null) {
        for (DataItem item : request.getDataItems()) {
            resultMap.put(item.getKey().toUpperCase(), item.getValue());
        }
    }
}

// Variable substitution
protected String parseContents(String content) {
    List<String> variables = extractVariables(content);
    for (String var : variables) {
        if (resultMap.containsKey(var)) {
            String value = (String) resultMap.get(var);
            content = content.replace("[" + var + "]", value != null ? value : "");
        }
    }
    return content;
}
```

## API Documentation

### Service Interfaces

#### NotificationLocalService
```java
public interface NotificationLocalService extends BaseLocalService, PersistedModelLocalService {
    
    // Standard CRUD operations are generated by Service Builder
    // Add custom methods in NotificationLocalServiceImpl
    
}
```

#### EventLocalService Methods
```java
// Event management
Event getEvent(String eventName, long companyId) throws PortalException;
List<Event> getEventsByCompanyId(long companyId);

// Custom business methods (added in EventLocalServiceImpl)
List<Event> getActiveEvents(long companyId);
Event createEventWithDefaults(String eventName, String eventType);
```

#### NotificationObjLocalService Usage
```java
// Notification lifecycle management
NotificationObj createNotificationObj(long notificationId);
NotificationObj updateNotificationObj(NotificationObj notification);
List<NotificationObj> getNotificationObjsByCompanyId(long companyId);

// Retry and status management
void incrementRetryCount(long notificationId);
void updateNotificationStatus(long notificationId, int status, String message);
```

### Usage Examples

#### Creating and Sending Notifications
```java
// Create event
Event event = EventLocalServiceUtil.createEvent(0L);
event.setEventname("USER_WELCOME");
event.setSubject("Welcome to [SystemName]");
event.setContents("Hello [firstName], welcome to our system!");
event.setSentfrom("noreply@company.com");
event.setCompanyId(companyId);
EventLocalServiceUtil.addEvent(event);

// Create notification object
NotificationObj notification = NotificationObjLocalServiceUtil.createNotificationObj(0L);
notification.setEventName("USER_WELCOME");
notification.setRetryCount(0);
notification.setTimetolive(3600000L); // 1 hour TTL
notification.setCompanyId(companyId);
NotificationObjLocalServiceUtil.addNotificationObj(notification);
```

#### Message Bus Integration
```java
// Send notification via message bus
TriggerNotificationRequest request = new TriggerNotificationRequest();
request.setEventName("USER_WELCOME");
request.setDataItems(Arrays.asList(
    new DataItem("firstName", "John"),
    new DataItem("SystemName", "ASE Platform")
));

Message message = new Message();
message.setPayload(request);
MessageBusUtil.sendMessage(NotificationAPIKeys.DESTINATION_PARALLEL, message);
```

#### Rate Limiting Configuration
```java
// Configure rate limiting in system properties
// THROTTLE.EMAIL=10.0  (10 emails per second)
// THROTTLE.SMS=5.0     (5 SMS per second)

// Usage in Dispatcher
private final Map<String, RateLimiter> rateLimiterMap = new HashMap<>();

// Initialize rate limiters
List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, -1);
for (EventType type : types) {
    double eventThrottle = GetterUtil.getDouble(
        PropertiesUtil.getInstance().getString("THROTTLE." + type.getTypename())
    );
    if (eventThrottle > 0) {
        rateLimiterMap.put(type.getTypename(), RateLimiter.create(eventThrottle));
    }
}
```

## Implementation Details

### Rate Limiting with Google Guava
```java
public final class Dispatcher {
    private final Map<String, RateLimiter> rateLimiterMap = new HashMap<>();
    
    private Dispatcher() {
        // Initialize throttling for event types
        List<EventType> types = EventTypeLocalServiceUtil.getEventTypes(0, -1);
        for (EventType type : types) {
            double eventThrottle = GetterUtil.getDouble(
                PropertiesUtil.getInstance().getString("THROTTLE." + type.getTypename())
            );
            if (eventThrottle != 0.0) {
                final RateLimiter rateLimiter = RateLimiter.create(eventThrottle);
                rateLimiterMap.put(type.getTypename(), rateLimiter);
            }
        }
    }
}
```

### Template Engine Implementation
```java
protected String parseContents(String content) {
    if (content == null) return "";
    
    List<String> variables = extractVariables(content);
    
    // Populate entity variables if userIndex is available
    if (resultMap.containsKey("userIndex")) {
        populateEntityVariablesInResultMap(variables);
    }
    
    // Replace variables with values
    for (String var : variables) {
        if (resultMap.containsKey(var)) {
            String value = (String) resultMap.get(var);
            content = content.replace("[" + var + "]", value != null ? value : "");
        }
    }
    
    return content;
}

protected List<String> extractVariables(String content) {
    List<String> variables = new ArrayList<>();
    Pattern pattern = Pattern.compile("\\[(.*?)\\]");
    Matcher matcher = pattern.matcher(content);
    while (matcher.find()) {
        variables.add(matcher.group(1));
    }
    return variables;
}
```

### ActiveMQ Integration
```java
public class EventConsumer extends Thread implements ExceptionListener {
    private final Map<String, List<MessageConsumer>> consumersMap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private final Map<String, List<Session>> sessionsMap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    
    public EventConsumer() {
        // Read broker properties
        subject = PropertiesUtil.getInstance().getString("activemq.queue.name");
        url = PropertiesUtil.getInstance().getString("activemq.url");
        durable = Boolean.parseBoolean(PropertiesUtil.getInstance().getString("activemq.durable"));
    }
    
    @Override
    public void run() {
        try {
            // Create ActiveMQ connection and session
            ActiveMQConnectionFactory connectionFactory = new ActiveMQConnectionFactory(url);
            connection = connectionFactory.createConnection();
            connection.start();
            
            // Setup message consumers for each event type
            setupConsumers();
            
        } catch (JMSException e) {
            logger.error("Failed to initialize ActiveMQ consumer", e);
        }
    }
}
```

### Entity Data Fetching
```java
private void fetchEntityData(Set<String> entities) {
    try {
        Class<?> userEntityClass = Class.forName(PropsUtil.get("alepo.application.user.entity"));
        String entityName = userEntityClass.getSimpleName();
        String userEntityPrimaryKey = "EMS".equalsIgnoreCase(PropsUtil.get("alepo.application.name")) 
            ? "userIndex" : "subscriberIndex";
        
        // Fetch primary entity data
        fetchEntityData(entities, entityName, userEntityPrimaryKey, PropsUtil.get("alepo.application.user.entity"));
        
        // Fetch related entities
        fetchEntityData(entities, "plan", "Subscriber.planIndex", "com.alepo.se.crm.pc.model.Plan");
        fetchEntityData(entities, "ServicesTransactions", "ServiceTransactionIndex", 
                       "com.alepo.se.crm.subscriber.model.ServicesTransactions");
        
    } catch (ClassNotFoundException e) {
        logger.debug("Failed to retrieve entity data: " + e.getMessage());
    }
}
```

## Dependencies

### Module-Specific Dependencies

#### Core Dependencies
```gradle
dependencies {
    compileOnly project(":modules:utils")
    compileOnly project(":modules:administrator:administrator-api")
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
}
```

#### Notification-Specific Libraries
```gradle
dependencies {
    // Email processing
    compile 'com.sun.mail:jakarta.mail:1.6.6'
    
    // SMS gateway integration
    compileInclude('org.jsmpp:jsmpp:2.3.11') {
        exclude group: 'org.slf4j', module: 'slf4j-api'
    }
    
    // Rate limiting
    compileInclude 'com.google.guava:guava:30.1.1-jre'
    
    // JSON processing
    compileInclude group: 'com.google.code.gson', name: 'gson', version: '2.8.5'
    
    // Message queue integration
    compileInclude('org.apache.activemq:activemq-core:5.7.0') {
        exclude group: 'org.slf4j', module: 'slf4j-api'
        exclude group: 'org.springframework'
    }
    
    // Script execution
    compileInclude group: "org.codehaus.groovy", name: "groovy", version: "2.4.21"
}
```

#### AspectJ Integration (Service Module)
```gradle
dependencies {
    ajc group: "org.aspectj", name: "aspectjtools", version: "1.9.5"
    compileInclude group: "org.aspectj", name: "aspectjrt", version: "1.9.5"
    compileInclude group: "org.aspectj", name: "aspectjweaver", version: "1.9.5"
}
```

### Inter-Module Dependencies
- **Administrator API**: Operations history, system configurations
- **Utils Module**: Common utilities and helper classes
- **CRM Modules**: Subscriber and service data integration (runtime)

### OSGi Service Dependencies
- **Liferay Portal Services**: User management, company services
- **Liferay Mail Services**: Email delivery infrastructure
- **Liferay Message Bus**: Asynchronous message processing

## Configuration

### Module Configuration

#### OSGi Bundle Configuration (bnd.bnd)
```properties
Bundle-Name: Alepo Notification API
Bundle-SymbolicName: com.alepo.se.notification.api
Bundle-Version: 1.0.0
Export-Package: com.alepo.se.notification.*
Import-Package: *
```

#### Service Builder Configuration
```xml
<service-builder dependency-injector="ds" package-path="com.alepo.se.notification">
    <namespace>notification</namespace>
    <!-- Entity definitions -->
</service-builder>
```

### System Properties Configuration

#### ActiveMQ Configuration
```properties
# Message queue settings
activemq.queue.name=notification.queue
activemq.url=tcp://localhost:61616
activemq.durable=true

# Rate limiting (events per second)
THROTTLE.EMAIL=10.0
THROTTLE.SMS=5.0
THROTTLE.PUSH=20.0
```

#### SMPP Configuration
```properties
# SMS gateway settings
smpp.msg.splitSize=200
smpp.connection.timeout=30000
smpp.enquire.link.timer=50000
```

#### Application Configuration
```properties
# Application type (ASE or EMS)
alepo.application.name=ASE
alepo.application.user.entity=com.alepo.se.crm.subscriber.model.Subscriber
```

### Liferay Configuration Files

#### Message Bus Destination Configuration
```java
@Component(
    property = {"destination.name=" + NotificationAPIKeys.DESTINATION_PARALLEL}, 
    service = MessageListener.class
)
public class LiferayMessageConsumer implements MessageListener {
    // Message processing implementation
}
```

#### OSGi Component Configuration
```java
@Component(
    property = "model.class.name=com.alepo.se.notification.model.Notification",
    service = AopService.class
)
public class NotificationLocalServiceImpl extends NotificationLocalServiceBaseImpl {
    // Service implementation
}
```

## Development & Deployment

### Build Commands

#### API Module Build and Deploy
```bash
cd ase/
./gradlew :modules:notification:notification-api:build
./gradlew :modules:notification:notification-api:deploy
```

#### Service Module Build and deploy
```bash
cd ase/
./gradlew :modules:notification:notification-service:buildService
./gradlew :modules:notification:notification-service:build
./gradlew :modules:notification:notification-service:deploy
```

### Quality Assurance

#### Code Quality Checks
```bash
# Run PMD analysis
./gradlew :modules:notification:pmdMain

# Run Checkstyle
./gradlew :modules:notification:checkstyleMain

# Run SonarQube analysis
./gradlew :modules:notification:sonarqube
```

#### Testing
```bash
# Run unit tests
./gradlew :modules:notification:test

# Generate test coverage report
./gradlew :modules:notification:jacocoTestReport
```

### Production Deployment

#### Distribution Creation
```bash
# Create production distribution with notification module
./gradlew distBundleTar -Pliferay.workspace.environment=prod -Pdbvendor=MySQL
```

#### Deployment Verification
1. **Service Registration**: Verify OSGi services are registered in Gogo shell
2. **Message Bus**: Check Liferay message bus destination registration
3. **ActiveMQ Connection**: Verify message queue connectivity
4. **Database Tables**: Confirm all notification tables are created
5. **Configuration**: Validate system properties and SMPP settings

### Development Best Practices

#### Service Development
1. **Always run buildService** after modifying service.xml
2. **Implement custom business logic** in *LocalServiceImpl classes
3. **Use proper exception handling** with AlepoCustomException and AlepoRollBackException
4. **Follow multi-tenant patterns** with companyId in all queries
5. **Test thoroughly** with different notification types and failure scenarios

#### Processor Development
1. **Extend Notification base class** for all custom processors
2. **Implement proper error handling** in process() method
3. **Use OSGi @Component annotation** for service registration
4. **Handle rate limiting** appropriately for high-volume scenarios
5. **Test with realistic message volumes** and ActiveMQ load

---

*For detailed API documentation, refer to the JavaDoc files located in the `/docs/javadoc` directory.*