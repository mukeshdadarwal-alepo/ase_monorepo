# Alepo Theme Module

[![Liferay Version](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)](https://www.liferay.com)
[![Java Version](https://img.shields.io/badge/Java-11-orange.svg)](https://www.oracle.com/java/)

A comprehensive Liferay Theme Contributor module providing custom styling, UI enhancements, and interactive components for the Alepo Service Enabler (ASE) portal.

**Module Type:** Web Layer

## Module Overview

The alepo-theme module serves as a Liferay Theme Contributor that enhances the ASE portal's user interface with custom styling, JavaScript behaviors, and interactive components. It provides a consistent, modern UI experience across all portlets and pages in the system while offering advanced features like theme switching, DataTable customization, and enhanced form controls.

This module integrates seamlessly with the Liferay theme system, aggregating resources from the language module and providing a unified set of UI components that maintain visual consistency throughout the application. It addresses the need for a professional, user-friendly interface that supports both light and dark themes, responsive design, and extensive DataTable functionality.

## Module Features

- **Dark/Light Theme Switching**: Dynamic theme switching with localStorage persistence
- **DataTable Enhancements**: Advanced search, user preferences, and export capabilities
- **Custom Form Controls**: Enhanced date pickers, multi-select dropdowns, and validation
- **AJAX Utilities**: Comprehensive framework for asynchronous operations
- **Session Management**: Automatic session renewal and user status validation
- **Toast Notifications**: Modern notification system with customizable timing
- **Responsive Design**: Mobile-friendly layouts with flexible grid systems
- **Icon Library**: Extensive collection of UI icons for various actions
- **Modal Dialog Management**: Enhanced popup functionality with custom styling

## Architecture & Components

### Module-level Architecture

The module follows a standard Liferay Theme Contributor pattern with clear separation of concerns:

```
alepo-theme/
├── Configuration Layer (bnd.bnd, build.gradle)
├── Styling Layer (SCSS/CSS)
├── JavaScript Layer (utilities and components)
└── Presentation Layer (JSP templates)
```

### Key Components

1. **Theme Contributor Configuration**
   - OSGi bundle providing theme resources
   - Web context path: `/alepo-theme`
   - Aggregates language resources from `com.alepo.se.language`

2. **JavaScript Components**
   - `common.ajax.js`: Core utilities for AJAX, theme switching, and session management
   - `datatablePreferences.js`: DataTable preference management system
   - `advanced_search.js`: Enhanced search functionality for DataTables
   - `onload.js`: jQuery ready handlers and UI initialization

3. **Styling Architecture**
   - Modular SCSS structure with component-specific files
   - CSS variable-based theming for dynamic color switching
   - Responsive design patterns with flexible layouts

4. **JSP Templates**
   - `datatable_preference.jsp`: Server-side preference handling

## Frontend Components

### JSP Files and Their Purposes

- **datatable_preference.jsp**: Handles saving, loading, and clearing of DataTable user preferences including column visibility, search preferences, and column ordering.

### JavaScript Components and Functionality

#### Theme Management
The theme switching functionality allows users to toggle between light and dark modes:

```javascript
function applyColor(colorTheme) {
    const isLight = colorTheme !== 'moon';
    setTheme(!isLight);

    function applyStylesToDocument(doc) {
        if (!doc.body) return;

        const docBody = doc.body;
        const docRoot = doc.documentElement;

        // Apply class to body
        docBody.classList.toggle('sun', isLight);
        docBody.classList.toggle('moon', !isLight);

        // Apply styles with color mappings
        const colorMappings = {
            '--alepo-color50': [alepoColor50, alepoColor950],
            '--alepo-color100': [alepoColor100, alepoColor900],
            // ... more color mappings
        };
    }
}
```

#### DataTable Preferences
User-specific DataTable configurations are persisted per portlet:

```javascript
function applyPreferences(dtTable, entity){
    var hiddenColumnPref = entity.hiddenColumns.split(",");
    var aOColumns = dtTable.context[0].aoColumns;
    
    // Hide/show columns based on preferences
    for (var index = 0; index < aOColumns.length; index++) {
        var column = aOColumns[index];
        if (hiddenColumnPref.includes(column.sName) && column.sName !== "") {
            dtTable.column(index).visible(false, false);
        }
    }
}
```

### CSS Styling and Theming

The module uses a modular SCSS architecture:

```scss
// alepo-theme.scss
@import "bourbon";
@import "mixins";

@import "alepo-theme/body";
@import "alepo-theme/control_menu";
@import "alepo-theme/product_menu";
@import "alepo-theme/simulation_panel";
```

### Resource Handling and Asset Management

- **Images**: UI icons and graphics stored in `/images/` directory
- **Third-party Libraries**: jQuery UI, DataTables, Chosen, CodeMirror
- **Custom Resources**: Aggregated from multiple modules via OSGi configuration

## API Documentation

### AJAX Endpoints

The module provides utility functions for AJAX operations but doesn't expose direct endpoints. It facilitates communication with backend services through standardized patterns.

### JavaScript API

#### Form Submission
```javascript
makeAjaxSubmit(formId, doFormReset, extendSuccessAction, onSuccessCallBack, 
               onErrorCallBack, customMsgFlag, buttonsToDisable)
```

#### Modal Dialogs
```javascript
modalPopup(_title, _url, _width=450, _height=630, dialogId)
```

#### Theme Management
```javascript
applyColor(colorTheme)  // 'sun' for light, 'moon' for dark
getCurrentTheme()       // Returns current theme setting
```

## Implementation Details

### Working of Each File and Class

#### common.ajax.js
This is the core JavaScript file providing essential utilities:

1. **Theme Management**
   - `getCurrentTheme()`: Retrieves theme preference from localStorage
   - `setTheme()`: Persists theme preference
   - `applyColor()`: Applies theme colors to document and iframes
   - `applyStylesToIframe()`: Handles theme application to iframe content

2. **AJAX Utilities**
   - `makeAjaxSubmit()`: Handles form submission with validation and callbacks
   - `makeAjaxCall()`: Generic AJAX request handler
   - `modalPopup()`: Creates Liferay modal dialogs
   - `closePopup()`: Closes modal dialogs

3. **Session Management**
   - `checkUserLoggedStatus()`: Validates user session
   - `renewSession()`: Extends session timeout
   - `renewSessionPeriodically()`: Sets up automatic session renewal

4. **Notification System**
   - `showSuccessAlert()`: Displays success toast notifications
   - `showErrorAlert()`: Displays error toast notifications
   - `showWarningAlert()`: Displays warning toast notifications

5. **Utility Functions**
   - `formatDatetime()`: Date formatting utilities
   - `getSelectedValues()`: Multi-select value extraction
   - `blockUi()`/`unblockUi()`: UI blocking during operations

#### datatablePreferences.js
Manages DataTable user preferences:

1. **Preference Management**
   - `extendVisibility()`: Creates preference dialog
   - `applyPreferences()`: Applies saved preferences to DataTable
   - `savePreferences()`: Persists user preferences
   - `loadPreferences()`: Retrieves saved preferences
   - `clearPreferences()`: Resets to default settings

2. **UI Components**
   - Creates jQuery UI dialogs for preference management
   - Handles column visibility toggles
   - Manages search column preferences

#### Theme Implementation

The theme implementation uses CSS variables for dynamic color switching:

```javascript
const colorMappings = {
    '--alepo-color50': [alepoColor50, alepoColor950],
    '--alepo-color100': [alepoColor100, alepoColor900],
    '--alepo-color-black': [alepoColorBlack, alepoColorWhite],
    '--alepo-color-white': [alepoColorWhite, alepoColorBlack],
    '--nav-text-color': ['initial', '#fff'],
    '--alepo-background': [alepoColor50, 'var(--dark)']
};
```

This approach allows instant theme switching without page reload, applying to both the main document and any embedded iframes.

## User Interface & Workflows

### Theme Switching Workflow
1. User clicks theme toggle button
2. JavaScript captures the event and calls `applyColor()`
3. Theme preference is saved to localStorage
4. CSS variables are updated document-wide
5. Classes are toggled on body element
6. Theme persists across sessions

### DataTable Preference Workflow
1. User opens DataTable preferences dialog
2. Selects columns to show/hide
3. Configures search columns
4. Saves preferences
5. Preferences are stored per user, per portlet
6. Settings automatically apply on next visit

### Form Enhancement Workflow
1. Forms are enhanced on page load
2. Date pickers are initialized
3. Multi-select dropdowns are enhanced with Chosen
4. Validation rules are applied
5. AJAX submission is configured

## Usage Examples

### Theme Switching Integration
```javascript
// Initialize theme on page load
$(document).ready(function() {
    const currentTheme = getCurrentTheme();
    applyColor(currentTheme);
});

// Handle theme toggle button
$('#theme-toggle').click(function() {
    const newTheme = getCurrentTheme() === 'sun' ? 'moon' : 'sun';
    applyColor(newTheme);
});
```

### DataTable with Preferences
```javascript
// Initialize DataTable with preference support
var dataTable = $('#userTable').DataTable({
    // DataTable configuration
});

// Load and apply preferences
loadPreferences(tableId, portletId, plid, userId, function(preferences) {
    if (preferences) {
        applyPreferences(dataTable, preferences);
    }
});
```

### AJAX Form Submission
```javascript
// Setup form for AJAX submission
makeAjaxSubmit('userForm', true, 'refreshDataTable', 
    function(data) {
        // Success callback
        console.log('Form submitted successfully');
    },
    function(error) {
        // Error callback
        console.error('Form submission failed');
    },
    false,
    ['submitButton', 'saveButton']
);
```

### Modal Dialog Creation
```javascript
// Open a modal dialog
modalPopup(
    'Edit User',                    // Title
    '/user/edit?userId=123',       // URL
    800,                           // Width
    600,                           // Height
    'editUserDialog'               // Dialog ID
);
```

## Dependencies

### Module-specific Dependencies
- **com.liferay.css.builder** (3.0.2): CSS compilation and optimization
- **release.portal.api**: Liferay Portal API for theme integration

### Inter-module Dependencies
- **com.alepo.se.language**: Provides language resources and translations
- **ASE Administrator module**: Integration for DataTable preferences service

### Frontend Libraries
- **jQuery** (3.4.1): Core JavaScript library
- **jQuery UI** (1.12.1): UI components and interactions
- **DataTables** (1.10.16): Advanced table functionality
- **Chosen** (1.8.7): Select box enhancement
- **jQuery Validation** (1.11.0): Form validation
- **BlockUI** (2.70): UI blocking during operations
- **CodeMirror**: Code editor functionality
- **Multiselect**: Enhanced multi-select functionality

### Optional Dependencies
- **Font Awesome**: Icon library (referenced but not bundled)
- **PDF Export libraries**: For DataTable export functionality

## Configuration

### Module-specific Configuration

**OSGi Configuration (bnd.bnd)**:
```properties
Bundle-Name: Alepo Theme
Bundle-SymbolicName: com.alepo.se.theme
Bundle-Version: 12.3.3
Liferay-Theme-Contributor-Type: alepo-theme
Web-ContextPath: /alepo-theme
-liferay-aggregate-resource-bundles: \
    com.alepo.se.language
```

### Theme Configuration Options

1. **Color Variables**: Defined in JavaScript for dynamic theme switching
2. **Toast Notification Timing**: Configurable via `toastTimeProperty`
3. **Session Renewal Interval**: Set in `renewSessionPeriodically()`
4. **DataTable Export Options**: Configured per DataTable instance

### Environment-specific Settings

Theme behavior can be customized through:
- Browser localStorage for user preferences
- Liferay portal properties for system-wide settings
- JavaScript configuration objects for runtime customization

## Development & Deployment

### Module Build Process

Build and deploy the theme module:

```bash
cd ase/
./gradlew :modules:alepo-theme:build
./gradlew :modules:alepo-theme:deploy
```

### Asset Compilation

The CSS Builder automatically processes SCSS files during build:
1. SCSS files are compiled to CSS
2. CSS is optimized and minified
3. Resources are packaged into the OSGi bundle
4. Bundle is deployed to Liferay's module framework

### Development Workflow

1. Make changes to SCSS/JS files
2. Run build command to compile assets
3. Deploy to local Liferay instance
4. Test theme changes across different portlets
5. Verify theme persistence and preferences

### Deployment Considerations

- Ensure language module is deployed first
- Clear browser cache after theme updates
- Test theme switching in different browsers
- Verify DataTable preferences migration if schema changes

## Special Considerations

- **Browser Compatibility**: Tested with modern browsers supporting CSS variables
- **Performance**: Theme switching is instant without page reload
- **Accessibility**: Maintains contrast ratios in both light and dark themes
- **Mobile Responsiveness**: Fully responsive design with touch-friendly controls
- **Session Security**: Automatic session validation prevents unauthorized access

## Troubleshooting

Common issues and solutions:
1. **Theme not switching**: Clear localStorage and reload
2. **DataTable preferences not saving**: Check user permissions and database connectivity
3. **JavaScript errors**: Ensure all dependencies are loaded in correct order
4. **Styling issues**: Verify CSS compilation and browser cache
5. **Session timeouts**: Check session renewal configuration