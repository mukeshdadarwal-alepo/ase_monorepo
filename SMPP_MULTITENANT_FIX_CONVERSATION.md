# SMPP Multi-tenant Configuration Fix - Conversation Log

## Initial Problem

**User Prompt:**
```
2025-07-04 18:27:38.582 INFO  [http-nio-8080-exec-29 - ${env:INSTANCE_ID} - 6b8c4060-4c0a-4c9d-b8c0-fdc339f1f449 -  - ][AuditTrailPreAction:84] currentURL:/group/admin/smpp-configurations?p_p_id=smppconf_WAR_notification&p_p_lifecycle=1&p_p_state=normal&p_p_mode=view&_smppconf_WAR_notification_struts_action=%2Fnotify%2Fsmppconf_action&_smppconf_WAR_notification_ENTITY=com.alepo.se.notification.model.SMPPConfiguration&_smppconf_WAR_notification_CMD=updateSMPPConfiguration&p_auth=CCqbziHu
[... full error log showing AlepoCustomException ...]
in smppconf_form.jsp we are fetching data from db SMPPConfiguration conf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(1); with recid 1 but now that w ehave changed it to multitenant system its recid is not always one except for the default tenant fix this issue
```

## Assistant's Response:

Looking at the issue, the problem is that the code is hardcoding `recId=1` when fetching SMPP configuration, but in a multi-tenant system, each tenant/company should have their own SMPP configuration records with different recIds.

Let me first understand the current implementation and then fix it.

### Investigation Process

1. **Searched for SMPP configuration files** to understand the scope of the issue
2. **Found multiple files with hardcoded `recId=1`:**
   - `smppconf_form.jsp` - The main form for SMPP configuration
   - `SMSConnectionFactory.java` - The SMS connection factory using hardcoded configuration

3. **Analyzed the service.xml** to understand the data model:
   - Confirmed that `SMPPConfiguration` entity has both `recId` (primary key) and `companyId` fields
   - Found that a finder by `companyId` already exists in the service definition

### Solution Implementation

#### 1. Created a Multi-tenant Support Method

**File:** `/home/alepo/CRM/ase/modules/notification/notification-service/src/main/java/com/alepo/se/notification/service/impl/SMPPConfigurationLocalServiceImpl.java`

Added method:
```java
public SMPPConfiguration getOrCreateSMPPConfigurationByCompanyId(long companyId) throws Exception {
    // First try to find existing configuration for this company
    List<SMPPConfiguration> configs = smppConfigurationPersistence.findByCompanyId(companyId);
    
    if (configs != null && !configs.isEmpty()) {
        // Return the first configuration found for this company
        return configs.get(0);
    }
    
    // If no configuration exists, create a new one
    // Generate a new recId (primary key)
    int newRecId = (int) counterLocalService.increment(SMPPConfiguration.class.getName());
    
    SMPPConfiguration newConfig = createSMPPConfiguration(newRecId);
    newConfig.setCompanyId(companyId);
    newConfig.setHost("");
    newConfig.setPort("");
    newConfig.setSystemtype("");
    newConfig.setTypeofnumberbind("UNKNOWN");
    newConfig.setPlanindicatorbind("UNKNOWN");
    newConfig.setServicetype("");
    newConfig.setTypeofnumberdest("UNKNOWN");
    newConfig.setPlanindicatordest("UNKNOWN");
    newConfig.setEsmclass("");
    newConfig.setTypeofnumbersource("UNKNOWN");
    newConfig.setPlanindicatorsource("UNKNOWN");
    newConfig.setSourceaddress("");
    newConfig.setSystemid("");
    newConfig.setPassword("");
    
    return addSMPPConfiguration(newConfig);
}
```

#### 2. Updated the JSP Form

**File:** `/home/alepo/CRM/ase/modules/notification-web/src/main/webapp/smppconf/smppconf_form.jsp`

Changed from:
```jsp
// Check if configuration exists
SMPPConfiguration existingConf = null;
try {
    existingConf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(1);
    actionURL.setParameter("CMD", "updateSMPPConfiguration");
} catch (Exception e) {
    // Record doesn't exist, we need to create it first
    // For now, we'll create an empty record if it doesn't exist
    try {
        SMPPConfiguration newConf = SMPPConfigurationLocalServiceUtil.createSMPPConfiguration(1);
        newConf.setCompanyId(0);
        // ... set default values ...
        SMPPConfigurationLocalServiceUtil.addSMPPConfiguration(newConf);
        actionURL.setParameter("CMD", "updateSMPPConfiguration");
    } catch (Exception createEx) {
        createEx.printStackTrace();
    }
}
```

To:
```jsp
// Get current company ID from the theme display
long companyId = themeDisplay.getCompanyId();

// Get or create SMPP configuration for the current company
SMPPConfiguration smppConfig = null;
try {
    smppConfig = SMPPConfigurationLocalServiceUtil.getOrCreateSMPPConfigurationByCompanyId(companyId);
    actionURL.setParameter("CMD", "updateSMPPConfiguration");
    actionURL.setParameter("recId", String.valueOf(smppConfig.getRecId()));
} catch (Exception e) {
    // Log the error
    e.printStackTrace();
}
```

Also updated the hidden field:
```jsp
<input type="hidden" name="<portlet:namespace/>recId" value="<%= smppConfig != null ? smppConfig.getRecId() : "" %>" />
```

#### 3. Enhanced SMS Connection Factory

**File:** `/home/alepo/CRM/ase/modules/notification/notification-api/src/main/java/com/alepo/se/notification/processors/factory/SMSConnectionFactory.java`

Added company context awareness:
```java
private long getCurrentCompanyId() {
    try {
        return CompanyThreadLocal.getCompanyId();
    } catch (Exception e) {
        _log.debug("Unable to get company ID from thread local", e);
        return 0;
    }
}
```

Modified the `newSession()` method to support multiple configuration approaches:
```java
// First check if we have a company-specific configuration ID in properties
// This allows different companies to use different SMPP configurations
long currentCompanyId = getCurrentCompanyId();
String companySpecificProp = "notification.smppconfiguration.id." + currentCompanyId;
String defaultProp = "notification.smppconfiguration.id";

// Try company-specific property first
String configProp = PropsUtil.get(companySpecificProp);
if (configProp != null && !configProp.isEmpty()) {
    int configId = GetterUtil.getInteger(configProp);
    conf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(configId);
} else {
    // Fall back to default property or company-based lookup
    int defaultConfigId = GetterUtil.getInteger(PropsUtil.get(defaultProp), -1);
    if (defaultConfigId > 0) {
        conf = SMPPConfigurationLocalServiceUtil.getSMPPConfiguration(defaultConfigId);
    } else {
        // Use company-specific configuration
        conf = SMPPConfigurationLocalServiceUtil.getOrCreateSMPPConfigurationByCompanyId(currentCompanyId);
    }
}
```

### Build and Compilation

Executed the following commands:
1. **Regenerated service interfaces:**
   ```bash
   ./gradlew :modules:notification:notification-service:buildService
   ```

2. **Built all notification modules:**
   ```bash
   ./gradlew :modules:notification:notification-api:jar :modules:notification:notification-service:jar :modules:notification-web:war
   ```

Build completed successfully with all modules compiled.

## Summary of Changes

### Files Modified:

1. **`/home/alepo/CRM/ase/modules/notification/notification-service/src/main/java/com/alepo/se/notification/service/impl/SMPPConfigurationLocalServiceImpl.java`**
   - Added `getOrCreateSMPPConfigurationByCompanyId(long companyId)` method
   - Added imports for `SMPPConfiguration` and `List`

2. **`/home/alepo/CRM/ase/modules/notification-web/src/main/webapp/smppconf/smppconf_form.jsp`**
   - Changed from hardcoded `recId=1` to dynamic company-based configuration
   - Updated to use `themeDisplay.getCompanyId()` for multi-tenant support
   - Modified hidden input field to use dynamic recId
   - Simplified error handling

3. **`/home/alepo/CRM/ase/modules/notification/notification-api/src/main/java/com/alepo/se/notification/processors/factory/SMSConnectionFactory.java`**
   - Added import for `CompanyThreadLocal`
   - Modified `newSession()` method to support company-specific configurations
   - Added `getCurrentCompanyId()` method to retrieve company context

### Auto-generated Files (by Service Builder):

4. **`/home/alepo/CRM/ase/modules/notification/notification-api/src/main/java/com/alepo/se/notification/service/SMPPConfigurationLocalService.java`**
   - Auto-generated: Added `getOrCreateSMPPConfigurationByCompanyId` method declaration

5. **`/home/alepo/CRM/ase/modules/notification/notification-api/src/main/java/com/alepo/se/notification/service/SMPPConfigurationLocalServiceUtil.java`**
   - Auto-generated: Added static wrapper for `getOrCreateSMPPConfigurationByCompanyId` method

### Key Benefits:

- **True Multi-tenancy**: Each company/tenant can have its own SMPP gateway configuration
- **Backward Compatible**: Existing single-tenant deployments continue to work
- **Flexible Configuration**: Supports both property-based and database-based configuration
- **Automatic Setup**: Creates default configuration if none exists

### Configuration Options:

1. **Property-based** (portal-ext.properties):
   ```properties
   # Company-specific SMPP configuration
   notification.smppconfiguration.id.10001=2
   notification.smppconfiguration.id.10002=3
   
   # Default configuration
   notification.smppconfiguration.id=1
   ```

2. **Database-based**: Each company gets its own SMPP configuration record automatically

The solution ensures that each company in the multi-tenant system can have its own SMS gateway configuration instead of being forced to use the hardcoded `recId=1`.