# Liferay Extension Web Module

[![Java](https://img.shields.io/badge/Java-11-orange.svg)](https://openjdk.java.net/projects/jdk/11/)
[![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)](https://liferay.com)
[![Module Type](https://img.shields.io/badge/Module%20Type-Web%20Layer-green.svg)]()

## Module Overview

The Liferay Extension Web Module is a comprehensive web layer component that provides administrative user interfaces for the Alepo Service Enabler (ASE) platform. This module serves as the frontend presentation layer for system administration functions, offering portlets for user management, role-based access control, tenant administration, and field-level permission configuration.

This web module acts as the primary administrative interface within the Alepo Service Enabler ecosystem, integrating with backend service modules to provide a complete role-based access control system and multi-tenant administration capabilities.

## Module Features

### Core Administrative Portlets
- **Field Permission Management** - Configure field-level permissions for forms and interfaces
- **Role-Based Access Control (RBA)** - Manage user roles and access permissions
- **User Management** - Comprehensive Liferay user administration
- **Tenant Management** - Multi-tenant system configuration and oversight
- **Application Role Management** - Define and assign application-specific roles
- **User Group Management** - Organize users into departments and groups
- **Permission Management** - Centralized permission configuration interface
- **Login Tracking** - Monitor and track user login activities
- **Restriction Management** - Impose operational restrictions and limits

### Advanced Frontend Features
- **Role-Based Field Visibility** - Dynamic form field rendering based on user permissions
- **Custom Taglib Integration** - Alepo-specific JSP tags for enhanced functionality
- **Responsive Design** - Mobile-friendly administrative interfaces
- **Multi-tenant UI Support** - Tenant-aware user interface components
- **Real-time Permission Updates** - Live configuration of field permissions
- **Data Table Integration** - Advanced search, filter, and pagination capabilities

## Architecture & Components

### Portlet Architecture
The module follows Liferay's MVCPortlet pattern with specialized extensions:

```java
public class FieldPermissionPortlet extends GenericCRUDPortlet
{
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity)
    {
        String cmd = req.getParameter("CMD");
        
        if (cmd.equalsIgnoreCase("addField")) {
            return addField(req);
        } else if (cmd.equalsIgnoreCase("updateField")) {
            return updateField(req);
        }
    }
}
```

### Key Components

#### **Core Portlet Classes**
- `FieldPermissionPortlet` - Main field permission management portlet
- `PermissionPortlet` - General permission configuration interface

#### **Action Handler Classes**
- `AgentDetailsAction` - User management and agent details processing
- `ApplicationRoleAction` - Application role CRUD operations
- `CompanyAction` - Tenant/company management actions
- `UserGroupAction` - User group administration
- `UsersImportAction` - Bulk user import functionality

#### **Frontend Components**
- **JSP Views** - Role-based dynamic form rendering
- **Custom Taglibs** - Alepo-specific UI components
- **JavaScript Integration** - Client-side validation and interaction
- **CSS Styling** - Responsive design and theming support

### Data Flow Architecture

```
User Request → Portlet Action → Service Layer → Database
     ↓              ↓               ↓
JSP Rendering ← Response ← Business Logic ← Data Access
```

## Frontend Components

### JSP Structure
The module organizes JSP files by functional area:

#### **Field Permission Management**
- `fieldpermission/fieldpermission_list.jsp` - Permission listing interface
- `permissions/permissions_list.jsp` - Comprehensive permissions overview
- `permissions/permissions_form.jsp` - Permission creation/editing form

#### **User Management**
- `liferayusers/agentdetails_list.jsp` - User listing with advanced filtering
- `liferayusers/agentdetails_form.jsp` - User creation and editing interface
- `liferayusers/agentdetails_changepassword_form.jsp` - Password management

#### **Role Management**
- `applicationrole/applicationrole_list.jsp` - Application role management
- `applicationrole/applicationrole_form.jsp` - Role configuration interface

#### **Tenant Administration**
- `tenant/tenant_list.jsp` - Multi-tenant overview and management
- `tenant/tenant_form.jsp` - Tenant configuration interface

### Custom Taglib Integration

The module leverages custom Alepo taglibs for enhanced functionality:

#### **alepo-core Tags**
```jsp
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>

<!-- Role-based input field -->
<alepo-core:input name="fieldName" value="<%=variable%>" />

<!-- Conditional display based on permissions -->
<alepo-core:div dependson="showAdvanced">
    Advanced options content...
</alepo-core:div>

<!-- Internationalized messages -->
<alepo-core:message key="USER_NAME" />
```

#### **alepo-datatable Tags**
```jsp
<%@ taglib uri="http://www.alepo.com/alepodatatable" prefix="alepo-datatable"%>

<alepo-datatable:datatable 
    tableIdentifier="oTablePortletFieldsTable"
    entityClass="<%=PortletFieldsPermission.class.getName()%>"
    queryId="fieldstable.list"
    searchColumns="table.p.controllKey,table.p.portletName"
    addVisible="true"
    deleteVisible="false">
</alepo-datatable:datatable>
```

### JavaScript Components

#### **Dynamic Permission Management**
```javascript
function renderURL(id, portletName, controllKey) { 
    var cleanPortletName = portletName.replace(/\d+$/, '');
    var url = '<%=renderURL%>' + '&recId=' + id;
    return '<a href="' + url + '">' + controllKey + '</a>'
}

function checkmandatoryfields() {
    var fieldIds = document.getElementsByName("fieldIds");
    var roleIds = document.getElementsByName("roleIds");
    // Validation logic for mandatory field permissions
}
```

#### **Form Validation and Submission**
```javascript
jQuery(document).ready(function() {
    makeAjaxSubmit('fieldPermission-fm', false, false);
    
    // DataTable initialization with server-side processing
    oTableImportTemplates = jQuery('#field-permission-table').DataTable({
        "serverSide": false,
        "scrollY": "300px",
        "scrollX": true
    });
});
```

## Portlet Configuration

### Portlet Definitions (portlet.xml)

#### **Field Permission Portlet**
```xml
<portlet>
    <portlet-name>permissions</portlet-name>
    <display-name>Permissions</display-name>
    <portlet-class>com.alepo.se.extension.web.portlet.FieldPermissionPortlet</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/permissions/permissions_list.jsp</value>
    </init-param>
</portlet>
```

#### **User Management Portlet**
```xml
<portlet>
    <portlet-name>liferayusers</portlet-name>
    <display-name>Liferay Users</display-name>
    <portlet-class>com.alepo.product.ase.extensions.action.AgentDetailsAction</portlet-class>
    <init-param>
        <name>view-template</name>
        <value>/liferayusers/agentdetails_list.jsp</value>
    </init-param>
</portlet>
```

### Liferay Configuration (liferay-portlet.xml)

#### **Role-Based Access Configuration**
```xml
<portlet>
    <portlet-name>managerba</portlet-name>
    <instanceable>false</instanceable>
    <configuration-action-class>com.alepo.se.administrator.rba.config.RBAConfigurationAction</configuration-action-class>
    <css-class-wrapper>managerba aleposewrapper</css-class-wrapper>
</portlet>
```

### Display Categories (liferay-display.xml)

All portlets are organized under the "Liferay Extensions" category:
```xml
<display>
    <category name="Liferay Extensions">
        <portlet id="permissions" />
        <portlet id="liferayusers" />
        <portlet id="managerba" />
        <portlet id="applicationrole" />
        <portlet id="tenant" />
    </category>
</display>
```

## API Documentation

### Portlet Action Methods

#### **Field Permission Management**
```java
// Add new field permission
public ActionResponseClass addField(ActionRequest req)

// Update existing field permission  
public ActionResponseClass updateField(ActionRequest req)

// Process permission updates
public ActionResponseClass processUpdate(ActionRequest req, Class<?> entityClass)
```

#### **Permission Processing**
```java
// Process role-based field permissions
private void operationOnPortletFieldsPermission(
    HttpServletRequest request, 
    String portletName, 
    String[] fieldIds)
```

#### **Deployment Location Discovery**
```java
// Find portlet deployment locations
public String getPortletDeploymentLocations(String portletId, long companyId)

// Process layouts for portlet instances
private void processLayoutsForPortlet(
    Group group, 
    boolean privateLayout, 
    String portletId, 
    Set<String> uniqueFriendlyURLs)
```

### REST Endpoints

The module provides AJAX endpoints for:
- **Field Permission Updates** - Real-time permission configuration
- **User Data Retrieval** - Dynamic user information loading
- **Role Assignment** - Role-based access control updates
- **Tenant Configuration** - Multi-tenant settings management

### Request/Response Patterns

#### **Standard AJAX Response**
```java
ActionResponseClass actionResponseClass = new ActionResponseClass();
actionResponseClass.setStatusCode(0);
actionResponseClass.setStatusText("Request Processed Successfully");
```

#### **Permission Configuration Request**
```javascript
// Permission parameter format: "permission:fieldId:roleId"
String paramKey = "permission" + StringPool.COLON + fieldId + StringPool.COLON + roleId;
String value = ParamUtil.getString(request, paramKey, StringPool.BLANK);
```

## Implementation Details

### Role-Based Access Control System

#### **Permission Types**
- **E (Editable)** - Full update permissions (default)
- **R (Read-Only)** - View-only access
- **H (Hidden)** - Field completely hidden from user

#### **Dynamic Field Rendering**
```jsp
<%
String permissionValue = fieldPermissionMap.get(id + ":" + entry3.getValue());
if (permissionValue == null) permissionValue = "E";
%>

<select id="permission:<%=id + ":" + entry3.getKey()%>">
    <option value="E" <%=(permissionValue.equals("E")) ? "selected" : ""%>>Update</option>
    <option value="R" <%=(permissionValue.equals("R")) ? "selected" : ""%>>Read Only</option>
    <option value="H" <%=(permissionValue.equals("H")) ? "selected" : ""%>>Hide</option>
</select>
```

#### **Field Type Icons**
The system provides visual indicators for different field types:
```jsp
<%
if (pdf.getControllType().equals("button")) {
%> 
<img alt="BUTTON" src="/o/alepo-theme/images/ase/html/Form Input (Button OK)/Form Input (Button OK)_24x24.png">
<%
} else if (pdf.getControllType().equals("text")) {
%> 
<img alt="TEXT" src="/o/alepo-theme/images/ase/html/Form Input (Text)/Form Input (Text)_24x24.png">
<%
}
%>
```

### Multi-Tenant Support

#### **Company Context Awareness**
```java
// Service context for multi-tenant operations
ServiceContext serviceContext = ServiceContextThreadLocal.getServiceContext();
long companyId = serviceContext.getCompanyId();

// Filter entities by company
portletField.setCompanyId(companyId);
```

#### **Tenant-Specific Configuration**
The module supports tenant-specific configurations through the `CompanyAction` class, enabling:
- Isolated tenant environments
- Company-specific role definitions
- Tenant-aware user management
- Per-tenant permission configurations

### Database Integration

#### **Dynamic Query Construction**
```java
DynamicQuery queryPortletFieldsTable = PortletFieldsTableLocalServiceUtil.dynamicQuery()
    .add(PropertyFactoryUtil.forName("portletName").eq(portletName))
    .addOrder(OrderFactoryUtil.asc("controllType"));

List<Object> listPortletFieldsTable = 
    PortletFieldsTableLocalServiceUtil.dynamicQuery(queryPortletFieldsTable);
```

#### **Permission Data Management**
```java
// Create permission mapping
fieldPermissionMap.put(pd.getPortletFieldId() + ":" + pd.getRoleName(), pd.getPermission());

// Query permissions for specific field
DynamicQuery queryPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
    .add(PropertyFactoryUtil.forName("portletName").eq(portletName))
    .add(PropertyFactoryUtil.forName("roleName").eq(roleName))
    .add(PropertyFactoryUtil.forName("portletFieldId").eq(Long.parseLong(fieldId)));
```

## User Interface & Workflows

### Field Permission Management Workflow

1. **Permission Overview** - Navigate to permissions list to view all configured fields
2. **Field Selection** - Select specific portlet and field for permission configuration
3. **Role Assignment** - Configure permissions (E/R/H) for each user role
4. **Validation** - System validates mandatory field permissions
5. **Deployment** - Real-time application of permission changes

### User Management Workflow

1. **User Listing** - Browse existing users with advanced filtering
2. **User Creation** - Add new users with role assignments
3. **Profile Management** - Update user details and contact information
4. **Password Management** - Secure password reset and change functionality
5. **Role Assignment** - Assign application and system roles

### Tenant Administration Workflow

1. **Tenant Overview** - View all configured tenants
2. **Tenant Configuration** - Set up new tenant environments
3. **User Association** - Assign users to specific tenants
4. **Permission Inheritance** - Configure tenant-level permissions

## Usage Examples

### Basic Permission Configuration

#### **Configure Field Permissions for a Portlet**
```jsp
<%-- Navigate to Field Permission Management --%>
<alepo-datatable:datatable 
    tableIdentifier="oTablePortletFieldsTable"
    entityClass="<%=PortletFieldsPermission.class.getName()%>"
    queryId="fieldstable.list"
    addVisible="true"
    addMvcPath="/permissions/permissions_form.jsp">
</alepo-datatable:datatable>
```

#### **Role-Based Form Field Rendering**
```jsp
<%-- Dynamic field visibility based on user role --%>
<alepo-core:input name="sensitiveField" value="<%=fieldValue%>" />
<%-- Field automatically hidden/readonly based on user's role permissions --%>
```

### Advanced Permission Management

#### **Bulk Permission Copy**
```javascript
// Copy permissions from one role to another
function copyPermissions() {
    var source = document.getElementById("source").value;
    var destination = document.getElementById("destination").value;
    
    if (source && destination && source !== destination) {
        // Submit form to copy permissions
        document.getElementById("fieldPermission-fm").submit();
    }
}
```

#### **Mandatory Field Validation**
```javascript
function checkmandatoryfields() {
    var fieldIds = document.getElementsByName("fieldIds");
    var roleIds = document.getElementsByName("roleIds");
    
    for (var i = 0; i < fieldIds.length; i++) {
        if (document.getElementById("mandatory:" + fieldIds[i].value).checked) {
            // Ensure at least one role has update permission
            var hasUpdatePermission = false;
            for (var j = 0; j < roleIds.length; j++) {
                var permission = document.getElementById("permission:" + 
                    fieldIds[i].value + ":" + roleIds[j].value).value;
                if (permission === "E") {
                    hasUpdatePermission = true;
                    break;
                }
            }
            if (!hasUpdatePermission) {
                alert("Mandatory field must have at least one role with update permission");
                return false;
            }
        }
    }
    return true;
}
```

### User Management Integration

#### **Create User with Role Assignment**
```java
// User creation with automatic role assignment
ServiceContext serviceContext = ServiceContextFactory.getInstance(User.class.getName(), request);
User newUser = UserLocalServiceUtil.addUser(
    creatorUserId, companyId, autoPassword, password1, password2,
    autoScreenName, screenName, emailAddress, facebookId, openId,
    locale, firstName, middleName, lastName, prefixId, suffixId,
    male, birthdayMonth, birthdayDay, birthdayYear, jobTitle,
    groupIds, organizationIds, roleIds, userGroupIds, sendEmail,
    serviceContext);
```

#### **Role-Based Data Table Configuration**
```jsp
<alepo-datatable:datatable
    tableIdentifier="oTableUsers"
    datatableColumns="userId,screenName,firstName,lastName,email,status"
    searchColumns="screenName,firstName,email,[d]createDate"
    queryId="users.list"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>">
    
    <searchColumnValues columnName="status">
        =All,0=Active,5=Inactive
    </searchColumnValues>
    
    <fnrender columnIndex="1">
        return '<a href="javascript:;" onclick="editUser('+row['userId']+')">'+row['screenName']+'</a>';
    </fnrender>
</alepo-datatable:datatable>
```

## Dependencies

### Module Dependencies
- **modules:utils** - Common utility functions and helpers
- **modules:administrator:administrator-api** - Core administrative API interfaces
- **modules:liferay-extension:liferay-extension-api** - Extension-specific service APIs

### Liferay Dependencies
- **release.portal.api** - Core Liferay portal APIs
- **com.liferay.frontend.css.common** - Common CSS framework
- **com.liferay.portal.impl** - Portal implementation classes

### Third-Party Dependencies
- **commons-lang:commons-lang:2.6** - Apache Commons language utilities

### Frontend Dependencies
- **jQuery 3.5.1** - JavaScript framework
- **jQuery UI** - User interface components
- **DataTables** - Advanced table functionality
- **Font Awesome** - Icon library

## Configuration

### Module Configuration

#### **CSS Builder Configuration**
```gradle
apply plugin: "com.liferay.css.builder"

dependencies {
    cssBuilder group: "com.liferay", name: "com.liferay.css.builder", version: "3.0.2"
    portalCommonCSS group: "com.liferay", name: "com.liferay.frontend.css.common"
}
```

#### **Portlet Resource Bundle**
```xml
<resource-bundle>content.Language</resource-bundle>
```

### Role-Based Access Configuration

#### **Security Role References**
```xml
<security-role-ref>
    <role-name>administrator</role-name>
</security-role-ref>
<security-role-ref>
    <role-name>power-user</role-name>
</security-role-ref>
```

#### **Role Mapping Configuration**
```xml
<role-mapper>
    <role-name>administrator</role-name>
    <role-link>Administrator</role-link>
</role-mapper>
```

### Environment-Specific Settings

#### **Development Configuration**
- Debug logging enabled
- Non-minified CSS and JavaScript
- Detailed error messages

#### **Production Configuration**  
- Optimized asset loading
- Compressed CSS and JavaScript
- Error handling with user-friendly messages

## Development & Deployment

### Module Build Process

#### **Build Web Module**
```bash
cd ase/
./gradlew :modules:liferay-extension-web:build
```

#### **Deploy to Liferay**
```bash
./gradlew :modules:liferay-extension-web:deploy
```

#### **Build with CSS Compilation**
```bash
./gradlew :modules:liferay-extension-web:buildCSS
./gradlew :modules:liferay-extension-web:build
```

### CSS Development

#### **SCSS Source Files**
- `src/main/webapp/css/main.scss` - Main stylesheet with responsive design

#### **CSS Build Process**
The module uses Liferay's CSS Builder to compile SCSS files:
```gradle
cssBuilder {
    outputDirName = "."
    portalCommonPath = configurations.portalCommonCSS.asPath
}
```

### JavaScript Integration

#### **AJAX Form Handling**
```javascript
// Standard AJAX form submission
makeAjaxSubmit('formId', isCreate, showSuccessMessage);

// Custom validation before submission
function validateForm() {
    if (!checkRequiredFields()) {
        return false;
    }
    return checkmandatoryfields();
}
```

#### **DataTable Enhancement**
```javascript
// Initialize DataTable with custom configuration
oTable = jQuery('#tableId').DataTable({
    "serverSide": true,
    "ajax": {
        "url": "<%=resourceURL%>",
        "type": "POST"
    },
    "columns": [
        { "data": "id" },
        { "data": "name" },
        { "data": "status" }
    ]
});
```

### Testing and Quality Assurance

#### **Code Quality Tools**
```gradle
plugins {
    id 'pmd'
    id 'checkstyle' 
    id 'jacoco'
}

pmd {
    ruleSetFiles = files("${rootDir}/codequality/pmd/AlepoCodeConventions_pmd.xml")
}
```

#### **Frontend Testing**
- JavaScript validation testing
- Cross-browser compatibility verification
- Responsive design testing
- Role-based access testing

### Deployment Verification

#### **Post-Deployment Checks**
1. Verify all portlets are available in the "Liferay Extensions" category
2. Test role-based field visibility across different user roles
3. Validate permission configuration interfaces
4. Confirm multi-tenant functionality
5. Test user management workflows

#### **Performance Monitoring**
- Monitor portlet rendering times
- Track AJAX request performance
- Verify CSS and JavaScript loading optimization
- Monitor database query performance for permission checks