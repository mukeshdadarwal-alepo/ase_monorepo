---
description: RBAC Seed Data Configuration Rules For JSP
globs: *.jsp
alwaysApply: true
---

## 1. RBAC Seed Data Configuration

### 1.1 Understanding RBAC Components

For RBAC to be complete and effective, seed data must be added to the `portletfieldstable` table. The following values need to be determined:

#### Finding PORTLETNAME:
1. Locate the JSP file (e.g., `banktypes_form.jsp`)
2. Find where it's referenced (e.g., in `banktypes_list.jsp`)
3. Find the corresponding `portlet.xml` in the module
4. Extract `<portlet-name>` value (e.g., `banktypes`)
5. Find `Web-ContextPath` in `liferay-plugin-package.properties`
6. Remove hyphens from context path (e.g., `/rating-charging` becomes `ratingcharging`)
7. Construct: `PORTLETNAME = <portlet-name>_WAR_<web-module-name>`

#### Example:
- Portlet name from XML: `banktypes`
- Web-ContextPath: `/rating-charging` → `ratingcharging`
- Result: `banktypes_WAR_ratingcharging`

### 1.2 SQL Insert Statement Format

```sql
INSERT INTO `portletfieldstable` (
    `PORTLETNAME`,
    `CONTROLLNAME`,
    `CONTROLLTYPE`,
    `CONTROLLKEY`,
    `HIDDEN`,
    `DEPLOYEDON`,
    `MANDATORY`,
    `SYSTEMMANDATORY`,
    `companyId`
) VALUES (
    'banktypes_WAR_ratingcharging',
    'BankTypes_bankDescription',
    'textarea',
    'bankDescription',
    0,
    NULL,
    0,
    0,
    0
);
```

### 1.3 Field Definitions

- **PORTLETNAME**: `<portlet-name>_WAR_<web-module-name>` (with port number if applicable)
- **CONTROLLNAME**: `<EntityName>_<fieldName>` (e.g., `BankTypes_bankDescription`)
- **CONTROLLTYPE**: HTML control type (input, textarea, select, checkbox, etc.)
- **CONTROLLKEY**: Language key of the field (matches `dependson` value)
- **HIDDEN**: 0 (visible) or 1 (hidden)
- **MANDATORY**: 0 (optional) or 1 (required)
- **SYSTEMMANDATORY**: 0 (user-defined) or 1 (system-required)
- **companyId**: Company ID (default: 0)


### 1.4 Creating Liquibase Changeset for RBAC SQL Statements

After creating the SQL statement in step 1.2, it should adhere to liquibase_changeset_rules


## 2. References

- Role configuration: Database tables `PortletFieldsTable` and `PortletFieldsPermission`