<%@page import="com.alepo.se.crm.provisioning.webhook.WebhookUtil"%>
<%@page import="java.util.stream.Collectors"%>
<%@page import="javax.portlet.ActionRequest"%>
<%@ include file="../init.jsp" %>

<%
	String currentURL = PortalUtil.getCurrentURL(request);

	//Setup action URLs
	PortletURL saveWebhookURL = renderResponse.createActionURL();
	saveWebhookURL.setParameter(ActionRequest.ACTION_NAME, "saveWebhookConfig");
	saveWebhookURL.setParameter("ENTITY", WebhookConfig.class.getName());

    // Get webhook configuration if editing
    long webhookConfigId = ParamUtil.getLong(request, "webhookConfigId", 0);
    request.setAttribute("webhookConfigId", webhookConfigId);
    WebhookConfig webhookConfig = null;
    List<WebhookParameter> parameters = new ArrayList<>();
    
    if (webhookConfigId > 0) {
        webhookConfig = WebhookConfigLocalServiceUtil.getWebhookConfig(webhookConfigId);
        parameters = WebhookParameterLocalServiceUtil.getParametersByWebhookConfigId(webhookConfigId);
        //
        saveWebhookURL.setParameter("CMD", "updateWebhook");
        
    } else {
        webhookConfig = WebhookConfigLocalServiceUtil.createWebhookConfig(0);
        webhookConfig.setActive(true);

        saveWebhookURL.setParameter("CMD", "addWebhook");
        saveWebhookURL.setParameter("generatePrimaryKey", "true");
    }
    
    // Get event types for dropdown
    List<KeyValuePair> eventTypes = WebhookUtil.getEventTypes();
    
    // Get HTTP methods for dropdown
    List<String> httpMethods = Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH");
    
    
    
    
    // Cancel URL returns to webhook listing
    PortletURL cancelURL = renderResponse.createRenderURL();
    cancelURL.setParameter("mvcPath", "/view.jsp");
%>
<script type="text/javascript">	

jQuery(document).ready(function() {
	
	var webhookConfigId = "${webhookConfigId}";
	if (webhookConfigId != 0) {
		makeAjaxSubmit('webhookConfig-general-fm', false, true);
	} else {
		makeAjaxSubmit('webhookConfig-general-fm', true, true);

	}
});
	
</script>
<portlet:actionURL name="saveWebhookConfig" var="saveWebhookConfigURL">
    <portlet:param name="redirect" value="<%= currentURL %>" />
</portlet:actionURL>

<div class="container-fluid container-fluid-max-xl">
    <aui:form action="<%= saveWebhookConfigURL %>" method="post" name="webhookConfig-general-fm" onSubmit="return validateForm();">
        <aui:input name="<%= Constants.CMD %>" type="hidden" 
            value="<%= webhookConfigId > 0 ? Constants.UPDATE : Constants.ADD %>" />
        <aui:input name="webhookConfigId" type="hidden" value="<%= webhookConfigId %>" />
        
        <div class="sheet sheet-lg">
            <div class="sheet-header">
                <h2 class="sheet-title">
                    <c:choose>
                        <c:when test="<%= webhookConfigId > 0 %>">
                            <liferay-ui:message key="edit-webhook" />
                        </c:when>
                        <c:otherwise>
                            <liferay-ui:message key="add-webhook" />
                        </c:otherwise>
                    </c:choose>
                </h2>
            </div>
            
            <div class="sheet-section">
                <div class="row">
                    <div class="col-md-6">
                        <aui:input name="name" label="webhook-name" required="true" 
                            value="<%= webhookConfig.getName() %>" />
                    </div>
                    <div class="col-md-6">
                        <aui:input name="description" label="description"
                            value="<%= webhookConfig.getDescription() %>" />
                    </div>
                </div>
                
                <div class="row">
                    <div class="col-md-6">
                        <aui:select name="eventType" label="event-type" required="true">
                            <aui:option value="" label="select-event-type" />
                            <c:forEach items="<%= eventTypes %>" var="eventType">
                                <aui:option value="${eventType.key}" 
				                    selected="<%= webhookConfig.getEventType() != null && 
				                        webhookConfig.getEventType().equals("subscriber.created") %>">
				                    ${eventType.value}
				                </aui:option>
                            </c:forEach>
                        </aui:select>
                    </div>
                    <div class="col-md-6">
                        <aui:select name="httpMethod" label="http-method" required="true">
                            <aui:option value="" label="select-http-method" />
                            <c:forEach items="<%= httpMethods %>" var="method">
                                <aui:option value="${method}" 
				                    selected="<%= webhookConfig.getHttpMethod() != null && 
				                        webhookConfig.getHttpMethod().equals("POST") %>">
				                    ${method}
				                </aui:option>
                            </c:forEach>
                        </aui:select>
                    </div>
                </div>
                
                <div class="row">
                    <div class="col-md-12">
                        <aui:input name="url" label="webhook-url" required="true"
                            value="<%= webhookConfig.getUrl() %>"
                            placeholder="https://example.com/api/webhook" cssClass="form-control">
                            <aui:validator name="url" />
                        </aui:input>
                    </div>
                </div>
                
                <div class="row">
                    <div class="col-md-6">
                        <aui:input name="active" type="checkbox" label="active"
                            checked="true" />
                    </div>
                </div>
                
                <!-- HTTP Headers Section -->
                <div class="sheet-subtitle mt-4">
                    <div class="d-flex justify-content-between align-items-center">
                        <h3><liferay-ui:message key="http-headers" /></h3>
                        <div>
                            <aui:button cssClass="btn-sm" iconClass="icon-plus" value="add-header" 
                					onClick="addHeaderRow();" />
           					XXX
           					<clay:button icon="share" label="Share" />
           					
                					
                        </div>
                    </div>
                </div>
                
                <div id="<portlet:namespace />headersContainer">
                    <!-- Template row - hidden, used for adding new rows -->
                    <div class="row header-row-template align-items-end mb-3" style="display: none;">
                        <div class="col-md-5">
                            <aui:input name="headerNames" label="header-name" placeholder="Header Name" 
                                wrapperCssClass="mb-0" cssClass="header-name" />
                        </div>
                        <div class="col-md-5">
                            <aui:input name="headerValues" label="header-value" placeholder="Header Value" 
                                wrapperCssClass="mb-0" cssClass="header-value" />
                        </div>
                        <div class="col-md-2 d-flex justify-content-center">
                            <aui:button cssClass="btn-sm btn-danger delete-row" iconClass="icon-times" 
        							onClick="removeRow(this);" />
                        </div>
                    </div>
                    
                    <%
                    // Display existing header parameters
                    List<WebhookParameter> headers = parameters.stream()
                        .filter(p -> "header".equals(p.getType()))
                        .collect(Collectors.toList());
                    
                    if (headers.isEmpty()) {
                        // Add a default Content-Type header for new webhooks
                    %>
                        <div class="row header-row align-items-end mb-3">
                            <div class="col-md-5">
                                <aui:input name="headerNames" label="header-name" value="Content-Type" 
                                    wrapperCssClass="mb-0" cssClass="header-name" />
                            </div>
                            <div class="col-md-5">
                                <aui:input name="headerValues" label="header-value" value="application/json" 
                                    wrapperCssClass="mb-0" cssClass="header-value" />
                            </div>
                            <div class="col-md-2 d-flex justify-content-center">
                                <aui:button cssClass="btn-sm btn-danger delete-row" icon="times" 
                                    onClick="removeRow(this);" />
                            </div>
                        </div>
                    <%
                    } else {
                        for (WebhookParameter header : headers) {
                    %>
                        <div class="row header-row align-items-end mb-3">
                            <div class="col-md-5">
                                <aui:input name="headerNames" label="header-name" value="<%= header.getName() %>" 
                                    wrapperCssClass="mb-0" cssClass="header-name" />
                            </div>
                            <div class="col-md-5">
                                <aui:input name="headerValues" label="header-value" value="<%= header.getValue() %>" 
                                    wrapperCssClass="mb-0" cssClass="header-value" />
                            </div>
                            <div class="col-md-2 d-flex justify-content-center">
                                <aui:button cssClass="btn-sm btn-danger delete-row" icon="times" 
                                    onClick="removeRow(this);" />
                            </div>
                            <aui:input name="headerIds" type="hidden" value="<%= header.getWebhookParameterId() %>" />
                        </div>
                    <%
                        }
                    }
                    %>
                </div>
                
                <!-- Parameters Section -->
                <div class="sheet-subtitle mt-4">
                    <div class="d-flex justify-content-between align-items-center">
                        <h3><liferay-ui:message key="parameters" /></h3>
                        <div>
                            <aui:button cssClass="btn-sm" iconClass="icon-plus" value="add-parameter" 
                				onClick="addParameterRow();" />
                        </div>
                    </div>
                </div>
                
                <div class="alert alert-info">
                    <strong><liferay-ui:message key="available-template-variables" />:</strong>
                    <p class="text-muted mb-0">
                        {{subscriber.subscriberId}}, {{subscriber.name}}, {{subscriber.email}}
                    </p>
                </div>
                
                <div id="<portlet:namespace />parametersContainer">
                    <!-- Template row - hidden, used for adding new rows -->
                    <div class="row parameter-row-template align-items-end mb-3" style="display: none;">
                        <div class="col-md-5">
                            <aui:input name="parameterNames" label="parameter-name" placeholder="Parameter Name" 
                                wrapperCssClass="mb-0" cssClass="parameter-name" />
                        </div>
                        <div class="col-md-5">
                            <aui:input name="parameterValues" label="parameter-value" placeholder="Parameter Value" 
                                wrapperCssClass="mb-0" cssClass="parameter-value" />
                        </div>
                        <div class="col-md-2 d-flex justify-content-center">
                            <aui:button cssClass="btn-sm btn-danger delete-row" iconClass="icon-times" 
        							onClick="removeRow(this);" />
                        </div>
                    </div>
                    
                    <%
                    // Display existing parameters
                    List<WebhookParameter> bodyParams = parameters.stream()
                        .filter(p -> "body".equals(p.getType()))
                        .collect(Collectors.toList());
                    
                    if (bodyParams.isEmpty()) {
                        // Add a default subscriberId parameter for new webhooks
                    %>
                        <div class="row parameter-row align-items-end mb-3">
                            <div class="col-md-5">
                                <aui:input name="parameterNames" label="parameter-name" value="subscriberId" 
                                    wrapperCssClass="mb-0" cssClass="parameter-name" />
                            </div>
                            <div class="col-md-5">
                                <aui:input name="parameterValues" label="parameter-value" value="{{subscriber.subscriberId}}" 
                                    wrapperCssClass="mb-0" cssClass="parameter-value" />
                            </div>
                            <div class="col-md-2 d-flex justify-content-center">
                                <aui:button cssClass="btn-sm btn-danger delete-row" icon="times" 
                                    onClick="removeRow(this);" />
                            </div>
                        </div>
                    <%
                    } else {
                        for (WebhookParameter param : bodyParams) {
                    %>
                        <div class="row parameter-row align-items-end mb-3">
                            <div class="col-md-5">
                                <aui:input name="parameterNames" label="parameter-name" value="<%= param.getName() %>" 
                                    wrapperCssClass="mb-0" cssClass="parameter-name" />
                            </div>
                            <div class="col-md-5">
                                <aui:input name="parameterValues" label="parameter-value" value="<%= param.getValue() %>" 
                                    wrapperCssClass="mb-0" cssClass="parameter-value" />
                            </div>
                            <div class="col-md-2 d-flex justify-content-center">
                                <aui:button cssClass="btn-sm btn-danger delete-row" icon="times" 
                                    onClick="removeRow(this);" />
                            </div>
                            <aui:input name="parameterIds" type="hidden" value="<%= param.getWebhookParameterId() %>" />
                        </div>
                    <%
                        }
                    }
                    %>
                </div>
            </div>
            
            <div class="sheet-footer">
                <aui:button type="submit" value="save-webhook" cssClass="btn-primary" />
                <aui:button type="cancel" href="<%= cancelURL.toString() %>" />
            </div>
        </div>
    </aui:form>
</div>

<aui:script>
    function validateForm() {
        var form = document.getElementById('<portlet:namespace />fm');
        
        // Check if we have any headers
        var headerRows = document.querySelectorAll('.header-row');
        var valid = true;
        
        // Validate headers
        headerRows.forEach(function(row) {
            var nameField = row.querySelector('.header-name');
            var valueField = row.querySelector('.header-value');
            
            if (!nameField.value.trim()) {
                nameField.classList.add('field-error');
                valid = false;
            } else {
                nameField.classList.remove('field-error');
            }
        });
        
        // Validate parameters
        var parameterRows = document.querySelectorAll('.parameter-row');
        parameterRows.forEach(function(row) {
            var nameField = row.querySelector('.parameter-name');
            var valueField = row.querySelector('.parameter-value');
            
            if (!nameField.value.trim()) {
                nameField.classList.add('field-error');
                valid = false;
            } else {
                nameField.classList.remove('field-error');
            }
        });
        
        return valid;
    }
    
    function addHeaderRow() {
        var template = document.querySelector('.header-row-template');
        var clone = template.cloneNode(true);
        clone.classList.remove('header-row-template');
        clone.classList.add('header-row');
        clone.style.display = '';
        
        var headerContainer = document.getElementById('<portlet:namespace />headersContainer');
        headerContainer.appendChild(clone);
    }
    
    function addParameterRow() {
        var template = document.querySelector('.parameter-row-template');
        var clone = template.cloneNode(true);
        clone.classList.remove('parameter-row-template');
        clone.classList.add('parameter-row');
        clone.style.display = '';
        
        var parameterContainer = document.getElementById('<portlet:namespace />parametersContainer');
        parameterContainer.appendChild(clone);
    }
    
    function removeRow(button) {
        var row = button.closest('.row');
        row.parentNode.removeChild(row);
    }
</aui:script>