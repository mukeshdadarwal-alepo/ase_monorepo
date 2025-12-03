# Wintersky Theme

A comprehensive Liferay 7.4+ compatible theme module providing the primary user interface foundation for the Alepo Service Enabler platform with dark/light theme support and extensive customization options.

![Liferay Version](https://img.shields.io/badge/Liferay-7.4.2-blue)
![Java Version](https://img.shields.io/badge/Java-11-orange)

**Module Type:** Web Layer - Theme Module

## Module Overview

The Wintersky Theme is a custom Liferay theme that serves as the visual foundation for the entire Alepo Service Enabler (ASE) platform. It provides a modern, responsive user interface with support for multiple color schemes, dark/light mode toggling, and extensive customization options. The theme integrates seamlessly with Liferay's Clay design system while adding Alepo-specific components and styling.

This theme module is essential for maintaining a consistent look and feel across all ASE modules, providing standardized styling for forms, data tables, navigation, and other UI components. It implements a sophisticated theming system with CSS custom properties, allowing for easy customization and white-labeling capabilities.

## Module Features

- **Dark/Light Theme Toggle**: Dynamic theme switching with cookie-based persistence
- **Multiple Color Schemes**: Pre-configured color schemes (Default, Dark, Light, Red, STC)
- **Responsive Design**: Mobile-friendly layouts with adaptive navigation
- **AJAX Loading Indicators**: Global loading state management for better UX
- **Enhanced Form Styling**: Automatic Bootstrap class application and validation
- **Multi-level Navigation**: Support for up to 4 levels of dropdown menus
- **Date/Time Picker Integration**: Conditional rendering based on system configuration
- **Custom Modal Sizes**: Pre-defined modal dimensions for various use cases
- **RTL Support**: Full right-to-left language support
- **Dynamic Logo Management**: Automatic logo switching for dark/light themes

## Architecture & Components

### Theme Structure

```
wintersky-theme/
├── src/
│   ├── css/                     # SCSS styling files
│   │   ├── ase/                # Alepo-specific styles
│   │   │   ├── _alp-custom.scss
│   │   │   ├── _crudform.scss
│   │   │   └── _form-validation.scss
│   │   ├── _clay_variables.scss # Clay framework variables
│   │   ├── _custom.scss        # Custom theme styles
│   │   └── main.scss          # Main SCSS entry point
│   ├── js/                     # JavaScript functionality
│   │   └── main.js            # Core theme JavaScript
│   ├── templates/              # FreeMarker templates
│   │   ├── init.ftl           # Theme initialization
│   │   ├── init_custom.ftl    # Custom settings
│   │   ├── navigation.ftl     # Navigation structure
│   │   ├── portal_normal.ftl  # Main page template
│   │   └── portal_pop_up.ftl  # Popup template
│   └── WEB-INF/               # Theme configuration
│       ├── liferay-look-and-feel.xml
│       └── liferay-plugin-package.properties
└── build.gradle               # Build configuration
```

### Key Components

1. **Theme Templates (FreeMarker)**
   - `portal_normal.ftl`: Main page layout with header, content area, and footer
   - `navigation.ftl`: Multi-level navigation menu implementation
   - `init_custom.ftl`: Theme settings and configuration initialization

2. **JavaScript Components**
   - Global AJAX loader management
   - Theme toggle functionality
   - Date/time picker initialization
   - Bootstrap navbar enhancements
   - Form validation setup

3. **SCSS Architecture**
   - Modular component styling
   - CSS custom properties for theming
   - Clay framework integration
   - Alepo-specific customizations

## Frontend Components

### JavaScript Functionality

#### AJAX Loader
```javascript
// Show loader before AJAX request
$(document).ajaxStart(function() {
    $('#ajaxLoaderBackdrop').fadeIn(200);
});

// Hide loader after AJAX request completes
$(document).ajaxStop(function() {
    $('#ajaxLoaderBackdrop').fadeOut(200);
});
```

#### Dark/Light Theme Toggle
```javascript
function updateTheme(isDark) {
    if (isDark) {
        $("#toggle-color use").attr("href", "/o/wintersky-theme/images/clay/icons.svg#sun");
        applyColor('moon');
    } else {
        $("#toggle-color use").attr("href", "/o/wintersky-theme/images/clay/icons.svg#moon");
        applyColor('sun');
    }
    loadLogo(isDark);
    document.cookie = "darkTheme=" + isDark + ";path=/;";
}
```

#### Date/Time Picker Configuration
```javascript
// Check if globalTimeFormat is available
var hasTimeFormat = typeof globalTimeFormat !== 'undefined' && globalTimeFormat !== null && globalTimeFormat !== '';

if (hasTimeFormat) {
    // DateTime picker with time support
    jQuery(".dateTime").datetimepicker({
        showButtonPanel: true,
        dateFormat: calendarDateFormat,
        // ... includes hour/minute/second selection
    });
} else {
    // Date picker only (no time)
    jQuery(".dateTime").datepicker({
        showButtonPanel: true,
        dateFormat: calendarDateFormat,
        // ... date only functionality
    });
}
```

### CSS Components

#### Custom Modal Sizes
```scss
.alp-modal-sm-vertical {
    height: 600px !important;
    width: 450px !important;
}

.alp-modal-md-vertical {
    height: 750px !important;
    width: 600px !important;
}

.alp-modal-lg-vertical {
    height: 1000px !important;
    width: 750px !important;
}

.alp-modal-xl-vertical {
    height: 1300px !important;
    width: 750px !important;
}
```

#### Processing Indicator
```scss
.processing {
    background-position: 6px 50%;
    background-repeat: no-repeat;
    padding-left: 30px;
    border-radius: 0.25rem;
    display: block;
    font-size: 0.875rem;
    margin-bottom: 1rem;
    padding: 1.03125rem 1rem;
}
```

## Implementation Details

### Theme Initialization

The theme initializes with several global configuration variables set in `portal_normal.ftl`:

```javascript
globalDateFormat = "dd-MMM-yyyy";
globalTimeFormat = "HH:mm:ss";
calendarDateFormat = "dd-M-yy";
toastTimeProperty = '${toastTimeProperty!""}';
```

### Color System

The theme implements a comprehensive color palette using CSS custom properties:

- **Alepo Colors**: `alepoColor50` through `alepoColor950`
- **Dark Theme Colors**: `alepo-dark100` through `alepo-dark950`
- **Bootstrap Theme Colors**: Primary, secondary, success, danger, warning, info

### Navigation System

The navigation template (`navigation.ftl`) supports:
- Up to 4 levels of nested menus
- Dynamic menu item generation from Liferay site structure
- Home logo as the first menu item
- User actions section with theme toggle, language selector, and user menu

### Form Enhancement

The theme automatically enhances Alepo form elements:

```javascript
// Apply Bootstrap form classes
jQuery('input[type=radio].alepo').parent().addClass('form-check form-check-inline');
jQuery('input[type=checkbox].alepo').parent().addClass('form-check');
jQuery('input[type=text].alepo, input[type=number].alepo, input[type=password].alepo, input[type=email].alepo, textarea.alepo, select.alepo')
    .addClass('form-control');
```

## User Interface & Workflows

### Theme Toggle Workflow
1. User clicks the moon/sun icon in the navigation bar
2. JavaScript updates the theme and saves preference to cookie
3. Logo automatically switches between light and dark variants
4. Page applies appropriate color scheme without reload

### Navigation Interaction
1. Desktop: Hover to reveal dropdown menus
2. Mobile: Click to toggle menu items
3. Third-level menus automatically adjust position to stay within viewport

### Form Validation
1. jQuery Validator initializes on page load
2. Custom validation rules applied (e.g., date range validation)
3. Error messages displayed inline with form fields
4. Alepo-specific styling applied to validation messages

## Usage Examples

### Applying Theme to a Liferay Site

The theme is automatically available after deployment and can be applied through:
1. Site Administration → Site Builder → Pages
2. Select "Theme" from the configuration menu
3. Choose "wintersky-theme" from available themes

### Using Custom Modal Sizes

```html
<!-- In JSP/FreeMarker -->
<div class="modal alp-modal-lg-vertical">
    <!-- Modal content -->
</div>
```

### Implementing Date Picker

```html
<!-- Date picker will be automatically initialized -->
<input type="text" class="dateTime" name="startDate" />
```

### Theme Toggle Integration

The theme toggle is automatically included in the navigation bar. No additional implementation needed.

## Dependencies

### Required Dependencies
- Liferay Portal 7.4.2+
- Clay CSS Framework (included with Liferay)
- jQuery (for DOM manipulation and validation)
- jQuery UI (for date/time pickers)
- Bootstrap 4.x (for component styling)
- Font Awesome 6.x (for icons)

### Build Dependencies
- Gradle 6.x+
- Liferay Theme Builder Plugin 2.0.15
- Node.js (for theme building process)

## Configuration

### Theme Settings (Configurable via Liferay UI)

```xml
<setting configurable="true" key="navigation-type" 
    options="fixed-navigation,static-navigation" 
    type="select" value="fixed-navigation" />
<setting configurable="true" key="show-footer" type="checkbox" value="true" />
<setting configurable="true" key="show-header" type="checkbox" value="true" />
<setting configurable="true" key="show-header-search" type="checkbox" value="true" />
```

### Color Schemes

The theme includes 5 pre-configured color schemes:
1. **Alepo Default** - Standard ASE color palette
2. **Dark** - Dark mode color scheme
3. **Light** - Light mode color scheme
4. **Red** - Red accent color scheme
5. **STC** - Custom STC branding

### Logo Configuration

Place custom logos in the theme's images directory:
- `logo-light.png` - Logo for light theme
- `logo-dark.png` - Logo for dark theme

## Development & Deployment

### Building the Theme

```bash
cd ase/
./gradlew modules:wintersky-theme:build
```

### Deploying the Theme

```bash
cd ase/
./gradlew modules:wintersky-theme:deploy
```

### Development Mode

For faster development iteration:

```bash
cd ase/modules/wintersky-theme
npm run build:watch
```

This will watch for changes and automatically rebuild CSS/JS assets.

### Environment-Specific Deployment

The theme supports environment-specific configurations through Liferay's standard deployment mechanisms. Logo paths and other settings can be configured per environment.

## Troubleshooting

### Common Issues

1. **Theme not appearing after deployment**
   - Check OSGi console for deployment status
   - Verify theme is active in Gogo shell
   - Clear browser cache

2. **Dark/Light toggle not working**
   - Check browser console for JavaScript errors
   - Verify cookie permissions in browser
   - Ensure jQuery is loaded before theme scripts

3. **Date picker not showing**
   - Verify jQuery UI is loaded
   - Check for JavaScript errors
   - Ensure proper class names on input elements

4. **Custom logos not loading**
   - Verify image paths in theme settings
   - Check file permissions
   - Ensure images are in correct format (PNG recommended)

### Debug Mode

Enable debug mode by adding to portal-ext.properties:
```properties
theme.css.fast.load=false
theme.images.fast.load=false
javascript.fast.load=false
```

## Best Practices

1. **CSS Customization**: Use `_custom.scss` for site-specific overrides
2. **JavaScript Extensions**: Add custom JS to separate files and include via theme
3. **Color Schemes**: Create new color schemes by extending existing ones
4. **Performance**: Minimize custom CSS/JS and leverage browser caching
5. **Accessibility**: Maintain WCAG 2.1 compliance when customizing

## Future Enhancements

- Additional pre-configured color schemes
- Enhanced mobile navigation patterns
- Performance optimizations for large datasets
- Extended animation options
- Advanced theming configuration UI