# Notification Web Module

![Java](https://img.shields.io/badge/Java-11-orange) ![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue) ![Module Type](https://img.shields.io/badge/Module%20Type-Web%20Layer-green)

## Module Overview

The Notification Web Module is a comprehensive web interface component within the Alepo Service Enabler (ASE) that provides administrative portlets for managing notification services, event scheduling, email configurations, and ActiveMQ consumer monitoring. This module serves as the frontend layer for notification management functionality, offering multiple specialized portlets that enable administrators to configure, monitor, and manage various aspects of the notification system.

As a web module in the ASE architecture, it integrates with the notification service layer and provides role-based access control, responsive UI components, and administrative tools for notification workflows.

## Module Features

- **Event Scheduling Management**: Complete CRUD operations for scheduled events with cron expression builder
- **Email Rule Configuration**: Dynamic email rule creation with SQL query builder integration
- **SMPP Configuration Management**: SMS gateway configuration interface
- **ActiveMQ Consumer Monitoring**: Real-time consumer status monitoring and initialization controls
- **Notification Logs Viewer**: Centralized notification logs management interface
- **Template Variable Management**: Dynamic template variables for notification customization
- **Event Type Administration**: Event type categorization and management
- **Cron Expression Builder**: Visual cron expression creation with validation and preview
- **Email Configuration Updates**: System-wide email server configuration management
- **Event Import Functionality**: Bulk event import capabilities
- **Role-Based Access Control**: Field-level permissions based on user roles
- **AJAX-Powered Interfaces**: Responsive data tables with real-time updates

## Architecture & Components

### Module-Level Architecture

The notification-web module follows Liferay's portlet-based architecture with the following key components:

```
notification-web/
├── src/main/java/com/alepo/se/notification/web/portlet/
│   ├── ScheduledEventPortlet.java      # Event scheduling management
│   ├── EmailDataUpdatePortlet.java     # Email configuration updates
│   ├── ConsumerInitializePortlet.java  # ActiveMQ consumer management
│   └── CronBuilderPortlet.java         # Cron expression builder
├── src/main/webapp/
│   ├── scheduler/                      # Event scheduling UI
│   ├── emailrule/                      # Email rule configuration UI
│   ├── cronbuilder/                    # Cron builder interface
│   ├── consumerinfo/                   # Consumer monitoring UI
│   ├── notificationlogs/              # Logs viewer
│   ├── emailupdate/                    # Email config UI
│   ├── events/                         # Event management
│   ├── eventtype/                      # Event type management
│   ├── templatevar/                    # Template variables
│   └── smppconf/                       # SMPP configuration
└── WEB-INF/
    ├── portlet.xml                     # Portlet definitions
    ├── liferay-portlet.xml            # Liferay-specific config
    └── liferay-display.xml            # Display categorization
```

### Web Layer Components

1. **Portlet Classes**: Extend GenericPortlet for standardized request processing
2. **JSP Views**: Role-based UI components with data tables and forms
3. **AJAX Processors**: Server-side request handlers for dynamic operations
4. **JavaScript Components**: Client-side validation and UI interactions
5. **CSS Styling**: Module-specific styling and responsive design

### MVC Patterns

The module implements Liferay's MVC pattern:
- **Model**: Integrates with notification-api entities
- **View**: JSP-based user interfaces with role-based access
- **Controller**: Portlet action methods handle user interactions

## Frontend Components

### JSP Architecture

The module uses a hierarchical JSP structure:

- **init.jsp**: Central imports and configuration
- **View JSPs**: Main portlet interfaces (e.g., scheduler_view.jsp)
- **Form JSPs**: Input forms with validation (e.g., scheduler_form.jsp)
- **List JSPs**: Data table presentations (e.g., scheduler_list.jsp)
- **Modal JSPs**: Popup interfaces (e.g., scheduler_help.jsp)

### Key JSP Components

#### Event Scheduler Interface (`/scheduler/`)
```jsp
<form id="scheduler-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
    <select name="<portlet:namespace/>eventName" class="required">
        <option value="">-- Select --</option>
        <% for(Object eventObj :eventNames){ %>
            <option value="<%=event.getEventname()%>"><%=event.getEventname()%></option>
        <% } %>
    </select>
    <input type="text" name="<portlet:namespace/>cronText" class="required">
</form>
```

#### Cron Builder Interface (`/cronbuilder/`)
- Tabbed interface for different scheduling patterns (Minutes, Hourly, Daily, Weekly, Monthly, Yearly)
- Visual form builders for each time pattern
- Real-time cron expression generation and validation

#### Email Rule Configuration (`/emailrule/`)
- Advanced query builder integration
- Template-based SQL query management
- Email event configuration with delivery reporting

### JavaScript Components

#### Custom jQuery Extensions
```javascript
$.fn.extend({
  insertAtCaret: function(myValue){
    // Custom caret insertion functionality for text areas
  }
});
```

#### AJAX Form Handling
```javascript
makeAjaxSubmit('scheduler-fm',true,true);
function onSuccessExecute(data){		
    oTableScheduler.draw(true);
}
```

#### Modal Popup Management
```javascript
function viewBuildPopup(){
    modalPopup("<liferay-ui:message key='Build_Cron_Expression'/>", url, 850, 700, 'cronDialog');
}
```

### UI Components

- **Data Tables**: Interactive tables with search, sort, and pagination
- **Form Validation**: Client-side validation with jQuery Validator
- **Modal Dialogs**: Popup forms and information displays
- **Tab Interfaces**: Organized content sections
- **Date/Time Pickers**: Specialized input controls
- **Rich Text Editors**: TinyMCE integration for template editing

## Portlet Configuration

### Standard Portlet Definitions

Each portlet is configured in `portlet.xml` with:

```xml
<portlet>
    <portlet-name>SchedulerView</portlet-name>
    <display-name>SchedulerView</display-name>
    <portlet-class>com.alepo.se.notification.web.portlet.ScheduledEventPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/scheduler/scheduler_view.jsp</value>
    </init-param>
    <security-role-ref>
        <role-name>administrator</role-name>
    </security-role-ref>
</portlet>
```

### Liferay-Specific Configuration

In `liferay-portlet.xml`:

```xml
<portlet>
    <portlet-name>SchedulerView</portlet-name>
    <configuration-action-class>com.alepo.se.administrator.rba.config.RBAConfigurationAction</configuration-action-class>
    <instanceable>false</instanceable>
    <requires-namespaced-parameters>false</requires-namespaced-parameters>
    <header-portal-css>/css/main.css</header-portal-css>
</portlet>
```

### Display Categories

All portlets are grouped under the "Notifications" category:

```xml
<display>
    <category name="Notifications">
        <portlet id="SchedulerView"/>
        <portlet id="EmailUpdate"/>
        <portlet id="ConsumerInfo"/>
        <portlet id="CronBuilder"/>
    </category>
</display>
```

## API Documentation

### Portlet Action Methods

#### ScheduledEventPortlet

```java
public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
```

**Available Commands:**
- `AddUpdateJob`: Create or update scheduled events
- `RemoveScheduleEvent`: Delete scheduled events
- `PauseEvent`: Pause running events
- `ResumeEvent`: Resume paused events
- `ExecuteNow`: Trigger immediate execution
- `build`: Validate cron expressions

**Example Usage:**
```javascript
// Schedule a new event
$.ajax({
    url: actionURL,
    data: {
        CMD: "AddUpdateJob",
        eventName: "DailyReport",
        cronText: "0 0 9 * * ?",
        startDate: "2024-01-01 09:00:00",
        endDate: "2024-12-31 09:00:00"
    }
});
```

#### EmailDataUpdatePortlet

```java
public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
```

**Available Commands:**
- `updateEmail`: Update global email configuration

**Configuration Parameters:**
- SMTP/POP3 server settings
- Authentication credentials
- Security protocols (SSL/TLS)

#### ConsumerInitializePortlet

```java
public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
```

**Available Commands:**
- `initializeConsumer`: Reinitialize specific ActiveMQ consumer
- `reinitializeAll`: Reinitialize all consumers

**Response Codes:**
- `0`: Success
- `1`: Initialization disabled by configuration
- `2`: Failed to reinitialize
- `4`: Not connected to ActiveMQ

### AJAX Endpoints

#### Resource Serving

```java
@Override
public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws PortletException, IOException
```

The `ScheduledEventPortlet` provides AJAX endpoints through its `serveResource` method, processing requests via `SchedulerAjaxProcessor`.

## Implementation Details

### Event Scheduling Workflow

1. **Event Creation**: Users select events, configure cron expressions, and set date ranges
2. **Validation**: Both client-side and server-side validation of inputs
3. **Scheduling**: Integration with NotificationSchedulerFactory for job scheduling
4. **Monitoring**: Real-time status updates and execution history
5. **Audit Trail**: Comprehensive logging of all scheduling operations

### Cron Expression Builder

The cron builder provides a visual interface for creating complex scheduling patterns:

```javascript
function generateCronExpression($currentTab) {
    var type = $currentTab.attr('title');
    switch(type){
        case 'daily':
            return "0 " + minute + " " + hour + " 1/" + days + " * ? *";
        case 'weekly':
            return "0 " + minute + " " + hour + " ? * " + selectedDays + " *";
    }
}
```

### Email Rule Processing

Email rules are processed through a pipeline workflow:

1. **SQL Query Execution**: Dynamic query generation based on templates
2. **Data Processing**: Result set processing for email content
3. **Event Triggering**: Integration with notification events
4. **Delivery Tracking**: Comprehensive delivery reporting

### Role-Based Access Control

The module implements field-level permissions through the RBA (Role-Based Access) framework:

```jsp
<%@ include file="init_RoleBasedAccess.jsp" %>
<input type="text" name="fieldName" <%=getDisabled("fieldName")%> <%=getDisplay("fieldName")%> />
```

### ActiveMQ Consumer Management

Real-time monitoring and control of ActiveMQ consumers:

```java
int reInitializeConsumer = NotificationMain.getInstance().reinitializeConsumer(consumerId);
if (reInitializeConsumer == 0) {
    return new ActionResponseClass(0, "Request has been processed successfully.");
}
```

## User Interface & Workflows

### Event Scheduling Workflow

1. **Event Selection**: Choose from available notification events
2. **Schedule Configuration**: Use cron builder or enter manual expressions
3. **Date Range Setting**: Define start and end dates
4. **Validation**: Real-time validation with preview of execution dates
5. **Submission**: Save and activate the scheduled event
6. **Monitoring**: Track execution status and history

### Email Rule Configuration Workflow

1. **Rule Definition**: Name and categorize the email rule
2. **Event Association**: Link to email and SMS events
3. **Query Building**: Use advanced query builder or manual SQL
4. **Schedule Setup**: Configure execution timing
5. **Delivery Options**: Set reporting and success tracking
6. **Activation**: Enable/disable rule execution

### Consumer Monitoring Workflow

1. **Status Overview**: View all ActiveMQ consumer statuses
2. **Individual Control**: Initialize specific consumers
3. **Bulk Operations**: Reinitialize all consumers
4. **Real-time Updates**: Monitor connection status and performance

## Usage Examples

### Creating a Scheduled Event

```javascript
// Form submission for new scheduled event
$('#scheduler-fm').submit(function(e) {
    e.preventDefault();
    
    if (validateDate('scheduler-fm')) {
        $.ajax({
            url: $(this).attr('action'),
            type: 'POST',
            data: $(this).serialize(),
            success: function(response) {
                if (response.statusCode === 0) {
                    oTableScheduler.draw(true);
                    showSuccessMessage('Event scheduled successfully');
                }
            }
        });
    }
});
```

### Building Cron Expressions

```javascript
// Generate daily cron expression
function generateDailyCron() {
    var hour = $('[name=dailystarttimehour]').val();
    var minute = $('[name=dailystarttimeminute]').val();
    var days = $('[name=perdaily]').val();
    
    return "0 " + minute + " " + hour + " 1/" + days + " * ? *";
}
```

### Email Configuration Update

```java
// Update email server settings
preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_SMTP_HOST, smtpHost);
preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_SMTP_PORT, String.valueOf(smtpPort));
preferences.setValue(PropsKeys.MAIL_SESSION_MAIL_SMTP_USER, smtpUser);
preferences.store();
MailServiceUtil.clearSession();
```

## Dependencies

### Module-Specific Dependencies

- **notification-api**: Notification service interfaces and models
- **administrator-api**: Administrative service interfaces
- **administrator-web**: Shared administrative components
- **config-management-api**: Configuration management services

### External Dependencies

- **Liferay Portal API**: Core portal functionality
- **jQuery**: Client-side scripting and AJAX
- **TinyMCE**: Rich text editing capabilities
- **Quartz Scheduler**: Job scheduling functionality
- **Commons Lang**: Utility functions
- **JSON Processing**: Data serialization

### Frontend Dependencies

- **Bootstrap CSS**: Responsive grid and components
- **Font Awesome**: Icon library
- **jQuery UI**: User interface components
- **jQuery Validator**: Form validation

## Configuration

### Portlet Configuration

Each portlet supports the following configuration options:

- **Role-based field permissions**: Control field visibility and editability
- **Template paths**: Customize JSP template locations
- **Configuration templates**: Override default configuration interfaces

### CSS Customization

```scss
.notification-web {
    .caption {
        color: blue;
        font-weight: bold;
    }
}
```

### JavaScript Configuration

```javascript
// AJAX form configuration
makeAjaxSubmit('formId', isCreate, showSuccessMessage);

// Modal popup configuration
modalPopup('Title', 'url', width, height, 'dialogId');
```

## Development & Deployment

### Module Build Process

```bash
# Build the notification-web module
cd ase/
./gradlew :modules:notification-web:build

# Deploy to Liferay
./gradlew :modules:notification-web:deploy
```

### Development Workflow

1. **Frontend Development**: Modify JSP files and JavaScript components
2. **Portlet Enhancement**: Update Java portlet classes for new functionality
3. **Testing**: Validate UI components and backend integration
4. **Role Configuration**: Set up field permissions in the database
5. **Deployment**: Deploy to development/testing environments

### CSS Asset Compilation

The module uses SCSS compilation:

```gradle
apply plugin: "com.liferay.css.builder"
dependencies {
    cssBuilder group: "com.liferay", name: "com.liferay.css.builder", version: "3.0.2"
}
```

### Bundle Configuration

```properties
Bundle-Name: Alepo Notification Web
Bundle-SymbolicName: com.alepo.se.notification.web
Bundle-Version: 12.3.3
Web-ContextPath: /notification
```

The notification-web module provides a comprehensive administrative interface for notification management within the Alepo Service Enabler, offering role-based access control, real-time monitoring, and intuitive workflow management for notification services.