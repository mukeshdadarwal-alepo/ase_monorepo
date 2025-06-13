---
description: Generates Liquibase changeset
globs: 
alwaysApply: true
---
# Liquibase Changeset Creation Rules

## Overview
These rules guide the creation of properly formatted Liquibase changesets following the established patterns in the Alepo Service Enabler (ASE) project.

## Required Information
Before creating any changeset, ensure you have:
1. **Author name** please use get_bitbucket_current_user for username.
2. **Jira ID** (e.g., 'SER-12345', 'CRMUP-1234')
3. **Release version** (e.g., '12.3.3', '13.0.0') and default is 14.0.0
4. **SQL query/queries** to be executed

## Changeset Structure Template

```xml
<changeSet author='[AUTHOR]' id='[DATE]_[TIME]'>
    <comment>[JIRA_ID] : [DESCRIPTION]</comment>
    <sql>
        <![CDATA[
            [SQL_STATEMENTS]
        ]]>
    </sql>
    <rollback>
        <sql>
            <![CDATA[
                [ROLLBACK_SQL_STATEMENTS]
            ]]>
        </sql>
    </rollback>
</changeSet>
<changeSet author='[AUTHOR]' id='[DATE]_[TIME]_tag'>
    <tagDatabase tag='[RELEASE_VERSION]_[DATE]_[TIME]' />
</changeSet>
```

## Naming Conventions

### Author Format
- Use format: `firstname.lastname` (lowercase with dot separator)
- Examples: `john.doe`, `jane.smith`, `alex.johnson`

### ID Format
- Primary changeset: `[DATE]_[TIME]` 
- Tag changeset: `[DATE]_[TIME]_tag`
- Date format: `DDMmmYYYY` (e.g., `07May2025`)
- Time format: `HH:MM:SS` (e.g., `14:45:30`)

### Comment Format
- Pattern: `[JIRA_ID] : [Description]`
- Example: `SER-12345 : Adding new column to users table`

### Tag Format
- Pattern: `[RELEASE_VERSION]_[DATE]_[TIME]`
- Example: `12.3.3_07May2025_14:45:30`

## SQL Guidelines

### CDATA Usage
- Always wrap SQL in `<![CDATA[` and `]]>` tags
- Maintain proper indentation within CDATA blocks

### Common Operations

#### ALTER TABLE (Add Column)
```sql
<sql>
    <![CDATA[
        ALTER TABLE tablename ADD COLUMN columnname datatype DEFAULT defaultvalue;
    ]]>
</sql>
<rollback>
    <sql>
        <![CDATA[
            ALTER TABLE tablename DROP COLUMN columnname;
        ]]>
    </sql>
</rollback>
```

#### INSERT INTO systemconfigurations
```sql
<sql>
    <![CDATA[
        INSERT INTO systemconfigurations (CONFIGKEY, CONFIGVALUE, VALUETYPE, SUBSYSTEMINDEX, CONFIGGROUP, DESCRIPTION, DISABLED, WhoCanUpdate) 
        VALUES ('key', 'value', 'text', '1', 'Group', 'Description', '0', '0');
    ]]>
</sql>
<rollback>
    <sql>
        <![CDATA[
            DELETE FROM systemconfigurations WHERE CONFIGKEY = 'key' AND CONFIGGROUP = 'Group';
        ]]>
    </sql>
</rollback>
```

#### UPDATE TABLE
```sql
<sql>
    <![CDATA[
        UPDATE tablename SET columnname = 'newvalue' WHERE condition;
    ]]>
</sql>
<rollback>
    <sql>
        <![CDATA[
            UPDATE tablename SET columnname = 'oldvalue' WHERE condition;
        ]]>
    </sql>
</rollback>
```

#### CREATE TABLE
```sql
<sql>
    <![CDATA[
        CREATE TABLE tablename (
            id INT PRIMARY KEY AUTO_INCREMENT,
            column1 VARCHAR(255),
            column2 DATETIME
        );
    ]]>
</sql>
<rollback>
    <sql>
        <![CDATA[
            DROP TABLE IF EXISTS tablename;
        ]]>
    </sql>
</rollback>
```

#### INSERT INTO sqlquery
```sql
<sql>
    <![CDATA[
        INSERT INTO sqlquery (QUERYID, SQLQUERY, DATABASETYPE, DESCRIPTION) 
        VALUES ('QUERY.ID', 'SELECT * FROM table WHERE condition', 'ALL', 'Description');
    ]]>
</sql>
<rollback>
    <sql>
        <![CDATA[
            DELETE FROM sqlquery WHERE QUERYID = 'QUERY.ID';
        ]]>
    </sql>
</rollback>
```

#### INSERT INTO operationsevent
```sql
<sql>
    <![CDATA[
        INSERT INTO operationsevent (COMMANDNAME, DISPLAYEVENTNAME, FIELDSUPDATED, ENTITYCLASS, ALLOWINSERT, ROLLBACKSUPPORTED, OPERATIONHISTORYSUPPORTED, RELATIVE) 
        VALUES ('operationName', 'Display Name', 'field1,field2', 'com.alepo.model.Entity', '0', '0', '1', '0');
    ]]>
</sql>
<rollback>
    <sql>
        <![CDATA[
            DELETE FROM operationsevent WHERE COMMANDNAME = 'operationName';
        ]]>
    </sql>
</rollback>
```

## Rollback Rules

### General Principles
1. **Reversibility**: Every changeset must have a corresponding rollback
2. **Order**: Rollback operations should reverse the original operation
3. **Safety**: Use `IF EXISTS` clauses where appropriate
4. **Data Preservation**: Be cautious with DELETE operations

### Common Rollback Patterns
- `ADD COLUMN` → `DROP COLUMN`
- `CREATE TABLE` → `DROP TABLE IF EXISTS`
- `INSERT` → `DELETE WHERE [specific conditions]`
- `UPDATE` → `UPDATE` with original values
- `CREATE INDEX` → `DROP INDEX IF EXISTS`

## Best Practices

### 1. Information Gathering
When user provides a change request, ask for missing information:
```
I need the following information to create the changeset:
- Author name: [if not provided]
- Jira ID: [if not provided] 
- Release version: [if not provided]
```

### 2. Comment Generation
Generate meaningful comments from the provided information:
- Include Jira ID at the beginning
- Use descriptive action words
- Be specific about what's being changed

### 3. Automatic Rollback Generation
For common operations, automatically generate appropriate rollbacks:
- Analyze the SQL operation type
- Create the inverse operation
- Include safety checks where needed

### 4. Validation Checks
Before generating changeset:
- Ensure all required fields are present
- Validate SQL syntax basics
- Check for proper table/column naming conventions
- Verify rollback completeness

### 5. Date and Time
Use the current date and time stamp if not provided

## Example Generation Process

When user says: "Add a new column 'email' to users table"

**Ask for missing info:**
- "What's your author name?"
- "What's the Jira ID for this change?"
- "What release version is this for?"

**Generate changeset:**
```xml
<changeSet author='john.doe' id='07May2025_14:45:30'>
    <comment>SER-12345 : Adding email column to users table</comment>
    <sql>
        <![CDATA[
            ALTER TABLE users ADD COLUMN email VARCHAR(255) NULL DEFAULT NULL;
        ]]>
    </sql>
    <rollback>
        <sql>
            <![CDATA[
                ALTER TABLE users DROP COLUMN email;
            ]]>
        </sql>
    </rollback>
</changeSet>
<changeSet author='john.doe' id='07May2025_14:45:30_tag'>
    <tagDatabase tag='12.3.3_07May2025_14:45:30' />
</changeSet>
```

## Error Prevention

### Common Mistakes to Avoid
1. Missing CDATA tags
2. Incorrect author format
3. Missing rollback statements
4. Improper date/time format
5. Missing tag changeset
6. Incomplete rollback logic

### Quality Checks
- Ensure XML is well-formed
- Verify all placeholders are replaced
- Check rollback logic completeness
- Validate against existing patterns
- Test rollback safety

## Special Cases

### Triggers
```sql
<sql endDelimiter="GO" stripComments="true">
    <![CDATA[
        GO
        CREATE TRIGGER trigger_name BEFORE INSERT ON table_name
        FOR EACH ROW
        BEGIN
            -- trigger logic
        END
        GO
    ]]>
</sql>
<rollback>
    <sql>
        <![CDATA[
            DROP TRIGGER IF EXISTS trigger_name;
        ]]>
    </sql>
</rollback>
```

### Multiple SQL Statements
Use semicolons to separate statements within CDATA, ensure rollback handles all changes in reverse order.

### Data Migration
Be extra careful with rollbacks when migrating data - consider backup strategies or data preservation methods.
