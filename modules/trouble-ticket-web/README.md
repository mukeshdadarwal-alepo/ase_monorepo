# Trouble Ticket Web Module

![Java](https://img.shields.io/badge/Java-11-blue) ![Liferay](https://img.shields.io/badge/Liferay-7.4.2-green) ![Module Type](https://img.shields.io/badge/Module-Web%20Layer-orange)

A comprehensive Liferay portlet module that provides web interface functionality for trouble ticket management within the Alepo Service Enabler (ASE) CRM system.

## Module Overview

The Trouble Ticket Web module is the frontend layer of the ASE trouble ticket management system, providing a rich user interface for creating, managing, and tracking customer support tickets. This module offers seven distinct portlets that collectively deliver a complete trouble ticketing solution with advanced features like categorization, escalation rules, standard replies, and comprehensive reporting.

The module integrates seamlessly with the ASE ecosystem, connecting to subscriber management, billing, inventory, and notification systems to provide a unified customer support experience. It supports multi-tenant operations with role-based access control and department-specific workflows.

## Module Features

### Core Functionality
- **Complete Ticket Lifecycle Management** - Create, update, resolve, and close trouble tickets
- **Advanced Search & Filtering** - Multi-criteria search with date ranges and status filtering
- **File Attachment Support** - Upload and manage attachments with size and type restrictions
- **Ticket Categorization** - Hierarchical category and subcategory organization
- **Real-time Locking** - Prevents concurrent edits with configurable timeout
- **Audit Trail** - Complete history tracking for all ticket operations
- **Bulk Operations** - Mass update capabilities for multiple tickets

### User Interface Features
- **Responsive Design** - Mobile-friendly interface with Bootstrap components
- **Modal Popups** - Context-aware dialogs for user/affiliate selection
- **Accordion Layouts** - Organized sections for complex forms
- **DataTable Integration** - Server-side processing with sorting and pagination
- **Dynamic Form Behavior** - Cascading dropdowns and conditional field visibility
- **AJAX Interactions** - Real-time updates without page refresh

### Administrative Features
- **Standard Reply Templates** - Predefined responses with department assignments
- **Escalation Rules** - SLA-based automatic escalation configuration
- **Category Management** - Hierarchical organization with dependency validation
- **Summary Dashboard** - Ticket statistics and performance metrics
- **Released Ticket Reports** - Comprehensive reporting functionality
- **Role-Based Field Control** - Granular permissions for form fields

### Integration Capabilities
- **Customer 360 Integration** - Links to complete customer profiles
- **Affiliate Management** - Support for partner/reseller workflows
- **Inventory Integration** - Display customer equipment and services
- **Notification System** - Automated alerts and communications
- **Billing Integration** - Access to customer billing information

## Architecture & Components

### Module Structure
```
trouble-ticket-web/
├── src/main/java/com/alepo/se/crm/tt/utils/portlet/
│   ├── TroubleTicketAction.java           # Main ticket management
│   ├── TroubleTicketUtilsAction.java      # Base utilities & AJAX
│   ├── StandardReplyAction.java           # Standard reply templates
│   ├── TicketCategoryAction.java          # Category management
│   └── TicketSubcategoryAction.java       # Subcategory management
├── src/main/webapp/
│   ├── css/                               # Styling and themes
│   ├── js/                                # JavaScript utilities
│   └── troubleticket/                     # Main UI templates
└── src/main/resources/content/            # Internationalization
```

### Class Hierarchy
```
GenericCRUDPortlet (Framework Base)
├── TroubleTicketUtilsAction (Base utilities, AJAX handlers)
│   └── TroubleTicketAction (Main ticket operations, file handling)
├── StandardReplyAction (Template management)
├── TicketCategoryAction (Category operations)
└── TicketSubcategoryAction (Subcategory operations)
```

### Key Components

#### **TroubleTicketAction**
- **Primary Function**: Main trouble ticket entity management
- **File Operations**: Upload/download attachments with binary data handling
- **Resource Serving**: AJAX endpoint for downloads and dynamic content
- **Integration**: Links to subscriber, affiliate, and inventory data

#### **TroubleTicketUtilsAction**  
- **Primary Function**: Base utility class providing common functionality
- **Locking System**: Entity-level locking with configurable timeout
- **AJAX Endpoints**: Multiple handlers for dynamic UI behavior
- **Audit Operations**: History tracking and change logging

#### **Category Management Classes**
- **TicketCategoryAction**: Hierarchical category management with dependency validation
- **TicketSubcategoryAction**: Subcategory operations with department associations

#### **StandardReplyAction**
- **Template Management**: Predefined response templates
- **Department Assignment**: Role-based template access control

## Frontend Components

### Portlet Definitions
| Portlet | Purpose | View Template | Action Class |
|---------|---------|---------------|--------------|
| **troubleticket** | Main ticket management | `/troubleticket/view.jsp` | `TroubleTicketAction` |
| **ttstandardreply** | Standard reply templates | `/standardreply/standardreply_list.jsp` | `StandardReplyAction` |
| **troubleticketsummary** | Dashboard and metrics | `/troubleticketsummary/troubleticketsummary_summary.jsp` | `GenericPortlet` |
| **troubleticketcategory** | Category management | `/troubleticketcategory/troubleticketcategory_list.jsp` | `TicketCategoryAction` |
| **troubleticketsubcategory** | Subcategory management | `/troubleticketcategory/troubleticketsubcategory_list.jsp` | `TicketSubcategoryAction` |
| **troubleticketescalationrule** | Escalation configuration | `/troubleticketescalationrule/troubleticketescalationrule_list.jsp` | `GenericPortlet` |
| **releasedtroubleticketreport** | Reporting interface | `/releasedtroubleticketreport/releasedtroubleticketreport_list.jsp` | `GenericPortlet` |

### JSP Architecture

#### **Main Interface Components**
- **`view.jsp`** - Entry point with search and list integration
- **`troubleticket_list.jsp`** - DataTable with advanced filtering and bulk operations
- **`troubleticket_form.jsp`** - Ticket creation with dynamic field behavior
- **`troubleticket_edit.jsp`** - Edit interface with accordion layout
- **`troubleticket_search.jsp`** - Advanced search with date range pickers

#### **Supporting UI Components**
- **Modal Popups**: User selection (`user_popup.jsp`), affiliate selection (`affiliates_popup.jsp`)
- **Attachment Management**: Upload interface (`troubleticket_attachment.jsp`)
- **History Tracking**: Audit trail display (`troubletickethistory_list.jsp`)
- **Hierarchy Visualization**: Parent-child relationships (`ticketHierarchy.jsp`)

### JavaScript Integration

#### **Dynamic Form Behavior**
```javascript
// Category-subcategory cascade
setCategory(plid, ttType, categoryIndex, categoryName, raisedFor);
setSubcategory(plid, setFromObject, categoryIndex, additionalFields, raisedFor);

// Department member loading
getMembers(plid, JSONObject);

// Form validation and submission
makeAjaxSubmit('alepo-troubleticket-fm', false, true);
```

#### **AJAX Patterns**
- **Resource URLs**: Centralized parameter mapping for AJAX calls
- **Promise-based**: Async/await for configuration loading
- **Error Handling**: Standardized response format validation

### CSS and Styling
- **Bootstrap Integration**: Responsive grid and component framework
- **Custom CSS**: `/css/main.css` with portlet-specific styling
- **Theme Support**: Liferay theme integration with custom wrapper classes
- **Icon Integration**: Font Awesome icons for actions and status indicators

## Portlet Configuration

### Security Model
```xml
<security-role-ref>
    <role-name>administrator</role-name>
    <role-name>power-user</role-name>
    <role-name>user</role-name>
    <role-name>guest</role-name>
</security-role-ref>
```

### Liferay Configuration
- **Non-instanceable**: Single instance per page for data consistency
- **Non-namespaced**: Direct parameter access for performance
- **Role-Based Configuration**: `RBAConfigurationAction` for field-level permissions
- **Custom CSS**: Integrated styling with Liferay theme system

### Resource Bundle
- **Internationalization**: `content.Language` for multi-language support
- **Custom Messages**: Trouble ticket specific language keys
- **Error Messages**: Localized error and validation messages

## API Documentation

### AJAX Endpoints

#### **Resource Phase Operations**
```java
// DataTable data loading
resourceURL.setParameter("requestType", "datatable");
resourceURL.setParameter("tableIdentifier", "oTroubleTicket");

// Dynamic configuration loading
resourceURL.setParameter("requestType", "ajaxPostMethod");
resourceURL.setParameter("cmd", "getSubcategory");
```

#### **Action Phase Operations**
```java
// Ticket CRUD operations
actionURL.setParameter("operation", "addTroubleTicket");
actionURL.setParameter("operation", "updateTroubleTicket");
actionURL.setParameter("operation", "deleteTroubleTicket");

// File operations
actionURL.setParameter("operation", "fileUpload");
actionURL.setParameter("operation", "deleteAttachment");
```

### Request/Response Patterns

#### **Standard AJAX Response**
```json
{
    "statusCode": "0",
    "statusText": "Success",
    "data": {
        "subcategories": [...],
        "departments": [...],
        "standardReplies": [...]
    }
}
```

#### **DataTable Response**
```json
{
    "draw": 1,
    "recordsTotal": 100,
    "recordsFiltered": 25,
    "data": [
        ["1", "TT-001", "High", "Open", "2024-01-15", "..."]
    ]
}
```

### File Upload API
```java
// File upload parameters
fileUpload(ActionRequest request, ActionResponse response)
// Supported formats: PDF, DOC, DOCX, XLS, XLSX, JPG, PNG, GIF
// Maximum size: Configurable via system settings
// Storage: Database as hex-encoded binary data
```

## Implementation Details

### Core Business Logic

#### **Ticket Lifecycle Management**
The system implements a complete ticket lifecycle with status transitions, validation rules, and audit trails:

```java
// TroubleTicketAction.processUpdate()
@Override
protected ActionResponseClass processUpdate(DelegateContext ctx, Class entity) {
    // Validate ticket lock status
    validateTicketLock(troubleTicketIndex);
    
    // Process status transitions
    validateStatusTransition(oldStatus, newStatus);
    
    // Update ticket with audit trail
    createHistoryEntry(ticket, operation, user);
    
    // Handle child ticket updates if required
    if (updateChildrenStatus) {
        updateChildTickets(ticket, newStatus);
    }
    
    return response;
}
```

#### **File Attachment Handling**
The system provides robust file upload capabilities with validation and binary storage:

```java
// TroubleTicketAction.fileUpload()
public void fileUpload(ActionRequest request, ActionResponse response) {
    // Validate file type and size
    validateFileUpload(uploadedFile);
    
    // Convert to hex string for database storage
    String hexContent = toHexString(fileBytes);
    
    // Create attachment record
    TicketAttachment attachment = createAttachment(ticket, fileName, hexContent);
    
    // Add to audit history
    addAttachmentHistory(ticket, attachment, user);
}
```

#### **Dynamic Categorization System**
The category-subcategory system provides hierarchical organization with department associations:

```java
// TicketCategoryAction.processDelete()
@Override
protected ActionResponseClass processDelete(DelegateContext ctx, Object entity) {
    // Check for existing ticket references
    validateCategoryUsage(categoryIndex);
    
    // Delete cascade: category -> subcategories -> department associations
    deleteSubcategories(categoryIndex);
    deleteDepartmentAssociations(categoryIndex);
    deleteCategory(categoryIndex);
    
    return response;
}
```

#### **Role-Based Access Control**
The system implements field-level permissions with role-based visibility:

```jsp
<!-- Role-based field rendering -->
<div <%=getDisplay("ticketType")%> class="col-md-6 pb-2">
    <alepo-core:input 
        name="ticketType" 
        class="<%=getRequiredClass("ticketType")%>" 
        disabled="<%=getDisabled("ticketType")%>" />
</div>
```

#### **Locking Mechanism**
Entity-level locking prevents concurrent edits:

```java
// TroubleTicketUtilsAction.getLockDetails()
public String getLockDetails(long entityIndex, String entityType) {
    EntityLock lock = EntityLockLocalServiceUtil.getEntityLock(entityIndex, entityType);
    if (lock != null && !lock.isExpired()) {
        return createLockResponse(lock);
    }
    return createNewLock(entityIndex, entityType, currentUser);
}
```

### Database Integration Patterns

#### **Service Layer Usage**
All database operations use Liferay's service layer pattern:

```java
// Entity operations
TroubleTickets ticket = TroubleTicketsLocalServiceUtil.getTroubleTickets(ticketIndex);
ticket = TroubleTicketsLocalServiceUtil.updateTroubleTickets(ticket);

// Dynamic queries for complex searches
DynamicQuery query = TroubleTicketsLocalServiceUtil.dynamicQuery();
query.add(PropertyFactoryUtil.forName("status").eq(status));
List<TroubleTickets> results = TroubleTicketsLocalServiceUtil.dynamicQuery(query);
```

#### **Cross-Module Integration**
The module integrates with multiple ASE modules:

```java
// Subscriber integration
Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);

// Affiliate integration  
Affiliate affiliate = AffiliateLocalServiceUtil.getAffiliate(affiliateIndex);

// Inventory integration
List<CustomerItems> items = CustomerItemsLocalServiceUtil.getCustomerItems(customerIndex);
```

### Error Handling Framework

#### **Exception Management**
Consistent error handling across all operations:

```java
try {
    // Business logic execution
    result = executeBusinessOperation(parameters);
    response.setStatusKey("Operation", BasicErrorCodes.KEY_SUCCESS);
} catch (AlepoCustomException ace) {
    logger.error("Business logic error: " + ace.getErrorMessage());
    response.setStatusKey("Operation", ace.getErrorKey(), ace.getArgs());
} catch (Exception e) {
    logger.error("System error in operation", e);
    response.setStatusKey("Operation", BasicErrorCodes.KEY_UNKNOWN_ERROR);
}
```

#### **Validation Framework**
Multi-layer validation with client and server-side checks:

```javascript
// Client-side validation with jQuery Validator
$("#alepo-troubleticket-fm").validate({
    rules: {
        synopsis: { required: true, maxlength: 200 },
        categoryIndex: { required: true },
        priority: { required: true }
    },
    messages: {
        synopsis: "Please provide a brief synopsis",
        categoryIndex: "Please select a category"
    }
});
```

## User Interface & Workflows

### Primary User Workflows

#### **Ticket Creation Workflow**
1. **Access**: Navigate to Trouble Ticket portlet
2. **Search**: Use advanced search to check for existing tickets
3. **Create**: Click "Add New Ticket" button
4. **Form Entry**: Complete required fields with dynamic validation
5. **Categorization**: Select category/subcategory with automatic department assignment
6. **Assignment**: Choose department or specific user assignment
7. **Attachments**: Upload supporting files and documents
8. **Submission**: Submit with automatic notifications

#### **Ticket Management Workflow**
1. **Search & Filter**: Locate tickets using advanced search criteria
2. **Lock Acquisition**: Automatic locking when editing to prevent conflicts
3. **Update**: Modify ticket details with audit trail creation
4. **Status Management**: Change status with automatic workflow validation
5. **Notes Addition**: Add internal or external notes
6. **File Management**: Upload additional attachments or remove existing ones
7. **Resolution**: Mark as resolved with resolution details

#### **Bulk Operations Workflow**
1. **Selection**: Use checkboxes to select multiple tickets
2. **Bulk Action**: Choose from available bulk operations
3. **Configuration**: Set parameters for bulk updates
4. **Confirmation**: Review and confirm changes
5. **Execution**: Process with progress feedback
6. **Results**: Review success/failure report

### Navigation Patterns

#### **Main Interface Navigation**
- **Card-based Layout**: Organized sections with clear visual hierarchy
- **Accordion Sections**: Collapsible areas for complex forms
- **Tab Interface**: Organized content areas for notes and history
- **Modal Dialogs**: Context-aware popups for selections

#### **DataTable Navigation**
- **Server-side Pagination**: Efficient handling of large datasets
- **Column Sorting**: Multi-column sorting with visual indicators
- **Advanced Search**: Collapsible search panel with filter persistence
- **Export Options**: Data export in multiple formats

### Responsive Design Features
- **Mobile-friendly Interface**: Bootstrap responsive grid system
- **Touch-friendly Controls**: Appropriately sized buttons and inputs
- **Adaptive Layouts**: Flexible layouts for different screen sizes
- **Progressive Enhancement**: Core functionality works without JavaScript

## Usage Examples

### Basic Ticket Creation
```jsp
<!-- Ticket creation form -->
<form id="alepo-troubleticket-fm" action="<%=actionURL%>" method="POST">
    <alepo-core:input name="synopsis" class="required" maxlength="200" />
    <alepo-core:select name="categoryIndex" class="required">
        <c:forEach items="${categories}" var="category">
            <option value="${category.categoryIndex}">${category.categoryName}</option>
        </c:forEach>
    </alepo-core:select>
    <alepo-core:textarea name="problemDescription" rows="5" />
    <alepo-core:submit languageKey="CREATE_TICKET" />
</form>
```

### AJAX Category Loading
```javascript
// Dynamic subcategory loading
function setCategory(plid, ttType, categoryIndex, categoryName, raisedFor) {
    var resourceURL = createResourceURL(plid);
    resourceURL.setParameter("cmd", "getSubcategory");
    resourceURL.setParameter("categoryIndex", categoryIndex);
    
    $.ajax({
        url: resourceURL.toString(),
        type: "POST",
        dataType: "json",
        success: function(data) {
            if (data.statusCode == '0') {
                populateSubcategories(data.subcategories);
                populateDepartments(data.departments);
            }
        }
    });
}
```

### DataTable Configuration
```jsp
<alepo-datatable:datatable 
    tableIdentifier="oTroubleTicket"
    entityClass="<%=TroubleTickets.class.getName()%>"
    languageKeyPrefix="TROUBLETICKET"
    datatableColumns="checkbox,troubleTicketIndex,synopsis,status,priority,createDate"
    searchColumns="synopsis,status,priority,[d]createDate,[d]dueDate"
    queryId="TROUBLETICKETS_LIST"
    sAjaxSource="<%=resourceURL.toString()%>"
    addVisible="true"
    deleteVisible="true">
    
    <!-- Custom status rendering -->
    <fnrender columnIndex="3">
        return getStatusDisplay(row['status']);
    </fnrender>
    
    <!-- Date range search for create date -->
    <searchColumnValues columnName="createDate">
        [daterange]
    </searchColumnValues>
</alepo-datatable:datatable>
```

### File Upload Implementation
```javascript
// File upload with validation
function uploadAttachment() {
    var fileInput = $("#attachmentFile")[0];
    var file = fileInput.files[0];
    
    // Validate file type and size
    if (!validateFileUpload(file)) {
        return false;
    }
    
    var formData = new FormData();
    formData.append("attachmentFile", file);
    formData.append("troubleTicketIndex", $("#troubleTicketIndex").val());
    
    $.ajax({
        url: createActionURL("fileUpload"),
        type: "POST",
        data: formData,
        processData: false,
        contentType: false,
        success: function(response) {
            if (response.statusCode == '0') {
                refreshAttachmentList();
                showSuccessMessage("File uploaded successfully");
            }
        }
    });
}
```

### Role-Based Field Control
```jsp
<!-- Field visibility based on user role -->
<alepo-core:div dependson="adminFields">
    <alepo-core:select name="department" class="<%=getRequiredClass("department")%>">
        <option value="">Select Department</option>
        <c:forEach items="${departments}" var="dept">
            <option value="${dept.deptIndex}">${dept.deptName}</option>
        </c:forEach>
    </alepo-core:select>
</alepo-core:div>

<!-- JavaScript role checking -->
<script>
if (hasRole('TICKET_ADMIN')) {
    showElement('adminFields');
} else {
    hideElement('adminFields');
}
</script>
```

## Dependencies

### Module Dependencies
```gradle
// Core Liferay dependencies
compileOnly group: "com.liferay.portal", name: "release.portal.api"
compileOnly 'com.liferay.portal:com.liferay.portal.impl'

// ASE module dependencies
compileOnly project(":modules:administrator:administrator-api")
compileOnly project(":modules:subscriber-management:subscriber-management-api")
compileOnly project(":modules:product-catalog:product-catalog-api")
compileOnly project(":modules:billing:billing-api")
compileOnly project(":modules:inventory-management:inventory-management-api")
compileOnly project(":modules:liferay-extension:liferay-extension-api")
compileOnly project(":modules:trouble-ticket:trouble-ticket-api")
compileOnly project(":modules:notification:notification-api")

// External libraries
compileOnly 'commons-lang:commons-lang:2.6'
compileOnly 'commons-io:commons-io:2.8.0'
compileOnly 'jakarta.xml.ws:jakarta.xml.ws-api:2.3.3'
```

### Service Module Integration
- **trouble-ticket-api**: Core entity definitions and service interfaces
- **administrator-api**: Base CRUD framework and role-based access
- **subscriber-management-api**: Customer data integration
- **liferay-extension-api**: Custom taglibs and UI components

### Frontend Dependencies
- **Bootstrap 4**: Responsive UI framework
- **jQuery**: JavaScript library for DOM manipulation and AJAX
- **jQuery Validator**: Client-side form validation
- **Font Awesome**: Icon library for UI elements
- **jQuery UI**: Date pickers and enhanced UI widgets

### Optional Dependencies
- **DataTables**: Advanced table functionality (server-side processing)
- **Moment.js**: Date formatting and manipulation
- **Chart.js**: Dashboard visualization components

## Configuration

### Portlet Display Settings
```xml
<!-- Liferay display configuration -->
<liferay-portlet-app>
    <portlet>
        <portlet-name>troubleticket</portlet-name>
        <instanceable>false</instanceable>
        <requires-namespaced-parameters>false</requires-namespaced-parameters>
        <css-class-wrapper>troubleticket aleposewrapper</css-class-wrapper>
    </portlet>
</liferay-portlet-app>
```

### System Configuration Options
- **Ticket Lock Timeout**: Configurable entity lock duration
- **File Upload Restrictions**: Maximum file size and allowed types
- **Status Workflow**: Customizable status transitions and validations
- **Escalation Rules**: SLA-based automatic escalation triggers
- **Department Assignments**: Role-based department access control

### Environment-Specific Settings
- **Database Connections**: Environment-specific database configurations
- **File Storage**: Local vs. cloud storage options
- **Notification Settings**: Email/SMS integration parameters
- **Performance Tuning**: DataTable pagination and caching settings

## Development & Deployment

### Build Process
```bash
# Navigate to ASE root directory
cd ase/

# Build trouble ticket web module
./gradlew :modules:trouble-ticket-web:build

# Deploy to local Liferay instance
./gradlew :modules:trouble-ticket-web:deploy

# Build with quality checks
./gradlew :modules:trouble-ticket-web:check
```

### Development Setup
1. **Prerequisites**: Java 11, Liferay 7.4.2 bundle
2. **Dependencies**: Ensure all required ASE modules are built and deployed
3. **Database**: Configure trouble ticket schema and sample data
4. **Configuration**: Set up role-based access permissions
5. **Testing**: Verify all portlets load and function correctly

### Quality Assurance
- **PMD Analysis**: Static code analysis with custom rules
- **Checkstyle**: Code formatting and style validation
- **SonarQube**: Comprehensive code quality metrics
- **JaCoCo**: Test coverage reporting

### Deployment Checklist
- [ ] All dependent modules deployed
- [ ] Database schema updated
- [ ] Role permissions configured
- [ ] System configurations set
- [ ] File upload directories accessible
- [ ] Integration endpoints tested
- [ ] User acceptance testing completed

### Performance Considerations
- **DataTable Optimization**: Server-side processing for large datasets
- **Caching Strategy**: Entity and configuration caching
- **Database Indexing**: Optimized queries for search operations
- **File Storage**: Efficient binary data handling
- **AJAX Optimization**: Minimal payload and response compression

### Troubleshooting
- **Module Not Loading**: Check dependency resolution and OSGi bundle status
- **Permission Errors**: Verify role-based access configuration
- **File Upload Issues**: Check file size limits and directory permissions
- **DataTable Performance**: Monitor query execution and consider pagination
- **AJAX Failures**: Verify resource URLs and response formats

---

*This module is part of the Alepo Service Enabler (ASE) platform and requires the corresponding trouble-ticket-api module for full functionality.*