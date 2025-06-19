# Alepo Portal Extension Web Module

![Java](https://img.shields.io/badge/Java-11-orange)
![Liferay](https://img.shields.io/badge/Liferay-7.4.2-blue)

**Module Type:** Web Layer - OSGi Fragment Bundle

## Module Overview

The `portal-extension-web` module is an OSGi fragment bundle that extends Liferay's Announcements portlet functionality within the Alepo Service Enabler (ASE) architecture. This module overrides and customizes the standard Liferay announcements UI components to provide enhanced functionality specifically tailored for the Alepo platform.

This fragment module attaches to the `com.liferay.announcements.web` host bundle, allowing seamless override of JSP files and resources without modifying the original Liferay code. The module implements role-based access control enhancements, custom UI styling, and administrator-specific functionality for managing announcements across the ASE platform.

## Module Features

- **JSP Override Mechanism**: Complete override of Liferay's announcements portlet views
- **Enhanced Role-Based Access Control**: Custom logic for Administrator and Co-Admin roles
- **Alepo-Styled UI Components**: Consistent styling with ASE platform design patterns
- **Administrative Enhancements**: Extended functionality for system administrators
- **Custom Scope Management**: Enhanced distribution scope selection for announcements
- **Responsive Design**: Mobile-friendly announcement display and management

## Architecture & Components

### OSGi Fragment Architecture

The module follows Liferay's recommended OSGi fragment pattern for JSP overrides:

```
Fragment-Host: com.liferay.announcements.web;bundle-version="6.0.5"
Bundle-SymbolicName: com.alepo.se.liferay.jsp.override
```

This configuration allows the module to:
- Override specific JSP files from the host bundle
- Maintain compatibility with Liferay updates
- Provide clean separation of customizations

### Component Structure

```
portal-extension-web/
├── bnd.bnd                    # OSGi fragment configuration
├── build.gradle              # Build configuration
├── gradle.properties         # Module-specific properties
└── src/main/resources/META-INF/resources/announcements/
    ├── configuration.jsp      # Portlet configuration interface
    ├── edit_entry.jsp        # Announcement creation/editing form
    ├── entry_select_scope.jspf # Scope selection component
    ├── view.jsp              # Main announcements display
    ├── view_entries.jspf     # Announcements listing logic
    └── view_entry.jsp        # Individual announcement display
```

## Frontend Components

### Main View Components

#### 1. Announcements Display (`view.jsp`)
The primary interface for displaying announcements with enhanced role-based controls:

```jsp
<%
boolean isCoAdmin = UserLocalServiceUtil.hasRoleUser(themeDisplay.getCompanyId(), "Co-Admin", themeDisplay.getUserId(), false);
%>
<c:if test="<%= PortletPermissionUtil.hasControlPanelAccessPermission(permissionChecker, scopeGroupId, AnnouncementsPortletKeys.ANNOUNCEMENTS_ADMIN) || isCoAdmin %>">
    <div class="btn-group float-right">
        <portlet:renderURL var="addEntryURL">
            <portlet:param name="mvcRenderCommandName" value="/announcements/edit_entry" />
            <portlet:param name="redirect" value="<%= currentURL %>" />
            <portlet:param name="alert" value="<%= String.valueOf(portletName.equals(AnnouncementsPortletKeys.ALERTS)) %>" />
        </portlet:renderURL>
        <div class="btn-group-item">
            <aui:button href="<%= addEntryURL %>" icon="icon-plus" value='<%= portletName.equals(AnnouncementsPortletKeys.ALERTS) ? "add-alert" : "Add" %>' />
        </div>
    </div>
</c:if>
```

#### 2. Enhanced Entries Listing (`view_entries.jspf`)
Advanced role-based filtering and scoping logic:

```jsp
try {
    List<Role> roles = RoleLocalServiceUtil.getRoles(1, "System Admin");
    List<Long> roleIdList = LongStream.of(themeDisplay.getUser().getRoleIds()).boxed().collect(Collectors.toList());
    boolean hasAdminRole = UserLocalServiceUtil.hasRoleUser(themeDisplay.getCompanyId(), "Administrator", themeDisplay.getUserId(), false);
    boolean hasCoAdminRole = UserLocalServiceUtil.hasRoleUser(themeDisplay.getCompanyId(), "Co-Admin", themeDisplay.getUserId(), false);
    if (hasAdminRole || hasCoAdminRole) {
        roleIdList.add(RoleLocalServiceUtil.getRole(themeDisplay.getCompanyId(), "Administrator").getRoleId());
        roleIdList.add(RoleLocalServiceUtil.getRole(themeDisplay.getCompanyId(), "Co-Admin").getRoleId());
        for (Role role : roles) {
            roleIdList.add(role.getRoleId());
        }
    }
    long[] roleIds = roleIdList.stream().mapToLong(l -> l).toArray();
    ClassName clazzName = ClassNameLocalServiceUtil.getClassName("com.liferay.portal.kernel.model.Role");
    scopes.put(clazzName.getClassNameId(), roleIds);
} catch (Exception e) {
}
```

#### 3. Configuration Interface (`configuration.jsp`)
Advanced portlet configuration with custom scope management:

```jsp
try {
    List<String> list = leftList.stream().map(item -> item.getKey()).collect(Collectors.toList());
    sitesString = String.join(",", list);
} catch (Exception e) {
    sitesString = String.valueOf(themeDisplay.getSiteGroupId());
}
try {
    List<Role> allRolesList = RoleLocalServiceUtil.getTypeRoles(1);
    List<String> roleIdList = allRolesList.stream().map(role -> String.valueOf(role.getRoleId()))
            .collect(Collectors.toList());
    rolesString = String.join(",", roleIdList);
} catch (Exception e) {
}
```

### User Interface Patterns

#### Alepo Design System Integration
The module implements consistent styling with the ASE platform:

```jsp
<div class="card">
    <div class="alepo-list-header card-header list-header-padding border-bottom card-border-color">
        <div class="row">
            <div class="col-4 generic-text-color list-header-align">
                <liferay-ui:message key="ANNOUNCEMENTS" />
            </div>
            <div class="col actions list-button-padding">
                <!-- Action buttons -->
            </div>
        </div>
    </div>
    <div class="alepo-card-body card-body p-0 card-border-color">
        <!-- Content area -->
    </div>
</div>
```

#### Enhanced Entry Display
Individual announcement rendering with improved typography and user information:

```jsp
<div class="entry-content text-gray">
    <%= entry.getContent() %>
</div>
<div class="entry-user-display-text pb-2" title="<%= userDisplayText %>">
   - <label class="username-text" > <%= PortalUtil.getUserName(entry) %> </label>, <label class="text-gray"><%= Time.getRelativeTimeDescription(entry.getDisplayDate(), locale, timeZone, announcementsDisplayContext.getDateFormatDate()) %> </label>
</div>
```

## Portlet Configuration

### OSGi Fragment Configuration (`bnd.bnd`)

```properties
Bundle-Name: Alepo Portal Extension
Bundle-Description: JSP to override the liferay functionality
Bundle-SymbolicName: com.alepo.se.liferay.jsp.override
Bundle-Version: 12.3.2
Fragment-Host: com.liferay.announcements.web;bundle-version="6.0.5"
-sources: true
```

### Build Configuration (`gradle.properties`)

```properties
compile.jsp.include=false
```

This configuration prevents JSP compilation issues during the build process.

## Implementation Details

### Role-Based Access Control Enhancement

The module extends Liferay's standard role checking with custom logic for ASE-specific roles:

1. **Administrator Role Verification**: Checks for both standard Administrator and custom Co-Admin roles
2. **System Admin Role Integration**: Special handling for System Admin role distribution
3. **Dynamic Role Assignment**: Runtime role ID collection for enhanced scoping

### Custom Scope Management

Enhanced distribution scope selection allows administrators to:

- Target specific roles including System Admin
- Manage site-wide announcements with improved filtering
- Control organization and user group visibility
- Implement role-based announcement distribution

### JavaScript Enhancements

Custom JavaScript functionality for improved user experience:

```javascript
function <portlet:namespace />markEntry(entryId) {
    Liferay.Service(
        '/announcementsflag/add-flag',
        {
            entryId: entryId,
            value: <%= AnnouncementsFlagConstants.HIDDEN %>,
        },
        Liferay.Portlet.refresh.bind(
            Liferay.Portlet,
            '#p_p_id<portlet:namespace />'
        )
    );
}
```

### UI Customizations

The module implements several UI improvements:

1. **Pencil Icon Hiding**: Removes edit pencils for cleaner interface
2. **Input Container Fixes**: Resolves disabled input container issues
3. **Enhanced Styling**: Applies ASE-consistent design patterns

## User Interface & Workflows

### Administrator Workflow

1. **Access Control**: Only users with Administrator or Co-Admin roles can create announcements
2. **Scope Selection**: Enhanced scope selection including System Admin role targeting
3. **Content Creation**: Rich text editor with validation and preview capabilities
4. **Distribution Management**: Comprehensive audience targeting options

### End User Experience

1. **Responsive Display**: Mobile-friendly announcement viewing
2. **Role-Based Filtering**: Users see only relevant announcements based on their roles
3. **Interactive Elements**: Mark as read/unread functionality
4. **Search and Pagination**: Built-in search capabilities with paginated results

## Usage Examples

### Basic Deployment

Deploy the module to override Liferay's announcements functionality:

```bash
cd ase/
./gradlew :modules:portal-extension-web:deploy
```

### Role-Based Announcement Creation

Administrators can create targeted announcements:

1. Navigate to the Announcements portlet
2. Click "Add" (visible only to Admin/Co-Admin users)
3. Select distribution scope including System Admin role
4. Configure display dates and priority
5. Publish to targeted audience

### Configuration Management

Access enhanced configuration options through the portlet preferences:

1. Click the portlet configuration gear icon
2. Navigate to "Display Settings" for pagination control
3. Use "Announcements Displayed" section for scope customization
4. Configure role-based distribution preferences

## Dependencies

### Core Dependencies

- **Liferay Portal**: 7.4.2 DXP
- **OSGi Framework**: For fragment bundle management
- **Java**: Version 11

### Fragment Host Dependency

- **com.liferay.announcements.web**: Version 6.0.5 (host bundle)

### Frontend Dependencies

- **AUI (Alloy UI)**: Liferay's UI framework
- **jQuery**: For DOM manipulation and event handling
- **Liferay Frontend**: For component styling and responsive design

## Configuration

### Module-Specific Settings

The module can be configured through:

1. **Portlet Preferences**: Runtime configuration through the portlet interface
2. **Role Assignments**: Database-level role configuration for access control
3. **CSS Styling**: Customizable through Liferay themes

### Environment Integration

- **Development**: Automatic hot deployment during development
- **Production**: Standard OSGi bundle deployment process
- **Multi-tenant**: Full support for Liferay's company-scoped announcements

## Development & Deployment

### Build Process

```bash
# Navigate to the ASE project root
cd ase/

# Build the portal extension module
./gradlew :modules:portal-extension-web:build

# Deploy to Liferay instance
./gradlew :modules:portal-extension-web:deploy
```

### Development Workflow

1. **JSP Modification**: Edit JSP files in `src/main/resources/META-INF/resources/announcements/`
2. **Hot Deployment**: Changes are automatically deployed during development
3. **Testing**: Verify functionality in Liferay portal environment
4. **Production Deployment**: Include in distribution bundle for production deployment

### Fragment Bundle Lifecycle

1. **Bundle Resolution**: OSGi resolves fragment against host bundle
2. **Resource Override**: JSP files override host bundle resources
3. **Runtime Integration**: Seamless integration with Liferay portlet framework
4. **Update Management**: Compatible with Liferay version updates

---

**Note**: This module requires the Liferay Announcements Web bundle to be installed and active. The fragment bundle will not function without its host bundle dependency.