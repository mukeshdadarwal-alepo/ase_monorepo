---
description: Language Keys and Internationalization Rules For JSP
globs: *.jsp
alwaysApply: false
---

## 1. Language Keys and Internationalization

### 1.1 Language Key Management

Language keys need to be added to the following files:
- **English**: `/modules/crm-artifacts/tomcat/webapps/ROOT/WEB-INF/classes/content/Language.properties`
- **French**: `/modules/crm-artifacts/tomcat/webapps/ROOT/WEB-INF/classes/content/Language_fr.properties`

### 1.2 Key Naming Conventions

#### For alepo-core:message and liferay-ui:message tags:
```jsp
<!-- Usage in JSP -->
<alepo-core:message key="USER_NAME" />
<liferay-ui:message key="USER_NAME" />

<!-- Add to Language.properties -->
USER_NAME=User Name
```

#### For form fields:
```jsp
<!-- Example with entity prefix -->
<alepo-core:message key="BANKTYPES_bankDescription" />

<!-- Add to Language.properties -->
BANKTYPES_bankDescription=Bank Description
```

### 1.3 DataTable Column Language Keys

For datatable columns, generate keys based on the table and column names:

```jsp
<!-- DataTable column: table.users.username -->
datatableColumns="table.users.userId,table.users.username,table.users.email"

<!-- Language keys to add -->
USERS_USERID=User ID
USERS_USERNAME=Username
USERS_EMAIL=Email Address
```

**Conversion Rule**: For `table.users.columnName`, create key as `USERS_COLUMNNAME` (uppercase)

### 1.4 Attributes That Accept Language Keys

The following attributes accept language keys:
- `key` attribute in `<alepo-core:message>` and `<liferay-ui:message>`
- `languageKey` attribute in buttons and other components
- `languageKeyPrefix` attribute in datatables

### 1.5 Example Language Key Implementation

```jsp
<!-- In JSP file -->
<alepo-core:div dependson="bankDescription" class="col-md-6 pb-2">
    <div class="row">
        <alepo-core:span class="bankDescription">
            <label><alepo-core:message key="BANKTYPES_bankDescription" dependson="bankDescription"/></label>
        </alepo-core:span>
    </div>
    <div class="row">
        <alepo-core:textarea name="bankDescription" dependson="bankDescription">
            <%=bankTypes.getBankDescription()%>
        </alepo-core:textarea>
    </div>
</alepo-core:div>

<!-- In Language.properties -->
BANKTYPES_bankDescription=Bank Description

<!-- In Language_fr.properties -->
BANKTYPES_bankDescription=Description de la banque
```

## 2. References

- Language files: `/modules/crm-artifacts/tomcat/webapps/ROOT/WEB-INF/classes/content/`