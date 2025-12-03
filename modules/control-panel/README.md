# Control Panel Module

![Java 11](https://img.shields.io/badge/Java-11-orange.svg)
![Liferay 7.4.2](https://img.shields.io/badge/Liferay-7.4.2-blue.svg)

A Liferay portlet module that provides a custom control panel interface for managing color palette configurations within the Alepo Service Enabler (ASE) platform.

## Module Overview

The Control Panel module (`com.alepo.se.app.config`) is a specialized Liferay portlet that integrates with the Site Administration panel to provide administrators with a dedicated interface for managing color palette configurations. This module allows system administrators to define and update color schemes that can be used throughout the ASE platform for consistent UI theming.

### Key Purpose
- **Color Palette Management**: Provides a centralized interface for defining and updating color schemes
- **Site Administration Integration**: Seamlessly integrates with Liferay's Site Administration panel
- **System Configuration Interface**: Offers a user-friendly form for managing the `colorScheme` system configuration
- **Validation & Error Handling**: Ensures color palette data integrity with comprehensive validation

### Architecture Integration
This module extends Liferay's control panel functionality by creating a custom panel category and application within the Site Administration section. It interacts with the ASE administrator module to persist color palette configurations in the system configuration database.

## Module Features

### 🎨 Color Palette Configuration
- **Interactive Form Interface**: Provides a textarea-based form for entering color palette definitions
- **Real-time Validation**: Client-side and server-side validation for color palette format
- **System Configuration Persistence**: Stores color schemes in the ASE system configuration database

### 📋 Panel Integration
- **Custom Panel Category**: Creates a dedicated "Custom Color Palette" category in Site Administration
- **Panel Application**: Registers the color palette portlet within the custom category
- **Administrative Access**: Restricts access to power users and administrators

### ✅ Data Validation
- **Format Validation**: Validates color palette format with specific requirements
- **Hex Code Validation**: Ensures proper hex color code format (#RRGGBB)
- **Shade Completeness**: Validates presence of all required color shades (50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 950)
- **Error Reporting**: Provides detailed error messages for validation failures

### 🌐 Internationalization
- **Localized Labels**: Supports multiple languages through resource bundles
- **Success/Error Messages**: Localized user feedback messages
- **Category Naming**: Internationalized panel category labels

## Architecture & Components

### Core Classes

#### `ColorPalettePortlet.java`
The main portlet class that handles user interactions and color palette management.

**Key Responsibilities:**
- Renders the color palette configuration form
- Processes form submissions and validates input data
- Manages system configuration updates
- Handles error reporting and success messaging

**Key Methods:**
- `doView()`: Renders the configuration form with current color scheme
- `processAction()`: Handles form submission and validation
- `validateColorPaletteFormat()`: Validates color palette structure and format
- `createColorPalette()`: Creates or updates system configuration

#### `ColorPalettePanelApp.java`
Panel application that registers the portlet within Liferay's control panel framework.

**Configuration:**
```java
@Component(
    property = {
        "panel.app.order:Integer=100",
        "panel.category.key=" + ColorPalettePanelCategoryKeys.CONTROL_PANEL_CATEGORY
    },
    service = PanelApp.class
)
```

#### `ColorPalettePanelCategory.java`
Defines the custom panel category within Site Administration.

**Integration Point:**
```java
@Component(
    property = {
        "panel.category.key=" + PanelCategoryKeys.SITE_ADMINISTRATION,
        "panel.category.order:Integer=100"
    },
    service = PanelCategory.class
)
```

### Constants Classes

#### `ColorPalettePortletKeys.java`
Defines the portlet identifier constant:
```java
public static final String COLORPALETTE = "com_alepo_se_app_config_ColorPalettePortlet";
```

#### `ColorPalettePanelCategoryKeys.java`
Defines the panel category identifier:
```java
public static final String CONTROL_PANEL_CATEGORY = "ColorPalette";
```

### Data Flow

1. **User Access**: Administrator navigates to Site Administration → Custom Color Palette
2. **Configuration Loading**: System retrieves current `colorScheme` configuration value
3. **Form Rendering**: Portlet displays the color palette form with existing values
4. **Input Validation**: Both client-side and server-side validation of color format
5. **Configuration Update**: Valid input is persisted to system configuration database
6. **Feedback**: Success or error messages are displayed to the user

## Implementation Details

### Color Palette Format Validation

The module implements comprehensive validation for color palette definitions using regex patterns:

#### Color Name Pattern
```java
private static final Pattern COLOR_NAME_PATTERN = Pattern.compile("'([^']+)'\\s*:\\s*\\{");
```

#### Color Shade Pattern
```java
private static final Pattern COLOR_SHADE_PATTERN = Pattern.compile("'(\\d+)'\\s*:\\s*'(#[0-9a-fA-F]{6})'");
```

#### Required Shades
```java
private static final String[] REQUIRED_SHADES = {"50", "100", "200", "300", "400", "500", "600", "700", "800", "900", "950"};
```

### Validation Process

The `validateColorPaletteFormat()` method performs the following checks:

1. **Empty Input Check**: Ensures the palette definition is not null or empty
2. **Color Block Parsing**: Splits input into individual color definitions
3. **Color Name Validation**: Validates color name format using regex
4. **Shade Completeness**: Verifies all required shades are present
5. **Hex Code Validation**: Ensures proper hex color code format

### System Configuration Integration

The module integrates with the ASE administrator module to manage configurations:

#### Configuration Creation/Update
```java
SystemConfigurationsPK systemConfigurationsPK = new SystemConfigurationsPK();
long subSystemIndex = SubSystemsLocalServiceUtil.getSubSystemses(0, SubSystemsLocalServiceUtil.getSubSystemsesCount()).stream()
        .filter(subSystem -> "Admin".equals(subSystem.getSubSystemId())).map(SubSystems::getSubSystemIndex).findFirst().orElse(1l);
systemConfigurationsPK.setSubSystemIndex(subSystemIndex);
systemConfigurationsPK.setConfigGroup("Misc");
systemConfigurationsPK.setConfigKey("colorScheme");
```

#### Configuration Retrieval
```java
String colorScheme = ConfUtil.get("colorScheme");
renderRequest.setAttribute("colorSchemeValue", colorScheme);
```

### Error Handling Strategy

The module implements multiple layers of error handling:

1. **Client-Side Validation**: JavaScript validation for required fields
2. **Server-Side Validation**: Comprehensive format validation in Java
3. **Session Messages**: Success and error feedback using Liferay's session messaging
4. **Logging**: Detailed logging for debugging and monitoring

### Frontend Implementation

#### Form Structure
The JSP view provides a clean, user-friendly interface:

```jsp
<form id="alepo-systemconfiguration-form" name="<portlet:namespace/>fm" action="<portlet:actionURL />" method="POST">
    <div class="container-fluid">
        <div class="row px-4">
            <div class="col-sm-12 pb-2">
                <h3><liferay-ui:message key="Color Palette"/><font color="red">*</font></h3>
                <textarea class="mulsel-ht required" name="<portlet:namespace/>description" 
                         style="width: 550px;height: 325px;">${colorSchemeValue}</textarea>
                <div class="error-message" style="display:none; color:red; margin-top: 5px;">This field is required</div>
            </div>
            <div class="col-sm-12 pb-2">
                <input type="submit" class="btn btn-primary save-button" value="<liferay-ui:message key="UPDATE"/>" >
            </div>
        </div>
    </div>
</form>
```

#### JavaScript Validation
Client-side validation ensures immediate feedback:

```javascript
function validateForm() {
    if (!textarea.val().trim()) {
        textarea.addClass('is-invalid');
        errorMessage.show();
        return false;
    }
    textarea.removeClass('is-invalid');
    errorMessage.hide();
    return true;
}
```

## Usage Examples

### Basic Color Palette Definition

Expected format for color palette input:
```javascript
'primary': {
    '50': '#f0f9ff',
    '100': '#e0f2fe',
    '200': '#bae6fd',
    '300': '#7dd3fc',
    '400': '#38bdf8',
    '500': '#0ea5e9',
    '600': '#0284c7',
    '700': '#0369a1',
    '800': '#075985',
    '900': '#0c4a6e',
    '950': '#082f49'
},
'secondary': {
    '50': '#fafafa',
    '100': '#f4f4f5',
    '200': '#e4e4e7',
    '300': '#d4d4d8',
    '400': '#a1a1aa',
    '500': '#71717a',
    '600': '#52525b',
    '700': '#3f3f46',
    '800': '#27272a',
    '900': '#18181b',
    '950': '#09090b'
}
```

### Accessing Color Configuration

Other modules can access the stored color scheme:
```java
String colorScheme = ConfUtil.get("colorScheme");
```

### Validation Example

The validation process ensures proper format:
```java
// This will pass validation
String validPalette = "'primary': {'50': '#f0f9ff', '100': '#e0f2fe', ...}";

// This will fail validation
String invalidPalette = "'primary': {'50': 'blue', '100': '#invalid'}";
```

## Dependencies

### Core Dependencies
- **Liferay Portal API**: Core Liferay framework for portlet development
- **Administrator API**: ASE administrator module for system configuration management

### Maven/Gradle Dependencies
```gradle
dependencies {
    compileOnly group: "com.liferay.portal", name: "release.portal.api"
    compileOnly project(":modules:administrator:administrator-api")
    cssBuilder group: "com.liferay", name: "com.liferay.css.builder", version: "3.1.4"
}
```

### Inter-Module Dependencies
- **Administrator Module**: Required for system configuration management
  - `SubSystemsLocalServiceUtil`: For subsystem management
  - `SystemConfigurationsLocalServiceUtil`: For configuration persistence
  - `ConfUtil`: For configuration retrieval

### Liferay Framework Dependencies
- **Application List API**: For panel category and application registration
- **Portal Kernel**: For utilities, logging, and session management
- **Portlet API**: For portlet lifecycle management
- **MVC Portlet**: For model-view-controller architecture

## Configuration

### Portlet Configuration

The portlet is configured with the following properties:

```java
@Component(
    property = {
        "com.liferay.portlet.add-default-resource=true",
        "com.liferay.portlet.display-category=category.hidden",
        "com.liferay.portlet.header-portlet-css=/css/main.css",
        "com.liferay.portlet.layout-cacheable=true",
        "com.liferay.portlet.private-request-attributes=false",
        "com.liferay.portlet.private-session-attributes=false",
        "com.liferay.portlet.render-weight=50",
        "com.liferay.portlet.use-default-template=true",
        "javax.portlet.display-name=ColorPalette",
        "javax.portlet.expiration-cache=0",
        "javax.portlet.init-param.template-path=/",
        "javax.portlet.init-param.view-template=/view.jsp",
        "javax.portlet.name=" + ColorPalettePortletKeys.COLORPALETTE,
        "javax.portlet.resource-bundle=content.Language",
        "javax.portlet.security-role-ref=power-user,user"
    },
    service = Portlet.class
)
```

### Panel Category Configuration

The panel category is configured to appear in Site Administration:

```java
@Component(
    property = {
        "panel.category.key=" + PanelCategoryKeys.SITE_ADMINISTRATION,
        "panel.category.order:Integer=100"
    },
    service = PanelCategory.class
)
```

### Panel Application Configuration

The panel application is configured with specific ordering:

```java
@Component(
    property = {
        "panel.app.order:Integer=100",
        "panel.category.key=" + ColorPalettePanelCategoryKeys.CONTROL_PANEL_CATEGORY
    },
    service = PanelApp.class
)
```

### System Configuration

The module manages the following system configuration:
- **Config Group**: `Misc`
- **Config Key**: `colorScheme`
- **Sub System**: `Admin`
- **Value Type**: Text (color palette definition)

### Internationalization Configuration

Language properties are defined in `Language.properties`:
```properties
category.custom.label=Custom Color Palette
javax.portlet.title.com_alepo_se_app_config_ColorPalettePortlet=Color Palette
colorpalette.caption=Hello from ColorPalette!
```

### Security Configuration

The portlet is accessible to users with the following roles:
- **power-user**: Full access to color palette configuration
- **user**: Basic access (if granted through role permissions)

## Development & Deployment

### Building the Module

To build and deploy the control panel module:

```bash
cd ase/
./gradlew :modules:control-panel:build
```

### Deploying the Module

For development deployment:

```bash
./gradlew :modules:control-panel:deploy
```

### CSS Development

The module includes SCSS support for styling:

```bash
# CSS files are compiled automatically during build
./gradlew :modules:control-panel:buildCSS
```

### Testing the Module

1. **Access the Module**: Navigate to Site Administration → Custom Color Palette
2. **Test Validation**: Enter invalid color palette format to test validation
3. **Test Success Flow**: Enter valid color palette to test configuration update
4. **Verify Persistence**: Check that configurations are properly saved and retrieved

### Development Workflow

1. **Modify Code**: Make changes to Java classes or JSP files
2. **Build Module**: Run gradle build command
3. **Deploy Module**: Deploy to Liferay instance
4. **Test Changes**: Access the control panel to verify functionality
5. **Check Logs**: Review Liferay logs for any errors or warnings

### Debugging

Enable debug logging for the module:
```properties
# In Liferay's logging configuration
com.alepo.se.app.config.portlet.ColorPalettePortlet=DEBUG
```

### Module Structure for Development

```
control-panel/
├── bnd.bnd                           # OSGi bundle configuration
├── build.gradle                     # Build dependencies and configuration
└── src/main/
    ├── java/com/alepo/se/app/config/
    │   ├── application/list/         # Panel integration classes
    │   ├── constants/               # Constants and keys
    │   └── portlet/                # Main portlet implementation
    └── resources/
        ├── META-INF/resources/      # Web resources (JSP, CSS)
        └── content/                # Language properties
```

This module provides a solid foundation for color palette management within the ASE platform and can be extended to support additional theming configurations as needed.