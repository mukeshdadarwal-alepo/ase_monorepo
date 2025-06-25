---
description: Coding Rules For JSP
globs: *.jsp
alwaysApply: false
---

## 1. Taglib Declaration
If not already added, include these taglib declarations at the top of your JSP files (typically in init.jsp):
```jsp
<%@ taglib uri="http://www.alepo.com/core" prefix="alepo-core"%>
<%@ taglib uri="http://www.alepo.com/alepodatatable" prefix="alepo-datatable"%>
```

## 2. Alepo Core Taglib (`alepo-core`)

### 2.1 Role-Based Access Control
The core taglib automatically applies role-based permissions to form fields based on:
- User roles from Liferay
- Field permissions stored in `PortletFieldsTable` and `PortletFieldsPermission` tables
- Permission levels: `E` (Editable), `R` (Read-only), `H` (Hidden)
- `dependson` is a MUST to have attribute for ALL alepo-core tags - on basis of it the RBAC is applied
- The value of `dependson` should be the field name (same as the `name` attribute in most cases)

### 2.2 Available Tags

#### Input Fields
```jsp
<!-- Basic input with automatic role-based access -->
<alepo-core:input name="fieldName" value="<%=variable%>" dependson="fieldName" />

<!-- With additional attributes -->
<alepo-core:input
    id="systemUserFirstName"
    name="firstName"
    value="<%=user.getFirstName()%>"
    class="form-control required"
    maxlength="50"
    dependson="firstName" />
```

#### Password Fields
```jsp
<alepo-core:password name="password" id="passwordId" class="required" dependson="password" />
```

#### Textarea
```jsp
<!-- Ideal structure with proper wrapping (recommended) -->
<alepo-core:div dependson="bankDescription" class="col-md-6 pb-2">
    <div class="row">
        <alepo-core:span class="bankDescription">
            <label><alepo-core:message key="BANKTYPES_bankDescription" dependson="bankDescription"/></label>
        </alepo-core:span>
    </div>
    <div class="row">
        <alepo-core:textarea
            name="bankDescription"
            class="bankDescription"
            maxlength="512"
            dependson="bankDescription"
            maxchars="512"
            cols="10"
            rows="1"><%=bankTypes.getBankDescription()%></alepo-core:textarea>
    </div>
</alepo-core:div>

<!-- Simple usage (for legacy JSPs) -->
<alepo-core:textarea
    name="description"
    value="<%=description%>"
    rows="5"
    cols="50"
    dependson="description" />
```

**Note:** Legacy JSPs might not follow the ideal structure with div wrapping. Consider the context of the target JSP and adapt accordingly.

#### Select Dropdown
```jsp
<alepo-core:select name="status" id="statusSelect" class="form-control" dependson="status">
    <option value="active">Active</option>
    <option value="inactive">Inactive</option>
</alepo-core:select>
```

#### Configuration Select (System Configurations)
```jsp
<alepo-core:configselect
    name="configValue"
    configGroup="GROUP_NAME"
    configKey="KEY_NAME"
    dependson="configValue" />
```

#### Checkbox
```jsp
<alepo-core:check
    name="isActive"
    checked="<%=user.isActive()%>"
    value="true"
    dependson="isActive" />
```

#### Radio Button
```jsp
<alepo-core:radio
    name="gender"
    value="M"
    checked="<%=gender.equals('M')%>"
    dependson="gender" />
```

#### Button
```jsp
<alepo-core:button
    id="add-button"
    languageKey="ADD_USER"
    iconClass="fa-solid fa-plus btn-icon"
    onClick="addUser();"
    dependson="addUser" />
```

#### Submit Button
```jsp
<alepo-core:submit
    class="save-button"
    languageKey="SAVE"
    iconClass="fa-solid fa-floppy-disk btn-icon"
    dependson="save" />
```

#### Message (i18n)
```jsp
<alepo-core:message key="USER_NAME" dependson="userName" />
```

#### Container Elements with Dependencies
```jsp
<!-- Div that shows/hides based on dependency -->
<alepo-core:div dependson="showAdvanced">
    Advanced options content...
</alepo-core:div>

<!-- Table elements -->
<alepo-core:tr dependson="tableRow">
    <alepo-core:td dependson="tableCell">Cell content</alepo-core:td>
</alepo-core:tr>

<!-- Lists -->
<alepo-core:ul dependson="showList">
    <alepo-core:li dependson="listItem1">Item 1</alepo-core:li>
    <alepo-core:li dependson="listItem2">Item 2</alepo-core:li>
</alepo-core:ul>

<!-- Span elements -->
<alepo-core:span class="fieldLabel" dependson="fieldName">
    <label><alepo-core:message key="ENTITY_fieldName" dependson="fieldName"/></label>
</alepo-core:span>
```

### 2.3 Key Features

#### Dynamic Attributes
All tags support dynamic attributes through JSP's dynamic-attributes feature:
```jsp
<alepo-core:input
    name="email"
    data-validation="email"
    placeholder="Enter email" />
```

#### Namespace Support
Tags automatically prepend Liferay portlet namespace to form field names:
```jsp
<!-- This will render as <portlet:namespace/>fieldName -->
<alepo-core:input name="fieldName" />
```

#### Role-Based Visibility Helper Methods
Use these helper methods (from init_RoleBasedAccess.jsp):
```jsp
<%
// Check if field should be shown
boolean showField = isShowable("fieldName");

// Get display CSS
String displayStyle = getDisplay("fieldName");

// Check if field is readonly
boolean isReadonly = getReadonly("fieldName");

// Check if field is required
String requiredClass = getRequiredClass("fieldName");
%>
```

## 3. Alepo DataTable Taglib (`alepo-datatable`)

### 3.1 Basic DataTable Usage
```jsp
<alepo-datatable:datatable
    tableIdentifier="userTable"
    entityClass="<%=User.class.getName()%>"
    languageKeyPrefix="USER"
    datatableColumns="table.users.userId,table.users.screenName,table.users.firstName,table.users.lastName,table.users.email"
    queryId="user.list"
    sAjaxSource="<%=resourceURL.toString()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    addVisible="true"
    deleteVisible="true">
</alepo-datatable:datatable>
```

### 3.2 Advanced Features

#### Search Configuration
```jsp
<alepo-datatable:datatable
    searchColumns="table.users.screenName,table.users.firstName,table.users.email,[d]table.users.createDate"
    ...>
    <!-- Search column with predefined values -->
    <searchColumnValues columnName="status">
        =Select,0=Active,5=Inactive
    </searchColumnValues>

    <!-- Multi-select search -->
    <searchColumnValues columnName="roleId">
        [multiselect]=All,<%
        for (String role : roles) {
            out.print(role.getId() + "=" + role.getName() + ",");
        }
        %>
    </searchColumnValues>
</alepo-datatable:datatable>
```

#### Custom Column Rendering
```jsp
<alepo-datatable:datatable ...>
    <!-- Custom render for column index 2 -->
    <fnrender columnIndex="2">
        return '<a href="javascript:;" onclick="editUser('+row['userId']+')">'+row['screenName']+'</a>';
    </fnrender>

    <!-- Status column rendering -->
    <fnrender columnIndex="3">
        if(row['status'] == 0) return '<span class="active">Active</span>';
        else return '<span class="inactive">Inactive</span>';
    </fnrender>
</alepo-datatable:datatable>
```

#### Action Buttons
```jsp
<alepo-datatable:datatable ...>
    <actionHTML>
        <alepo-core:button
            id="import-button"
            languageKey="IMPORT_USERS"
            iconClass="fa-solid fa-file-import btn-icon"
            onClick="openImportPopup();" />
        <alepo-core:button
            id="export-button"
            languageKey="EXPORT_USERS"
            iconClass="fa-solid fa-file-export btn-icon"
            onClick="exportData();" />
    </actionHTML>
</alepo-datatable:datatable>
```

### 3.3 DataTable Attributes

#### Required Attributes
- `tableIdentifier`: Unique identifier for the table
- `entityClass`: Full class name of the entity
- `languageKeyPrefix`: Prefix for i18n keys
- `datatableColumns`: Comma-separated list of columns

#### Optional Attributes
- `queryId`: Database query identifier
- `sAjaxSource`: URL for AJAX data source
- `processorClass`: Class to process data
- `searchColumns`: Columns available for search
- `hiddenColumnsIndex`: Comma-separated indices of hidden columns
- `sortedColumnIndex`: Comma-separated indices of sortable columns
- `addVisible`: Show add button (true/false)
- `deleteVisible`: Show delete button (true/false)
- `enableImportExport`: Enable import/export functionality
- `addMvcPath`: JSP path for add form
- `updateMvcPath`: JSP path for update form
- `addUpdateWithPopup`: Open forms in popup (true/false)
- `popupWidthHeight`: Popup dimensions (e.g., "800,600")
- `beforecallbackfunction`: JavaScript function to call before data load
- `afterCallBackFunction`: JavaScript function to call after data load
- `dateRangeRestriction`: Restrict date range in search

### 3.4 Column Format Specifiers
- `[d]table.columnName`: Date column (enables date picker in search)
- `[ip]table.columnName`: IP address column
- `[aip]table.columnName`: Another IP address format
- `table.alias@displayName`: Use alias for display
- `table.group_concat(column)`: Group concatenation

**Important:** Always use the full table.columnName format in datatableColumns and searchColumns attributes. For example:
- Use `table.users.userId` instead of just `userId`
- Use `[d]table.users.createDate` instead of just `[d]createDate`

## 4. Best Practices

### 4.1 Form Development
1. Always use alepo-core tags for form fields to ensure role-based access
2. Include validation classes (required, email, phoneNumbers, etc.)
3. Use proper naming conventions that match backend expectations
4. Implement client-side validation with jQuery Validator

### 4.2 DataTable Development
1. Define clear column identifiers that match database fields
2. Use fnrender for custom formatting instead of server-side processing
3. Implement proper search columns for user convenience
4. Use appropriate language keys for internationalization

### 4.3 Role-Based Access
1. Configure field permissions in the database before deployment
2. Test with different user roles to ensure proper visibility
3. Use helper methods to check field visibility in conditional logic
4. Document role requirements for each field

### 4.4 JavaScript Integration
```javascript
// Form submission with AJAX
makeAjaxSubmit('formId', isCreate, showSuccessMessage);

// Modal popup for forms
modalPopup('Title', 'url', width, height);

// DataTable refresh
oTableIdentifier.draw(true);

// Custom validation
jQuery.validator.addMethod("customRule", function(value, element) {
    // validation logic
}, "Error message");
```

## 5. Common Patterns

### 5.1 Form with Role-Based Fields
```jsp
<form id="userForm" action="<%=actionURL%>" method="POST">
    <div class="row">
        <div class="col-md-6">
            <label><alepo-core:message key="USERNAME"/></label>
            <alepo-core:input name="username" class="required" />
        </div>
        <div class="col-md-6">
            <label><alepo-core:message key="EMAIL"/></label>
            <alepo-core:input name="email" class="required email" />
        </div>
    </div>
    <alepo-core:submit languageKey="SAVE" iconClass="fa-save" />
</form>
```

### 5.2 DataTable with Search
```jsp
<alepo-datatable:datatable
    tableIdentifier="oTableUsers"
    entityClass="<%=User.class.getName()%>"
    languageKeyPrefix="USER"
    datatableColumns="checkbox,table.users.userId,table.users.username,table.users.email,table.users.status,[d]table.users.createDate"
    searchColumns="table.users.username,table.users.email,table.users.status,[d]table.users.createDate"
    queryId="users.list"
    sAjaxSource="<%=resourceURL.toString()%>"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    addVisible="true"
    deleteVisible="true"
    hiddenColumnsIndex="1">
    <searchColumnValues columnName="status">
        =All,0=Active,5=Inactive
    </searchColumnValues>
    <fnrender columnIndex="2">
        return editURL(row['userId'], row['username']);
    </fnrender>
</alepo-datatable:datatable>
```


## 6. References

- Alepo taglib source: `/modules/liferay-extension/core-taglib`
- DataTable taglib source: `/modules/liferay-extension/datatable-taglib`
- Example implementations: `/modules/rating-charging-web/src/main/webapp/`