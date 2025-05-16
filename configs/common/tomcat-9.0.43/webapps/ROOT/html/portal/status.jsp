<%--
/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */
--%>

<%@ include file="/html/portal/init.jsp" %>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.liferay.portal.kernel.service.GroupLocalServiceUtil"%>
<%@page import="java.io.StringWriter"%>
<%@page import="java.io.PrintWriter"%>

<%
int status = ParamUtil.getInteger(request, "status");

if (status > 0) {
	response.setStatus(status);
}

String exception = ParamUtil.getString(request, "exception");

String url = ParamUtil.getString(request, "previousURL");

if (Validator.isNull(url)) {
	url = PortalUtil.getCurrentURL(request);
}

url = HttpUtil.decodeURL(themeDisplay.getPortalURL() + url);

boolean noSuchResourceException = false;
boolean permissionException = false;
boolean accessDeniedException = false;
String exceptionName = "";
String exceptionMessage = "";
Exception exceptionObject = null;

// Collect all exceptions for logging and analysis
List<String> allExceptionDetails = new ArrayList<>();

// First check for session errors
for (String key : SessionErrors.keySet(request)) {
	exceptionName = key;
	Object value = SessionErrors.get(request, key);

	if (value instanceof Exception) {
		exceptionObject = (Exception)value;
		exceptionMessage = exceptionObject.getMessage();
		allExceptionDetails.add(key + ": " + exceptionMessage);

		// Special check for permission messages in NoSuchLayoutException
		if (key.contains("NoSuchLayout") &&
		    exceptionMessage != null &&
		    (exceptionMessage.contains("not allowed to access") ||
		     exceptionMessage.contains("does not have permissions"))) {
			accessDeniedException = true;
		}
		// Check for other permission-related exceptions
		else if (key.contains("PrincipalException") || key.contains("PermissionChecker") ||
		    key.contains("AccessControl") || key.contains("Permission")) {
			permissionException = true;
		}
		// Regular NoSuchResource check
		else {
			String simpleName = key.substring(key.lastIndexOf(StringPool.PERIOD) + 1);
			if (simpleName.startsWith("NoSuch") && simpleName.endsWith("Exception")) {
				noSuchResourceException = true;
			}
		}

		// Log detailed information to server logs
		_log.error("Error processing request to " + url + ": " + key + " - " + exceptionMessage, exceptionObject);
	} else {
		allExceptionDetails.add(key + ": " + (value != null ? value.toString() : "null"));
	}
}

// Check for NoSuchLayoutException attribute
if (GetterUtil.getBoolean(request.getAttribute(NoSuchLayoutException.class.getName()))) {
	exceptionName = NoSuchLayoutException.class.getName();
	allExceptionDetails.add(exceptionName);

	// Get exception from request to check its message
	Object layoutExObj = request.getAttribute(NoSuchLayoutException.class.getName() + ".exception");
	if (layoutExObj instanceof NoSuchLayoutException) {
		NoSuchLayoutException nsle = (NoSuchLayoutException)layoutExObj;
		exceptionMessage = nsle.getMessage();

		if (exceptionMessage != null &&
		    (exceptionMessage.contains("not allowed to access") ||
		     exceptionMessage.contains("does not have permissions"))) {
			accessDeniedException = true;
		} else {
			noSuchResourceException = true;
		}
	} else {
		noSuchResourceException = true;
	}
}
else if (Validator.isNotNull(exception)) {
	exceptionName = exception;
	allExceptionDetails.add(exceptionName);

	if (exception.contains("PrincipalException") || exception.contains("PermissionChecker") ||
		exception.contains("AccessControl") || exception.contains("Permission")) {
		permissionException = true;
	} else {
		String simpleName = exception.substring(exception.lastIndexOf(StringPool.PERIOD) + 1);
		if (simpleName.startsWith("NoSuch") && simpleName.endsWith("Exception")) {
			noSuchResourceException = true;
		}
	}
}

// For admins only - check if we should show detailed error info
boolean isAdmin = false;
try {
	isAdmin = permissionChecker.isOmniadmin() || permissionChecker.isCompanyAdmin() ||
			  permissionChecker.isGroupAdmin(themeDisplay.getScopeGroupId());
} catch (Exception e) {
	// If permission check itself throws an exception, default to false
	_log.warn("Error checking admin permissions", e);
}
%>

<style>
.error-page-container {
    max-width: 800px;
    margin: 50px auto;
    padding: 30px;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
    background-color: #fff;
    font-family: 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;
}

.error-page-header {
    display: flex;
    align-items: center;
    margin-bottom: 25px;
    padding-bottom: 15px;
    border-bottom: 1px solid #e9ecef;
}

.error-icon {
    font-size: 24px;
    margin-right: 15px;
    display: flex;
    align-items: center;
    justify-content: center;
    width: 48px;
    height: 48px;
    border-radius: 50%;
    color: #fff;
    position: relative;
}

.error-icon i {
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    font-weight: bold;
}

.error-icon-warning {
    background-color: #f0ad4e;
}

.error-icon-danger {
    background-color: #d9534f;
}

.error-icon-info {
    background-color: #5bc0de;
}

.error-title {
    font-size: 24px;
    font-weight: 500;
    margin: 0;
    color: #333;
    flex: 1;
}

.error-message {
    padding: 20px;
    border-radius: 6px;
    margin-bottom: 20px;
    font-size: 16px;
    line-height: 1.5;
}

.error-message-info {
    background-color: #d9edf7;
    border-left: 5px solid #5bc0de;
    color: #31708f;
}

.error-message-warning {
    background-color: #fcf8e3;
    border-left: 5px solid #f0ad4e;
    color: #8a6d3b;
}

.error-message-danger {
    background-color: #f2dede;
    border-left: 5px solid #d9534f;
    color: #a94442;
}

.error-details {
    background-color: #f9f9f9;
    padding: 15px;
    border-radius: 6px;
    color: #777;
    font-size: 14px;
    margin-bottom: 25px;
    overflow-wrap: break-word;
    word-wrap: break-word;
}

.error-actions {
    display: flex;
    justify-content: space-between;
    margin-top: 25px;
    padding-top: 15px;
    border-top: 1px solid #e9ecef;
}

.error-refresh {
    background-color: #5cb85c;
    color: white !important;
    border: none;
    padding: 8px 16px;
    border-radius: 4px;
    cursor: pointer;
    text-decoration: none !important;
    display: inline-flex;
    align-items: center;
    font-size: 14px;
    margin-right: 10px;
}

.error-refresh:hover {
    background-color: #4cae4c;
    color: white !important;
}

.error-logout {
    color: #666 !important;
    text-decoration: none !important;
    font-size: 14px;
    display: inline-flex;
    align-items: center;
}

.error-logout:hover {
    color: #333 !important;
}

.error-list {
    margin: 10px 0 10px 20px;
    padding-left: 15px;
}

.error-list li {
    margin-bottom: 8px;
}

.error-progress {
    height: 4px;
    width: 100%;
    background-color: #e9ecef;
    margin-top: 15px;
    border-radius: 2px;
    overflow: hidden;
    position: relative;
}

.error-progress-bar {
    position: absolute;
    height: 100%;
    width: 0%;
    background-color: #5bc0de;
    transition: width 0.5s ease;
    border-radius: 2px;
}

@keyframes pulse {
    0% { opacity: 1; }
    50% { opacity: 0.5; }
    100% { opacity: 1; }
}

.pulse {
    animation: pulse 2s infinite;
}

.icon-arrow-left::before {
    content: "\00AB";  /* Unicode for « */
    margin-right: 5px;
    font-size: 16px;
}

.icon-refresh::before {
    content: "\21BB";  /* Unicode for ↻ */
    margin-right: 5px;
    font-size: 16px;
}

.icon-home::before {
    content: "\2302";  /* Unicode for ⌂ */
    margin-right: 5px;
    font-size: 16px;
}

.icon-exclamation-sign::before {
    content: "\0021";  /* Unicode for ! */
    font-size: 24px;
    font-weight: bold;
}

.icon-ban-circle::before {
    content: "\2297";  /* Unicode for ⊗ */
    font-size: 24px;
    font-weight: bold;
}

.icon-warning-sign::before {
    content: "\26A0";  /* Unicode for ⚠ */
    font-size: 24px;
    font-weight: bold;
}

.import-warning {
    background-color: #fcf8e3;
    border-left: 3px solid #f0ad4e;
    padding: 10px 15px;
    margin: 15px 0;
    color: #8a6d3b;
    font-weight: 500;
}

/* Admin details styles - preserved but only used in access denied case */
.admin-details {
    margin-top: 20px;
    padding-top: 15px;
    border-top: 1px dashed #ccc;
}

.admin-details h4 {
    color: #d9534f;
    margin-top: 0;
    margin-bottom: 15px;
    font-size: 16px;
}

.error-technical-details {
    background: #f5f5f5;
    padding: 15px;
    border-radius: 4px;
    border-left: 3px solid #d9534f;
    font-family: monospace;
    font-size: 12px;
    overflow-x: auto;
}

.error-technical-details ul {
    padding-left: 20px;
    margin: 10px 0;
}

.help-text {
    margin-top: 15px;
    font-style: italic;
    color: #777;
}

.btn-toggle {
    background: #f8f9fa;
    border: 1px solid #ddd;
    border-radius: 4px;
    padding: 5px 10px;
    color: #555;
    cursor: pointer;
    font-size: 12px;
    margin: 10px 0;
}

.btn-toggle:hover {
    background: #e9ecef;
}

.stack-trace-container {
    margin-top: 15px;
}

.stack-trace-container pre {
    background: #333;
    color: #f8f9fa;
    padding: 15px;
    border-radius: 4px;
    overflow-x: auto;
    font-size: 11px;
    max-height: 500px;
    margin-top: 10px;
}
</style>

<div class="error-page-container">
    <c:choose>
        <c:when test="<%= accessDeniedException %>">
            <div class="error-page-header">
                <div class="error-icon error-icon-danger">
                    <i class="icon-ban-circle"></i>
                </div>
                <h1 class="error-title">Access Denied</h1>
            </div>

            <div class="error-message error-message-danger">
                <strong>You do not have permission to access this page.</strong>
                <p>The requested page is private or restricted. Please contact your administrator if you need access to this content.</p>
            </div>

            <div class="error-details">
                <strong>Resource:</strong> <%= HtmlUtil.escape(url) %><br>

                <% if (isAdmin) { %>
                    <div class="admin-details">
                        <h4>Administrator Details</h4>
                        <div class="error-technical-details">
                            <strong>Exception:</strong> <%= HtmlUtil.escape(exceptionName) %><br>
                            <% if (Validator.isNotNull(exceptionMessage)) { %>
                                <strong>Message:</strong> <%= HtmlUtil.escape(exceptionMessage) %><br>
                            <% } %>

                            <strong>All Errors:</strong>
                            <ul>
                                <% for (String errorDetail : allExceptionDetails) { %>
                                    <li><%= HtmlUtil.escape(errorDetail) %></li>
                                <% } %>
                            </ul>

                            <p class="help-text">
                                Check server logs for complete stack trace information:<br>
                                <code>tail -f ${LIFERAY_HOME}/logs/liferay.[DATE].log</code>
                            </p>

                            <% if (exceptionObject != null) { %>
                                <div class="stack-trace-container">
                                    <button onclick="toggleStackTrace()" class="btn-toggle">Toggle Stack Trace</button>
                                    <div id="stackTraceContent" style="display: none;">
                                        <pre><%= getStackTraceAsString(exceptionObject) %></pre>
                                    </div>
                                </div>

                                <script>
                                    function toggleStackTrace() {
                                        var content = document.getElementById('stackTraceContent');
                                        if (content.style.display === 'none') {
                                            content.style.display = 'block';
                                        } else {
                                            content.style.display = 'none';
                                        }
                                    }
                                </script>
                            <% } %>
                        </div>
                    </div>
                <% } else { %>
                    <small>Error details: Access to the requested resource is restricted.</small>
                    <p class="help-text">
                        For more detailed information, please contact a system administrator.
                    </p>
                <% } %>
            </div>

            <div class="error-actions">
                <a href="/" class="error-refresh"><i class="icon-refresh"></i> Go to Homepage</a>
                <a href="/c/portal/logout" class="error-logout"><i class="icon-arrow-left"></i> Logout</a>
            </div>
        </c:when>
        <c:when test="<%= permissionException %>">
            <div class="error-page-header">
                <div class="error-icon error-icon-danger">
                    <i class="icon-ban-circle"></i>
                </div>
                <h1 class="error-title">Access Denied</h1>
            </div>

            <div class="error-message error-message-danger">
                You do not have permission to access this page. If you believe this is an error, please contact your system administrator.
            </div>

            <div class="error-details">
                <strong>Resource:</strong> <%= HtmlUtil.escape(url) %><br>

                <% if (isAdmin) { %>
                    <div class="admin-details">
                        <h4>Administrator Details</h4>
                        <div class="error-technical-details">
                            <strong>Exception:</strong> <%= HtmlUtil.escape(exceptionName) %><br>
                            <% if (Validator.isNotNull(exceptionMessage)) { %>
                                <strong>Message:</strong> <%= HtmlUtil.escape(exceptionMessage) %><br>
                            <% } %>

                            <strong>All Errors:</strong>
                            <ul>
                                <% for (String errorDetail : allExceptionDetails) { %>
                                    <li><%= HtmlUtil.escape(errorDetail) %></li>
                                <% } %>
                            </ul>

                            <p class="help-text">
                                Check server logs for complete stack trace information:<br>
                                <code>tail -f ${LIFERAY_HOME}/logs/liferay.[DATE].log</code>
                            </p>

                            <% if (exceptionObject != null) { %>
                                <div class="stack-trace-container">
                                    <button onclick="toggleStackTrace()" class="btn-toggle">Toggle Stack Trace</button>
                                    <div id="stackTraceContent" style="display: none;">
                                        <pre><%= getStackTraceAsString(exceptionObject) %></pre>
                                    </div>
                                </div>

                                <script>
                                    function toggleStackTrace() {
                                        var content = document.getElementById('stackTraceContent');
                                        if (content.style.display === 'none') {
                                            content.style.display = 'block';
                                        } else {
                                            content.style.display = 'none';
                                        }
                                    }
                                </script>
                            <% } %>
                        </div>
                    </div>
                <% } else { %>
                    <small>Error details: <%= HtmlUtil.escape(exceptionName) %></small>
                    <p class="help-text">
                        For more detailed information, please contact a system administrator.
                    </p>
                <% } %>
            </div>

            <div class="error-actions">
                <a href="/c/portal/logout" class="error-logout"><i class="icon-arrow-left"></i> Logout</a>
            </div>
        </c:when>
        <c:when test="<%= SessionErrors.contains(request, TransformException.class.getName()) %>">
            <div class="error-page-header">
                <div class="error-icon error-icon-danger">
                    <i class="icon-remove"></i>
                </div>
                <h1 class="error-title">Processing Error</h1>
            </div>

            <div class="error-message error-message-danger">
                An error occurred while processing the requested resource. This may be temporary, please try again later.
            </div>

            <div class="error-details">
                <strong>Resource:</strong> <%= HtmlUtil.escape(url) %>
                <br><br>
                <%
                TransformException te = (TransformException)SessionErrors.get(request, TransformException.class.getName());
                %>
                <%= StringUtil.replace(te.getMessage(), new char[] {'<', '\n'}, new String[] {"&lt;", "<br />\n"}) %>
            </div>

            <div class="error-actions">
                <a href="<%= url %>" class="error-refresh"><i class="icon-refresh"></i> Refresh Page</a>
                <a href="/c/portal/logout" class="error-logout"><i class="icon-arrow-left"></i> Logout</a>
            </div>
        </c:when>
        <c:when test="<%= noSuchResourceException %>">
            <%
            // Check if this is a LAR import or missing resource
            boolean isLayoutImporting = false;
            boolean isGroupEmpty = false;

            // Parse the exception message to better determine the cause
            if (exceptionMessage != null) {
                // Look for patterns in the exception message that indicate LAR imports
                isLayoutImporting = exceptionMessage.contains("groupId=") &&
                                   exceptionMessage.contains("privateLayout=");

                // Check if this is an empty group with no pages yet
                isGroupEmpty = exceptionMessage.contains("groupId=") &&
                              !exceptionMessage.contains("not allowed to access");
            }

            String resourceType = "resource";
            if (exceptionName.contains("NoSuchLayout")) {
                resourceType = "page";
            } else if (exceptionName.contains("NoSuchPortlet")) {
                resourceType = "portlet";
            } else if (exceptionName.contains("NoSuchGroup")) {
                resourceType = "site";
            } else if (exceptionName.contains("NoSuchUserGroup")) {
                resourceType = "user group";
            } else if (exceptionName.contains("NoSuchRole")) {
                resourceType = "role";
            }
            %>

            <div class="error-page-header">
                <div class="error-icon error-icon-info">
                    <i class="icon-exclamation-sign"></i>
                </div>
                <h1 class="error-title">Resource Not Found</h1>
            </div>

            <div class="error-message error-message-info">
                <% if (isLayoutImporting) { %>
                    <strong>System is processing content.</strong> The requested <%= resourceType %> is currently unavailable as the system is importing or initializing content.

                    <p class="import-warning">Please be patient and do not restart the server if this is the first start after deployment. The import process may take several minutes to complete depending on the amount of content.</p>

                    <p>This page will automatically refresh to check if the content becomes available.</p>

                    <div class="error-progress pulse">
                        <div id="progressBar" class="error-progress-bar"></div>
                    </div>
                <% } else if (isGroupEmpty) { %>
                    <strong>Site has no content.</strong> The requested site may not have any pages or content available yet.
                <% } else { %>
                    <strong>Content Not Available.</strong> The requested resource could not be found. This could be because:
                    <ul class="error-list">
                        <li>The page or resource has been deleted</li>
                        <li>The URL is incorrect</li>
                        <li>The resource has not been published yet</li>
                    </ul>
                <% } %>
            </div>

            <div class="error-details">
                <strong>Resource:</strong> <%= HtmlUtil.escape(url) %>
                <% if (isLayoutImporting) { %>
                    <small class="pull-right" id="countdown">Refreshing in 60s</small>
                <% } %>

                <small>Error details: <%= HtmlUtil.escape(exceptionName) %></small>
            </div>

            <div class="error-actions">
                <div>
                    <a href="<%= url %>" class="error-refresh"><i class="icon-refresh"></i> Refresh Now</a>
                    <a href="/" class="error-refresh"><i class="icon-home"></i> Homepage</a>
                </div>
                <a href="/c/portal/logout" class="error-logout"><i class="icon-arrow-left"></i> Logout</a>
            </div>

            <% if (isLayoutImporting) { %>
            <script>
                // Set up countdown and progress bar
                var totalSeconds = 60;
                var secondsLeft = totalSeconds;
                var progressBar = document.getElementById('progressBar');
                var countdownEl = document.getElementById('countdown');

                function updateCountdown() {
                    secondsLeft--;
                    countdownEl.textContent = 'Refreshing in ' + secondsLeft + 's';

                    // Update progress bar
                    var progress = ((totalSeconds - secondsLeft) / totalSeconds) * 100;
                    progressBar.style.width = progress + '%';

                    if (secondsLeft <= 0) {
                        window.location.href = window.location.href;
                    } else {
                        setTimeout(updateCountdown, 1000);
                    }
                }

                // Start countdown
                setTimeout(updateCountdown, 1000);

                console.log('Resource not found. Page will reload in 60 seconds to check if resource becomes available.');
            </script>
            <% } %>
        </c:when>
        <c:otherwise>
            <div class="error-page-header">
                <div class="error-icon error-icon-danger">
                    <i class="icon-warning-sign"></i>
                </div>
                <h1 class="error-title">System Error</h1>
            </div>

            <div class="error-message error-message-danger">
                An unexpected error occurred while accessing the requested resource. Our technical team has been notified of this issue.
            </div>

            <div class="error-details">
                <strong>Resource:</strong> <%= HtmlUtil.escape(url) %>

                <%
                for (String key : SessionErrors.keySet(request)) {
                    Object value = SessionErrors.get(request, key);

                    if (value instanceof Exception) {
                        Exception e = (Exception)value;

                        _log.error(e.getMessage());

                        if (_log.isDebugEnabled()) {
                            _log.debug(e, e);
                        }
                    }
                }
                %>
            </div>

            <div class="error-actions">
                <a href="<%= url %>" class="error-refresh"><i class="icon-refresh"></i> Try Again</a>
                <a href="/c/portal/logout" class="error-logout"><i class="icon-arrow-left"></i> Logout</a>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%!
private static final Log _log = LogFactoryUtil.getLog("portal_web.docroot.html.portal.status_jsp");

private String getStackTraceAsString(Throwable throwable) {
    if (throwable == null) {
        return "";
    }

    StringWriter sw = new StringWriter();
    PrintWriter pw = new PrintWriter(sw);
    throwable.printStackTrace(pw);
    pw.close();

    return HtmlUtil.escape(sw.toString());
}
%>