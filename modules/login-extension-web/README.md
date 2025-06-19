# Login Extension Web Module

[![Java](https://img.shields.io/badge/Java-11-blue.svg)](https://adoptopenjdk.net/)
[![Liferay](https://img.shields.io/badge/Liferay-7.4.2-orange.svg)](https://liferay.dev/)
[![Version](https://img.shields.io/badge/Version-12.3.1-green.svg)]()

**Module Type:** Web Layer - OSGi Fragment Bundle

## Module Overview

The Login Extension Web module is an OSGi fragment bundle that extends and customizes Liferay's default login functionality for the Alepo Service Enabler platform. As a fragment bundle, it overrides specific JSP files in Liferay's `com.liferay.login.web` bundle to provide enhanced login features, SSO integration, and customized user interface elements.

This module implements Liferay's recommended approach for JSP overrides using OSGi fragment modules, allowing seamless integration with Liferay's login portlet while maintaining upgrade compatibility and following best practices.

### Key Problem Solved

- **Custom Login Experience**: Provides branded login interface with dynamic logo switching
- **SSO Integration**: Enables single sign-on capabilities with Keycloak
- **Account Creation Control**: Configurable account creation based on system properties
- **Enhanced Security**: Custom authentication flow with license validation
- **Theme Integration**: Dynamic logo switching based on dark/light theme preferences

## Module Features

### Core Login Features
- **Custom Login Interface**: Enhanced login form with dynamic branding
- **Dynamic Logo Support**: Automatic switching between light and dark logos based on theme
- **SSO Integration**: Keycloak single sign-on support with fallback authentication
- **Account Creation Control**: Property-based enabling/disabling of account creation
- **License Validation**: Custom license expiration handling and messaging
- **Forgot Password Enhancement**: Extended password recovery with custom styling

### User Interface Components
- **Responsive Login Form**: Mobile-friendly login interface
- **Theme-Aware Branding**: Dynamic logo switching based on user preferences
- **Custom Navigation**: Modified navigation links based on system configuration
- **Enhanced Error Handling**: Custom error messages and user feedback
- **Anonymous Account Support**: Guest user account creation workflow

### Security Features
- **Authentication Flow**: Custom authentication with multiple validation layers
- **Session Management**: Enhanced session handling and security
- **CSRF Protection**: Built-in cross-site request forgery protection
- **Account Lockout**: Integration with Liferay's password policy lockout

## Architecture & Components

### Fragment Bundle Architecture
```
com.alepo.se.login.jsp.override (Fragment)
    ↓ extends
com.liferay.login.web (Host Bundle)
```

### JSP Override Structure
```
/META-INF/resources/
├── init-ext.jsp          # Extended initialization with custom properties
├── login.jsp             # Main login interface with SSO support
├── create_account.jsp    # Account creation with property-based control
├── forgot_password.jsp   # Password recovery with custom styling
├── login_redirect.jsp    # Post-login redirection and anonymous account handling
└── css/
    └── main.scss         # Custom login styling
```

### Key Components

#### Extended Initialization (`init-ext.jsp`)
- **Purpose**: Defines custom properties and configuration variables
- **Key Variables**:
  - `alepoStrangersAllowed`: Controls account creation availability
  - `keycloakEnabled`: Enables/disables SSO functionality

```jsp
<%
boolean alepoStrangersAllowed = GetterUtil.getBoolean(PropsUtil.get("alepo.company.security.strangers"), false);
boolean keycloakEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.sso.enabled"), false);
%>
```

#### Main Login Interface (`login.jsp`)
- **Dynamic Logo Management**: Theme-aware logo switching
- **SSO Integration**: Conditional SSO button rendering
- **Custom Authentication**: Enhanced error handling and validation

#### Account Creation (`create_account.jsp`)
- **Property-Based Control**: Account creation enabled/disabled based on configuration
- **Enhanced Validation**: Custom field validation and error messaging
- **Responsive Design**: Mobile-friendly form layout

## Frontend Components

### Dynamic Logo Management

The login interface implements sophisticated logo management that automatically switches between light and dark versions based on user theme preferences:

```jsp
<%
String logoLightPath = themeDisplay.getTheme().getSetting("light-logo");
String logoDarkPath = themeDisplay.getTheme().getSetting("dark-logo");
boolean isDarkTheme = GetterUtil.getBoolean(CookieKeys.getCookie(request, "darkTheme"), false);
%>
```

JavaScript implementation for dynamic logo switching:
```javascript
function loadLoginLogo(isDark) {
    var logoPath = isDark ?
        '<%= logoDarkPath %>' :
        '<%= logoLightPath %>';
    $('#loginLogo').attr('src', logoPath);
}
```

### SSO Integration

Conditional rendering of SSO authentication button based on system configuration:

```jsp
<c:if test="<%= keycloakEnabled %>">
    <aui:button-row>
        <aui:button type="button" style="width: 100% !important;" 
                    value="sign-in-with-sso" 
                    onclick="location.href='/c/portal/login'" />
    </aui:button-row>    
</c:if>
```

### Account Creation Control

Dynamic account creation availability based on system properties:

```jsp
<% if(alepoStrangersAllowed) {%>
    <!-- Account creation form -->
<%}else{%>
    <div class="alert alert-dismissible alert-danger" role="alert">
        <strong class="lead">Not Allowed:</strong> 
        <liferay-ui:message key="ACCOUNT_CREATION_NOT_ALLOWED"/>
    </div>  
<%}%>
```

### Navigation Control

JavaScript-based navigation link removal based on system configuration:

```javascript
<%if(!alepoStrangersAllowed){%>
    $('.login-container .navigation ul').children().each(function(){
        var navigationLink = $(this).children('a').attr('href');
        if(navigationLink.indexOf('create_account')>0){
            $(this).remove();
        }
    });
<%}%>
```

## Configuration

### Bundle Configuration (`bnd.bnd`)
```properties
Bundle-Name: Alepo Login Extension
Bundle-Description: JSP to override the liferay login functionality
Bundle-SymbolicName: com.alepo.se.login.jsp.override
Bundle-Version: 12.3.1
Fragment-Host: com.liferay.login.web;bundle-version="6.0.4"
```

### System Properties

#### Login Control Properties
- `alepo.company.security.strangers`: Enables/disables account creation (boolean)
- `alepo.sso.enabled`: Enables/disables SSO authentication (boolean)

#### Usage in portal-ext.properties
```properties
# Enable account creation
alepo.company.security.strangers=true

# Enable SSO authentication
alepo.sso.enabled=true
```

### Theme Configuration

#### Logo Configuration
Configure custom logos in theme settings:
- `light-logo`: Filename for light theme logo
- `dark-logo`: Filename for dark theme logo

Logos should be placed in the document library and referenced by filename.

## Implementation Details

### Fragment Bundle Pattern

This module implements the OSGi fragment bundle pattern to extend Liferay's login functionality:

1. **Fragment-Host Declaration**: Specifies `com.liferay.login.web` as the host bundle
2. **JSP Override**: Places custom JSP files in `/META-INF/resources/` to override host bundle JSPs
3. **Runtime Integration**: Fragment bundle content is merged with host bundle at runtime

### Authentication Flow

```
1. User accesses login page
   ↓
2. Dynamic logo loading based on theme
   ↓
3. Property-based feature availability check
   ↓
4. Form submission with enhanced validation
   ↓
5. Optional SSO redirection or standard authentication
   ↓
6. Post-login redirection handling
```

### Error Handling Strategy

The module implements comprehensive error handling for various authentication scenarios:

```jsp
<liferay-ui:error exception="<%= AuthException.class %>">
    <c:choose>
        <c:when test="<%=SessionMessages.contains(request, "license-expired")%>">
            <%
            String licenseExpired = (String) SessionMessages.get(request, "license-expired");
            %>
            <liferay-ui:message key="<%=HtmlUtil.escape(licenseExpired)%>" />
        </c:when>
        <c:otherwise>
            <liferay-ui:message key="authentication-failed" />
        </c:otherwise>
    </c:choose>
</liferay-ui:error>
```

### Anonymous Account Workflow

The module supports anonymous account creation for guest users:

```jsp
<portlet:actionURL name="/login/create_anonymous_account" var="updateIncompleteUserURL">
    <portlet:param name="mvcRenderCommandName" value="/login/create_anonymous_account" />
    <portlet:param name="<%= Constants.CMD %>" value="<%= Constants.UPDATE %>" />
    <portlet:param name="emailAddress" value="<%= emailAddress %>" />
</portlet:actionURL>
```

## User Interface & Workflows

### Primary User Workflows

#### Standard Login Workflow
1. User navigates to login page
2. System loads appropriate logo based on theme
3. User enters credentials
4. System validates authentication
5. Successful login redirects to dashboard
6. Failed login displays error messages

#### SSO Login Workflow (when enabled)
1. User clicks "Sign in with SSO" button
2. System redirects to SSO provider (Keycloak)
3. User authenticates with SSO provider
4. Successful authentication returns to portal
5. User is automatically logged in

#### Account Creation Workflow (when enabled)
1. User clicks "Create Account" link
2. System displays registration form
3. User fills required information
4. System validates input and creates account
5. Email verification sent if required
6. Account activated upon verification

#### Password Recovery Workflow
1. User clicks "Forgot Password" link
2. System displays email input form
3. User enters email address
4. System sends password reset link
5. User follows link to reset password

### Responsive Design Considerations

- **Mobile-First Approach**: Forms optimized for mobile devices
- **Touch-Friendly Elements**: Buttons and inputs sized for touch interaction
- **Flexible Layout**: Responsive grid system for various screen sizes
- **Accessible Navigation**: Clear navigation hierarchy and keyboard support

## Usage Examples

### Basic Login Form Integration

```jsp
<%@ include file="/init.jsp" %>

<div class="login-container">
    <aui:form action="<%= loginURL %>" method="post" name="loginForm">
        <aui:input name="login" type="text" value="<%= login %>" />
        <aui:input name="password" type="password" />
        <aui:button type="submit" value="sign-in" />
    </aui:form>
</div>
```

### Custom Logo Implementation

```jsp
<%
String logoPath = isDarkTheme ? logoDarkPath : logoLightPath;
%>
<img id="loginLogo" 
     src="<%= logoPath %>" 
     alt="<%= company.getName() %>" 
     height="65" />
```

### Property-Based Feature Control

```jsp
<c:if test="<%= keycloakEnabled %>">
    <div class="sso-section">
        <aui:button onclick="location.href='/c/portal/login'" 
                    value="sign-in-with-sso" />
    </div>
</c:if>
```

### JavaScript Theme Monitoring

```javascript
$(document).ready(function() {
    var cookieObserver = setInterval(function() {
        document.cookie.split(';').forEach(function(c) {
            if (c.trim().startsWith('darkTheme=')) {
                loadLoginLogo(c.trim().split('=')[1] === 'true');
            }
        });
    }, 1000);
});
```

## Dependencies

### Module Dependencies
- **Liferay Portal API**: Core portal functionality and utilities
- **JSP API**: JavaServer Pages processing
- **Administrator API**: Custom administrator module integration
- **Liferay Extension API**: Extended Liferay functionality

### Runtime Dependencies
- **Host Bundle**: `com.liferay.login.web` (version 6.0.4+)
- **Portal Runtime**: Liferay 7.4.2+
- **Theme Support**: Clay UI components and styling
- **JavaScript Libraries**: jQuery for enhanced interactivity

### Frontend Dependencies
- **Bourbon SCSS**: Sass mixin library for enhanced styling
- **Clay Components**: Liferay's design system components
- **AUI (AlloyUI)**: Liferay's UI framework
- **Lexicon Icons**: Icon system for consistent UI elements

## Development & Deployment

### Build Process

Build the login extension module:
```bash
cd ase/
./gradlew :modules:login-extension-web:build
```

### Deployment

Deploy to local Liferay instance:
```bash
cd ase/
./gradlew :modules:login-extension-web:deploy
```

### Development Workflow

1. **Modify JSP Files**: Edit JSP files in `/src/main/resources/META-INF/resources/`
2. **Update Styling**: Modify SCSS files in `/css/` directory
3. **Build Module**: Run Gradle build command
4. **Deploy**: Deploy to Liferay instance
5. **Test**: Verify functionality in browser
6. **Iterate**: Repeat process for additional changes

### Fragment Bundle Considerations

- **Host Bundle Compatibility**: Ensure compatibility with target Liferay login bundle version
- **JSP Path Matching**: JSP file paths must exactly match host bundle structure
- **Upgrade Impact**: Consider impact of Liferay upgrades on overridden JSPs
- **Testing**: Thoroughly test all login scenarios after deployment

### Customization Guidelines

#### Adding New Login Features
1. Identify target JSP file to override
2. Copy original JSP from Liferay source
3. Add custom functionality while preserving core logic
4. Test with various authentication types
5. Verify mobile responsiveness

#### Styling Customizations
1. Modify `main.scss` for login-specific styles
2. Use Clay variables for consistent theming
3. Test with both light and dark themes
4. Ensure accessibility compliance

#### Property Configuration
1. Define new properties in `init-ext.jsp`
2. Add property declarations to portal-ext.properties
3. Document property usage and default values
4. Test property changes in various environments

## Security Considerations

### Authentication Security
- **CSRF Protection**: All forms include CSRF tokens
- **Session Security**: Proper session handling and timeout
- **Input Validation**: Server-side validation of all user inputs
- **Error Message Security**: Avoid revealing sensitive information in error messages

### SSO Security
- **Secure Redirection**: Validate SSO redirect URLs
- **Token Validation**: Proper SSO token verification
- **Session Management**: Secure SSO session handling
- **Fallback Authentication**: Secure fallback when SSO unavailable

### Data Protection
- **Password Handling**: Secure password transmission and storage
- **Personal Data**: Proper handling of user registration data
- **Cookie Security**: Secure cookie configuration
- **HTTPS Enforcement**: Force HTTPS for authentication pages

## Performance Considerations

### Frontend Optimization
- **Asset Minification**: SCSS compilation and minification
- **Image Optimization**: Optimized logo images for fast loading
- **JavaScript Efficiency**: Minimal JavaScript for logo switching
- **Caching Strategy**: Proper browser caching for static assets

### Runtime Performance
- **Fragment Bundle Overhead**: Minimal runtime impact
- **Database Queries**: Efficient user lookup and validation
- **Theme Detection**: Fast cookie-based theme detection
- **Error Handling**: Efficient error processing and display

## Troubleshooting

### Common Issues

#### Fragment Bundle Not Loading
- **Symptom**: Original Liferay JSPs still displayed
- **Solution**: Verify Fragment-Host declaration and bundle symbolic name
- **Check**: Ensure host bundle version compatibility

#### Logo Not Switching
- **Symptom**: Logo remains static regardless of theme
- **Solution**: Verify theme settings and cookie handling
- **Check**: Document library logo file paths

#### SSO Button Not Appearing
- **Symptom**: SSO button not visible
- **Solution**: Check `alepo.sso.enabled` property setting
- **Check**: Verify property loading in `init-ext.jsp`

#### Account Creation Disabled
- **Symptom**: Create account link missing
- **Solution**: Set `alepo.company.security.strangers=true`
- **Check**: Verify navigation removal JavaScript

### Debug Tips
1. **Browser Console**: Check for JavaScript errors
2. **Server Logs**: Monitor Liferay logs for bundle activation
3. **Property Verification**: Confirm system properties are loaded
4. **Theme Debugging**: Verify theme settings and cookie values
5. **Fragment Registration**: Check OSGi console for fragment bundle status

## Version History

- **12.3.1**: Current version with enhanced SSO support and dynamic branding
- **Previous Versions**: Legacy login customizations

## References

- [Liferay Fragment Bundle Documentation](https://portal.liferay.dev/docs/7-2/reference/-/knowledge_base/r/module-jsp-override)
- [Liferay Login Web Bundle](https://github.com/liferay/liferay-portal/tree/master/modules/apps/login/login-web)
- [OSGi Fragment Bundle Specification](https://docs.osgi.org/specification/)
- [Alepo Service Enabler Documentation](../README.md)