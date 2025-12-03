# Configuration Management Web Module

![Liferay 7.4](https://img.shields.io/badge/Liferay-7.4-blue.svg)
![Java 11](https://img.shields.io/badge/Java-11-orange.svg)

**Module Type:** Web Layer

## Module Overview

The Configuration Management Web module provides a comprehensive web-based interface for centralized configuration management across distributed nodes in the Alepo Service Enabler (ASE) architecture. This module serves as the frontend component that enables administrators to manage configurations, monitor logs, execute operations, and maintain system integrity through an intuitive tree-based navigation interface.

The module integrates seamlessly with the config-management service module to provide real-time configuration management capabilities, SVN version control operations, and remote node administration through JMX connectivity. It solves the problem of managing complex distributed deployments by providing a unified web interface for configuration updates, log monitoring, and operational control across multiple server nodes.

## Module Features

- **Hierarchical Node Tree Navigation**: Interactive tree view displaying node types, individual nodes, configuration files, and log paths
- **Real-time Configuration Editor**: Code editor with syntax highlighting for configuration file editing
- **Multi-Node Operations**: Execute operations across multiple nodes simultaneously or individually  
- **Log File Monitoring**: View and search log files from remote nodes with pagination support
- **License Management**: Upload and deploy license files across selected nodes
- **SVN Integration Interface**: View configuration change history and version details
- **Trace Configuration Management**: Enable/disable tracing for specific subscribers with IMSI, MSISDN support
- **Role-Based Access Control**: Field-level permissions based on user roles
- **AJAX-Driven Interface**: Responsive web interface with asynchronous operations
- **Multi-Tenancy Support**: Complete isolation between different companies/tenants

## Architecture & Components

### Module Structure
```
config-management-web/
├── src/main/java/                      # Java portlet classes
│   └── com/alepo/se/config/management/web/portlet/
│       └── ConfManagementPortlet.java  # Main portlet implementation
├── src/main/webapp/                    # Web resources
│   ├── WEB-INF/                       # Portlet configuration
│   ├── css/                           # Stylesheets
│   ├── js/                            # JavaScript libraries
│   ├── images/                        # UI icons and graphics
│   ├── nodetypes/                     # JSP view templates
│   └── init.jsp                       # Common initialization
└── docs/javadoc/                      # Generated documentation
```

### Key Components

#### ConfManagementPortlet
The main portlet class extending GenericCRUDPortlet:
```java
public class ConfManagementPortlet extends GenericCRUDPortlet {
    @Override
    public void processAction(ActionRequest actionRequest, ActionResponse actionResponse) 
        throws IOException, PortletException {
        String strutsAction = ParamUtil.getString(actionRequest, StringPoolExt.STRUTS_ACTION);
        if (strutsAction.equalsIgnoreCase("/ase/nodetypes_action")) {
            super.processAction(actionRequest, actionResponse);
        } else {
            oldProcessAction(actionRequest, actionResponse);
        }
    }
}
```

#### Tree-Based Navigation System
Hierarchical display of configuration elements:
```jsp
<ul class="filetree" id="tree">
    <li><span class="cmshome"><a href="#" onclick="return loadContents('<%=cmHome%>')">Home</a></span>
        <ul>
            <% for(ConfNodeType type:types) { %>
                <li><span class="nodetype">
                    <a href="#" onclick="return loadContents('<%=pageUrl%>')"><%=type.getTypeName() %></a>
                </span>
            <% } %>
        </ul>
    </li>
</ul>
```

## Frontend Components

### JSP View Templates

#### Main Navigation Interface (`view.jsp`)
- Primary entry point with tree navigation panel and content area
- Responsive two-column layout with resizable panels
- Dynamic content loading via AJAX calls

#### Tree Navigation (`treepane.jsp`)
- Hierarchical tree structure showing node types, nodes, configuration files, and logs
- Interactive expansion/collapse functionality with cookie persistence
- Dynamic URL generation for content loading

#### Configuration Editor (`showconfig.jsp`)
- CodeMirror-based syntax highlighting editor for configuration files
- Version control integration with SVN change tracking
- Support for both cluster-wide and node-specific updates

#### Operations Management (`operations.jsp`)
- DataTable-based listing of available operations
- Modal popup forms for operation creation and editing
- Support for both shell script and Java-based operations

#### Log Viewing Interface (`showlogfolder.jsp`)
- Paginated log file browser with search capabilities
- Real-time log content viewing with configurable page sizes
- File size information and direct download links

### JavaScript Components

#### Custom JavaScript Library (`custom.js`)
Core functionality for AJAX operations and UI interactions:
- Form submission handling with validation
- Modal popup management
- Tree view state persistence
- Status message display

#### Tree View Integration (`jquery.treeview.js`)
Enhanced tree navigation with:
- Animated expand/collapse effects
- Cookie-based state persistence
- Search and filter capabilities
- Custom styling support

#### Code Editor Integration (`codemirror.js`)
Advanced code editing features:
- Syntax highlighting for multiple languages (properties, shell scripts, Java)
- Line numbering and bracket matching
- Search and replace functionality
- Undo/redo operations

### CSS Styling and Theming

#### Main Stylesheet (`custom.css`)
- Responsive layout definitions
- Tree view styling with custom icons
- Form element standardization
- Loading indicator animations

#### Component-Specific Styling
```css
.conficon {
    float: left;
    margin: 5px;
    width: 118px;
    text-align: center;
    border: 1px solid #c1c3c5;
    height: 120px;
    border-radius: 5px;
}

.resize {
    overflow: auto;
    min-height: 300px;
}
```

## Portlet Configuration

### Portlet Descriptor (`portlet.xml`)
```xml
<portlet>
    <portlet-name>nodetypes</portlet-name>
    <display-name>nodetypes</display-name>
    <portlet-class>com.alepo.se.config.management.web.portlet.ConfManagementPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/nodetypes/view.jsp</value>
    </init-param>
    <portlet-info>
        <title>Configuration Management Console</title>
        <short-title>Configuration Management Console</short-title>
    </portlet-info>
</portlet>
```

### Liferay Portlet Configuration (`liferay-portlet.xml`)
```xml
<portlet>
    <portlet-name>nodetypes</portlet-name>
    <configuration-action-class>com.alepo.se.administrator.rba.config.RBAConfigurationAction</configuration-action-class>
    <instanceable>false</instanceable>
    <requires-namespaced-parameters>false</requires-namespaced-parameters>
    <css-class-wrapper>nodetypes aleposewrapper</css-class-wrapper>
</portlet>
```

### Display Category (`liferay-display.xml`)
```xml
<display>
    <category name="Central Configuration">
        <portlet id="nodetypes"/>
    </category>
</display>
```

## API Documentation

### Action Request Handlers

#### Configuration File Operations
```java
private JSONObject saveConfigurationFile(ActionRequest req) throws Exception {
    Map<String, String> respMap = CMProcessingFactory.getInstance().saveConfigurationFile(req);
    String global = GetterUtil.getInteger(req.getParameter("global")) == 1 ? "Cluster" : "Node";
    long confPathId = GetterUtil.getLong(req.getParameter("recId"));
}
```

#### Operation Execution
```java
private JSONObject executeOperation(ActionRequest req) throws Exception {
    long nodeId = GetterUtil.getLong(req.getParameter("nodeid"));
    String operation = req.getParameter("operationId");
    ConfOperations confOperation = ConfOperationsLocalServiceUtil.getConfOperations(operationId);
    ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);
    Map<String, String> respMap = CMProcessingFactory.getInstance().executeOperation(node, confOperation, synchOps);
}
```

#### Log File Reading
```java
private JSONObject readLogs(ActionRequest req) throws Exception {
    ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(req.getParameter("nodeId")));
    LogPath path = LogPathLocalServiceUtil.getLogPath(GetterUtil.getLong(req.getParameter("recId")));
    String filePath = GetterUtil.getString(req.getParameter("filePath"));
    Map<String, String> logs = factory.readLogs(node, path, filePath, pageno);
}
```

### AJAX Endpoints

#### Command Processing (`processAction`)
Handles various configuration management commands:
- `showlogs` - Display log file contents
- `showconfig` - Load configuration file for editing
- `saveconfig` - Save configuration file changes
- `executeOperation` - Run operations on nodes
- `createoperation` - Create new operation definitions
- `enabletrace`/`disabletrace` - Manage trace configurations

#### Resource Serving (`serveResource`)
Provides data for DataTable components:
- `showlogfolder` - List log files in directory
- `showTracelogs` - Display trace log files

## Implementation Details

### Portlet Lifecycle Management

The portlet follows Liferay's MVCPortlet pattern with custom action handling:
```java
@Override
public void processAction(ActionRequest actionRequest, ActionResponse actionResponse) 
    throws IOException, PortletException {
    String strutsAction = ParamUtil.getString(actionRequest, StringPoolExt.STRUTS_ACTION);
    String cmd = ParamUtil.getString(actionRequest, StringPoolExt.CMD, StringPool.BLANK);
    
    if (cmd.equalsIgnoreCase("showlogs")) {
        obj = readLogs(actionRequest);
    } else if (cmd.equalsIgnoreCase("showconfig")) {
        obj = readConfig(actionRequest);
    }
    // Additional command processing...
}
```

### Service Integration Patterns

The web module integrates with service modules through LocalServiceUtil patterns:
```java
// Node management
ConfNode node = ConfNodeLocalServiceUtil.getConfNode(nodeId);
List<ConfNodeType> types = ConfNodeTypeLocalServiceUtil.getConfNodeTypes(0, count);

// Configuration management
ConfFilePath record = ConfFilePathLocalServiceUtil.getConfFilePath(recId);
Configurations config = ConfigurationsLocalServiceUtil.createConfigurations(configId);

// Factory pattern for complex operations
CMProcessingFactory factory = CMProcessingFactory.getInstance();
Map<String, String> result = factory.readConfigFile(node, path);
```

### Error Handling and Response Management

Consistent JSON response format for AJAX operations:
```java
JSONObject obj = JSONFactoryUtil.createJSONObject();
try {
    // Business logic
    obj.put("statusCode", "0");
    obj.put("statusText", "Operation completed successfully");
} catch (Exception ex) {
    _log.error(ex.getMessage(), ex);
    obj.put("statusCode", 99999);
    obj.put("statusText", ex.getMessage());
}
```

## User Interface & Workflows

### Primary User Workflows

#### Configuration File Management
1. Navigate tree structure to select configuration file
2. Load file content in code editor with syntax highlighting
3. Make changes using advanced editor features
4. Save changes with mandatory change description
5. View change history through SVN integration

#### Log Monitoring
1. Select node and log path from tree navigation
2. Browse log files with pagination support
3. Search log content using built-in filters
4. View file details including size and modification time

#### Operation Execution
1. Select target node(s) from tree structure
2. Choose operation from available list
3. Configure operation parameters if required
4. Execute synchronously or asynchronously
5. Monitor operation status and results

#### License Management
1. Upload license file content through web interface
2. Select target nodes for license deployment
3. Monitor deployment progress across nodes
4. Verify successful license installation

### Interface Components

#### Tree Navigation Panel
- Expandable/collapsible node hierarchy
- Custom icons for different node types
- Context-sensitive menus for different operations
- Cookie-based state persistence across sessions

#### Content Display Area
- Dynamic content loading without page refresh
- Loading indicators during AJAX operations
- Responsive layout adapting to content type
- Error message display with user-friendly formatting

#### Modal Dialogs
- Operation creation and editing forms
- License upload interface
- SVN change history viewer
- Confirmation dialogs for destructive operations

## Usage Examples

### Basic Configuration File Editing
```javascript
// Load configuration file
function loadConfig(fileId, nodeId, global) {
    var url = '<%=actionURL%>';
    jQuery.post(url, {
        CMD: 'showconfig',
        recId: fileId,
        nodeId: nodeId,
        global: global
    }, function(data) {
        editor.setValue(data.contents);
    });
}

// Save configuration changes
function saveConfig() {
    var content = editor.getValue();
    var comments = jQuery('#comments').val();
    
    jQuery.post('<%=actionURL2%>', {
        CMD: 'saveconfig',
        configFile: content,
        comments: comments
    }, function(response) {
        showStatusMessage(response.statusText);
    });
}
```

### DataTable Integration
```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTableNodeList"
    datatableColumns="checkBox,table.ConfOperations.recId,table.ConfOperations.operationName"
    sAjaxSource="<%=resourceURL.toString() %>"
    queryId="ConfOperations.list"
    languageKeyPrefix="NODETYPES_MANAGE_OPERATIONS"
    entityClass="<%=ConfOperations.class.getName() %>"
    addVisible="true"
    deleteVisible="true"
    addUpdateWithPopup="true">
    
    <fnrender columnIndex="2">
        return editURL(row);
    </fnrender>
</alepo-datatable:datatable>
```

### Tree View Initialization
```javascript
jQuery(function($) {
    $("#tree").treeview({
        animated: "fast",
        control: "#sidetreecontrol",
        prerendered: false,
        collapsed: true,
        persist: "cookie"
    });
});
```

## Dependencies

### Module-specific Dependencies
- **config-management-api**: Configuration management service interfaces
- **administrator-api**: Base portlet classes and utilities
- **liferay-extension-api**: Extended Liferay functionality and taglibs
- **commons-lang (2.6)**: String and object utilities
- **commons-io (2.8.0)**: File I/O operations
- **jradius-core (1.1.5)**: RADIUS protocol support for authentication

### Frontend Dependencies
- **jQuery**: Core JavaScript functionality
- **jQuery UI**: User interface components and interactions
- **jQuery TreeView**: Tree navigation widget
- **CodeMirror**: Code editor with syntax highlighting
- **DataTables**: Advanced table functionality (via Alepo taglib)

### Liferay Framework Dependencies
- **Liferay Portal API**: Core portal functionality
- **Liferay Portlet API**: Portlet lifecycle and request handling
- **Liferay Theme API**: Theme and UI utilities
- **OSGi Framework**: Component lifecycle management

## Configuration

### Module-Specific Configuration
The module uses role-based access control configured through the administrator module:
```java
// Field permissions are managed through:
// - PortletFieldsTable
// - PortletFieldsPermission
// Permission levels: E (Editable), R (Read-only), H (Hidden)
```

### JavaScript Configuration
Global variables and settings:
```javascript
var timerArray = new Array();
var timerArrayIndex = 0;
var currentPage = 1;
var editor; // CodeMirror instance
```

### CSS Customization
Key styling variables:
```css
/* Tree view customization */
.filetree { background: white; }
.treeselected { background: #f3212126; color: #FFF; }

/* Layout configuration */
.resize { overflow: auto; min-height: 300px; }
.left { border-right: 1px solid #c1c3c5; }
```

## Development & Deployment

### Build Commands
```bash
# Navigate to project root
cd ase/

# Build and deploy the web module
./gradlew :modules:config-management-web:build
./gradlew :modules:config-management-web:deploy
```

### Development Workflow
1. Modify JSP templates or portlet classes
2. Build module using Gradle
3. Deploy to Liferay for testing
4. Verify functionality in browser
5. Check browser console for JavaScript errors
6. Review server logs for backend issues

### Asset Management
The module includes various static resources:
- CSS files are automatically processed by Liferay's CSS builder
- JavaScript files are versioned to prevent caching issues
- Images are optimized for web display
- Font resources support multiple character sets

### Deployment Structure
```
$LIFERAY_HOME/osgi/modules/
└── com.alepo.se.config.management.web-1.0.0.jar
    ├── META-INF/
    ├── com/alepo/se/config/management/web/portlet/
    ├── content/                # Language resources
    ├── css/                   # Stylesheets
    ├── js/                    # JavaScript libraries
    ├── images/                # UI graphics
    └── WEB-INF/              # Portlet configuration
```

### Integration Testing
To verify the module is working correctly:
1. Access the Configuration Management Console portlet
2. Verify tree navigation loads properly
3. Test configuration file editing functionality
4. Confirm log viewing capabilities
5. Validate operation execution features
6. Check role-based access control behavior