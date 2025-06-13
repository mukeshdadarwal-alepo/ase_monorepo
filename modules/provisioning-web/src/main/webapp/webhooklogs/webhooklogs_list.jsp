<%@page import="com.alepo.se.crm.provisioning.webhook.WebhookUtil"%>
<jsp:directive.include file="../init.jsp" />
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil"%>
<%@page import="com.alepo.se.crm.provisioning.model.WebhookConfig"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="java.util.HashSet"%>
<%@page import="java.util.Set"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="org.apache.commons.lang3.StringUtils"%>
<%
    // Get userIndex parameter similar to provisioninglogs_view.jsp
    String userIndex = ParamUtil.getString(request, "userIndex");
    boolean isFromCust360 = GetterUtil.getBoolean(ParamUtil.getString(request, "isFromCust360"), false);
    
    DynamicQuery webhookConfigQuery = WebhookConfigLocalServiceUtil.dynamicQuery();
    webhookConfigQuery.add(RestrictionsFactoryUtil.isNotNull("eventType"));
    List<WebhookConfig> webhookConfigs = WebhookConfigLocalServiceUtil.dynamicQuery(webhookConfigQuery);

    // Use a Set to store unique event types and a Map to store formatted event types
    Set<String> uniqueEventTypes = new HashSet<>();
    Map<String, String> formattedEventTypes = new HashMap<>();

    // Create a Map to store webhookConfigId to name mapping for display
    Map<Long, String> webhookConfigNames = new HashMap<>();

    for (WebhookConfig webconfig : webhookConfigs) {
        if (webconfig.getEventType() != null && !webconfig.getEventType().isEmpty()) {
            String eventType = webconfig.getEventType();
            uniqueEventTypes.add(eventType);

            // Store the webhookConfigId -> name mapping
            webhookConfigNames.put(webconfig.getWebhookConfigId(), webconfig.getName());

            // Format the event type (e.g., "subscriber.created" to "Subscriber Created")
            String formattedType = eventType;
            if (eventType.contains(".")) {
                String[] parts = eventType.split("\\.");
                StringBuilder formatted = new StringBuilder();

                for (int i = 0; i < parts.length; i++) {
                    // Capitalize first letter of each part
                    if (parts[i].length() > 0) {
                        formatted.append(parts[i].substring(0, 1).toUpperCase())
                                .append(parts[i].substring(1));
                    }

                    // Add space instead of dot, except for the last part
                    if (i < parts.length - 1) {
                        formatted.append(" ");
                    }
                }

                formattedType = formatted.toString();
            } else {
                // If no dot, just capitalize the first letter
                formattedType = StringUtils.capitalize(eventType);
            }

            formattedEventTypes.put(eventType, formattedType);
        }
    }

    // Format for dropdown - with proper formatting
    StringBuilder eventTypeOptions = new StringBuilder();
    eventTypeOptions.append("=All");

    for (String eventType : uniqueEventTypes) {
        eventTypeOptions.append(StringPool.COMMA);
        eventTypeOptions.append(eventType);
        eventTypeOptions.append(StringPool.EQUAL);
        eventTypeOptions.append(formattedEventTypes.get(eventType));
    }

    // Convert webhookConfigNames map to JSON for use in JavaScript
    org.json.JSONObject webhookConfigNamesJson = new org.json.JSONObject();
    for (Map.Entry<Long, String> entry : webhookConfigNames.entrySet()) {
        webhookConfigNamesJson.put(entry.getKey().toString(), entry.getValue());
    }

    List<KeyValuePair> eventTypes = WebhookUtil.getEventTypes();
    String currentTime = String.valueOf(System.currentTimeMillis());

    // Define search columns based on isFromCust360 flag
    String searchColumns = "table.p.eventType,table.p.status,[d]table.p.createDate";
    if(!isFromCust360){
        // Only include userIndex in search columns when NOT from Cust360
        searchColumns = "table.p.eventType,table.p.status,[d]table.p.createDate,table.p.userIndex";
    }
    
    actionURL.setParameter("ENTITY",WebhookExecutionLog.class.getName());
    actionURL.setParameter("CMD", "RetryWebhook");
%>

<!-- Include the external CSS file -->
<link href="<%=request.getContextPath()%>/css/json_viewer/json_viewer.css?<%=currentTime%>" rel="stylesheet" type="text/css" />

<!-- Custom JSON Viewer -->
<div id="customJsonViewer" class="json-viewer-overlay">
    <div class="json-viewer-container">
        <div class="json-viewer-header">
            <h5 class="json-viewer-title" id="jsonViewerTitle">JSON Data</h5>
            <span class="json-viewer-close">&times;</span>
        </div>
        <div class="json-viewer-content">
            <pre id="jsonViewerContent" contenteditable="true"></pre>
            <input type="hidden" id="currentExecutionLogId" value="" />
            <input type="hidden" id="currentWebhookConfigId" value="" />
        </div>
        <div class="json-viewer-footer alepo-card-footer">
            <button id="copyJsonBtn" class="btn btn-primary" type="button">
                <i class="fa-solid fa-copy btn-icon"></i>Copy to Clipboard
            </button>
            <button id="submitJsonBtn" class="btn btn-primary" type="button">
                <i class="fa-solid fa-paper-plane btn-icon"></i><liferay-ui:message key="SUBMIT"/>
            </button>
            <button id="closeJsonBtn" class="btn cancel-button" type="button">
                <i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="Close"/>
            </button>
        </div>
    </div>
</div>

<script type="text/javascript">
    $(document).ready(function() {
        // Set userIndex field readonly based on isFromCust360 flag
        if(document.getElementsByName("table.p.userIndex")[0] != undefined){
            if(<%=isFromCust360%> == true)
            {
                document.getElementsByName("table.p.userIndex")[0].setAttribute('readonly', true);
                <%if(userIndex != null && !userIndex.trim().isEmpty()){%>
                    document.getElementsByName("table.p.userIndex")[0].value = '<%=userIndex%>';
                <%}%>
            }
            else
            {
                document.getElementsByName("table.p.userIndex")[0].setAttribute('readonly', false);
            }
        }
    });

    function pushFunctionWebhookLogs(formId, data){
        <%if(isFromCust360 && userIndex != null && !userIndex.trim().isEmpty()){%>
            data['appFilter']= "table.p.userIndex:<%=userIndex%>";
        <%}%>
    }
</script>

<alepo-datatable:datatable tableIdentifier="oTableWebhookLogs"
    datatableColumns="
        checkBox,
        table.p.executionLogId,
        table.p.webhookConfigId,
        table.p.eventType,
        table.p.modelName,
        table.p.modelId,
        table.p.requestUrl,
        table.p.requestMethod,
        table.p.responseCode,
        table.p.status,
        [d]table.p.createDate,
        table.p.requestBody,
        table.p.responseBody,
        table.p.errorMessage,
        table.p.userIndex"
    searchColumns="<%=searchColumns %>"
    queryId="WEBHOOKLOGS.LIST"
    languageKeyPrefix="WEBHOOKLOG"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    entityClass="<%=WebhookExecutionLog.class.getName()%>"
    defaultDate="0"
    dataColumnToAddDefaultDateSearch="table.p.createDate"
    addVisible="false"
    usePostMethod="true"
    sAjaxSource="<%=cleanResourceURL.toString() %>"
    deleteVisible="false"
    aaSorting="[[ 10, 'desc' ]]"
    hiddenColumnsIndex="1,4,5,11,12,14"
    beforecallbackfunction="pushFunctionWebhookLogs">
    <searchColumnCriterias columnName="table.p.eventType">
    </searchColumnCriterias>
    <searchColumnCriterias columnName="table.p.status">
    </searchColumnCriterias>
    <%if(!isFromCust360){%>
    <searchColumnCriterias columnName="table.p.userIndex">
    </searchColumnCriterias>
    <%}%>
    <searchColumnValues columnName="table.p.eventType">
        <%=eventTypeOptions.toString()%>
    </searchColumnValues>
    <searchColumnValues columnName="table.p.status">
        =All,0=Pending/Failed,1=Success
    </searchColumnValues>
    <fnrender columnIndex="0">
        var disabled = (row['status'] == '1' || row['status'] == 'true') ? 'disabled' : '';
        return "<input type='checkbox' class='webhook-checkbox' name='deleteItem' value='" + row['executionLogId'] +
               "' onClick='checkAllWebhookLogs(this);' " + disabled + " />";
    </fnrender>

    <fnrender columnIndex="2">
        var configId = row['webhookConfigId'];
        var webhookConfigNames = <%=webhookConfigNamesJson.toString()%>;
        var configName = webhookConfigNames[configId] || configId;
        return configName;
    </fnrender>

    <fnrender columnIndex="3">
        var eventTypeCode = row['eventType'];
        var eventTypeName = '';

        if (eventTypeCode && eventTypeCode.indexOf('.') !== -1) {
            var parts = eventTypeCode.split('.');
            for (var i = 0; i < parts.length; i++) {
                if (parts[i].length > 0) {
                    eventTypeName += parts[i].charAt(0).toUpperCase() + parts[i].slice(1);
                    if (i < parts.length - 1) {
                        eventTypeName += ' ';
                    }
                }
            }
        } else {
            var eventTypes = <%=new org.json.JSONArray(eventTypes).toString()%>;
            for(var i=0; i<eventTypes.length; i++) {
                if(eventTypes[i].key === eventTypeCode) {
                    eventTypeName = eventTypes[i].value;
                    break;
                }
            }

            if (!eventTypeName) {
                eventTypeName = eventTypeCode ?
                    eventTypeCode.charAt(0).toUpperCase() + eventTypeCode.slice(1) :
                    '';
            }
        }

        return eventTypeName || eventTypeCode;
    </fnrender>

    <fnrender columnIndex="6">
        return row['requestUrl'] ? row['requestUrl'] : '<span class="text-muted">Not Available</span>';
    </fnrender>

    <fnrender columnIndex="7">
        return row['requestMethod'] ? row['requestMethod'] : '<span class="text-muted">Not Available</span>';
    </fnrender>

    <fnrender columnIndex="9">
        if (row['status'] == '1' || row['status'] == 'true') {
            return '<span style="color: green;">Success</span>';
        } else if (row['responseCode'] == '-1') {
            return '<span style="color: orange;">Pending</span>';
        } else {
            return '<span style="color: red;">Failed</span>';
        }
    </fnrender>

    <fnrender columnIndex="13">
        var requestBody = row['requestBody'];
        var responseBody = row['responseBody'];
        var icons = '';

        if (requestBody) {
            var encodedRequestBody = btoa(unescape(encodeURIComponent(requestBody)));
            icons += '<a href="javascript:void(0);" class="view-json-data" data-type="request" ' +
                    'data-content="' + encodedRequestBody + '" ' +
                    'data-execution-log-id="' + row['executionLogId'] + '" ' +
                    'data-webhook-config-id="' + row['webhookConfigId'] + '" ' +
                    'data-status="' + row['status'] + '" ' +
                    'title="Edit Request Body"><i class="fa-solid fa-upload action-icon"></i></a>';
        }

        if (responseBody) {
            var encodedResponseBody = btoa(unescape(encodeURIComponent(responseBody)));
            icons += '<a href="javascript:void(0);" class="view-json-data" data-type="response" ' +
                    'data-content="' + encodedResponseBody + '" ' +
                    'data-execution-log-id="' + row['executionLogId'] + '" ' +
                    'data-webhook-config-id="' + row['webhookConfigId'] + '" ' +
                    'title="View Response Body"><i class="fa-solid fa-download action-icon"></i></a>';
        }

        if (requestBody || row['errorMessage']) {
            if (row['status'] != '1' && row['status'] != 'true') {
                var encodedRequestBody = btoa(unescape(encodeURIComponent(requestBody)));
                icons += '<a href="javascript:void(0);" class="view-json-data" data-type="errorMessage" ' +
                        'data-content="' + encodedRequestBody + '" ' +
                        'data-execution-log-id="' + row['executionLogId'] + '" ' +
                        'data-webhook-config-id="' + row['webhookConfigId'] + '" ' +
                        'data-status="' + row['status'] + '" ' +
                        'title="Retry Execution"><i class="fa-solid fa-triangle-exclamation action-icon error"></i></a>';
            }
        }

        return icons || '<span class="text-muted">No Data</span>';
    </fnrender>
    <actionHTML>
        <button id="retry-button" class="btn btn-primary float-right" type="button" style="display: none;"
                onClick="retryWebhooks();">
            <i class="fa-solid fa-sync-alt btn-icon"></i><liferay-ui:message key="RETRY"/>
        </button>
    </actionHTML>
</alepo-datatable:datatable>

<script type="text/javascript">
    $(document).ready(function() {
        // Function to syntax highlight JSON
        function syntaxHighlight(json) {
            if (typeof json !== 'string') {
                json = JSON.stringify(json, null, 2);
            }

            json = json.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');

            return json.replace(/("(\\u[a-zA-Z0-9]{4}|\\[^u]|[^\\"])*"(\s*:)?|\b(true|false|null)\b|-?\d+(?:\.\d*)?(?:[eE][+\-]?\d+)?)/g, function(match) {
                var cls = 'json-number';
                if (/^"/.test(match)) {
                    if (/:$/.test(match)) {
                        cls = 'json-key';
                    } else {
                        cls = 'json-string';
                    }
                } else if (/true|false/.test(match)) {
                    cls = 'json-boolean';
                } else if (/null/.test(match)) {
                    cls = 'json-null';
                }
                return '<span class="' + cls + '">' + match + '</span>';
            });
        }

        // Handle click on JSON view icons
        $(document).on('click', '.view-json-data', function() {
            var type = $(this).data('type');
            var content = $(this).data('content');
            var executionLogId = $(this).data('execution-log-id');
            var webhookConfigId = $(this).data('webhook-config-id');
            var status = $(this).data('status');
            var isSuccess = (status == '1' || status == 'true');
            var title;

            // Store IDs for submission
            $('#currentExecutionLogId').val(executionLogId);
            $('#currentWebhookConfigId').val(webhookConfigId);

            // Always start by making content non-editable and hiding submit button
            $('#jsonViewerContent').attr('contenteditable', 'false');
            $('#jsonViewerContent').css({'user-select': 'text', 'pointer-events': 'auto'});
            $('#submitJsonBtn').hide();

             if (type === 'request') {
                title = 'View Request Body';
            } else if (type === 'response') {
                title = 'View Response Body';
            } else if (type === 'errorMessage' && !isSuccess) {
                title = 'Retry Execution';
                $('#submitJsonBtn').show();
                $('#jsonViewerContent').attr('contenteditable', 'true');
                $('#jsonViewerContent').css({'user-select': 'auto', 'pointer-events': 'auto'});

            }

            try {
                // Decode the base64 encoded content
                var jsonString = decodeURIComponent(escape(atob(content)));

                // Try to parse as JSON and format
                var parsedJson = JSON.parse(jsonString);
                var formattedJson = JSON.stringify(parsedJson, null, 2);

                // Update viewer content with syntax highlighting
                $('#jsonViewerTitle').text(title);
                $('#jsonViewerContent').html(syntaxHighlight(formattedJson));

                // Show the custom viewer
                $('#customJsonViewer').fadeIn(200);
            } catch (e) {
                console.error('Error processing JSON: ', e);

                // Show raw content if JSON parsing fails
                $('#jsonViewerTitle').text(title + ' (Raw Data)');
                $('#jsonViewerContent').text(jsonString);
                $('#customJsonViewer').fadeIn(200);
            }
        });

        // Function to submit modified webhook request
        function submitWebhook() {
            var executionLogId = $('#currentExecutionLogId').val();
            var requestBody = $('#jsonViewerContent').text();

            // Validate JSON before submitting
            try {
                JSON.parse(requestBody);
            } catch (e) {
                showErrorAlert('oTableWebhookLogs-list', "Invalid JSON format. Please check your input.");
                return;
            }


            // Close the popup immediately after submission but before response
            $('#customJsonViewer').fadeOut(200);

            $.ajax({
                type: "POST",
                url: "<%=actionURL%>",
                dataType: "json",
                data: {
                    "webhooklogId": executionLogId,
                    "body": requestBody
                },
                success: function(jsonResult) {
                    if(jsonResult.statusCode == "0") {
                        showSuccessAlert('oTableWebhookLogs-list', "Webhook request submitted successfully");
                        // Refresh the table to show updated status
                        oTableWebhookLogs.draw(false);
                    } else {
                        showErrorAlert('oTableWebhookLogs-list', "" + (jsonResult.message || "Unknown error"));
                    }
                },
                error: function(xhr, status, error) {
                    showErrorAlert('oTableWebhookLogs-list', "Failed to submit webhook request: " + error);
                }
            });
        }

        // Submit button handler
        $('#submitJsonBtn').on('click', function() {
            submitWebhook();
        });

        // Copy to clipboard functionality
        $('#copyJsonBtn').on('click', function() {
            var jsonText = $('#jsonViewerContent').text();

            // Create a temporary textarea element to copy from
            var textarea = document.createElement('textarea');
            textarea.value = jsonText;
            textarea.setAttribute('readonly', '');
            textarea.style.position = 'absolute';
            textarea.style.left = '-9999px';
            document.body.appendChild(textarea);

            // Select and copy the text
            textarea.select();
            document.execCommand('copy');

            // Clean up
            document.body.removeChild(textarea);

            // Give user feedback
            var originalText = $(this).text();
            $(this).text('Copied!');
            setTimeout(function() {
                $('#copyJsonBtn').html('<i class="fa-solid fa-copy btn-icon"></i>Copy to Clipboard');
            }, 1500);
        });

        // Close viewer handlers
        $('.json-viewer-close, #closeJsonBtn').on('click', function() {
            $('#customJsonViewer').fadeOut(200);
        });

        // Close when clicking outside the content
        $('#customJsonViewer').on('click', function(e) {
            if ($(e.target).is('#customJsonViewer')) {
                $('#customJsonViewer').fadeOut(200);
            }
        });

        // Close on escape key
        $(document).keydown(function(e) {
            if (e.keyCode === 27 && $('#customJsonViewer').is(':visible')) {
                $('#customJsonViewer').fadeOut(200);
            }
        });

        // Function to handle checkbox selections and show/hide retry button
        function checkAllWebhookLogs(checkbox) {
            // Count checked non-disabled checkboxes
            var checkedCount = $('input.webhook-checkbox:checked:not(:disabled)').length;

            // Show/hide retry button based on selection count
            if (checkedCount > 0) {
                $('#retry-button').show();
            } else {
                $('#retry-button').hide();
            }
        }

        // Expose function to global scope for onClick handler
        window.checkAllWebhookLogs = checkAllWebhookLogs;

        // Function to retry selected webhooks
        function retryWebhooks() {
            var selectedIds = [];

            // Collect all checked webhook IDs
            $('input.webhook-checkbox:checked:not(:disabled)').each(function() {
                selectedIds.push($(this).val());
            });

            if (selectedIds.length === 0) {
                showErrorAlert('oTableWebhookLogs-list', "No failed webhooks selected for retry.");
                return;
            }

            // Confirm before proceeding
            if (!confirm("Do you want to retry " + selectedIds.length + " selected webhook(s)?")) {
                return;
            }

            // Counter for completed requests
            var completedCount = 0;
            var successCount = 0;
            var failCount = 0;

            // Process each webhook ID
            $.each(selectedIds, function(index, webhooklogId) {
                $.ajax({
                    type: "POST",
                    url: "<%=actionURL%>",
                    dataType: "json",
                    data: {
                        "webhooklogId": webhooklogId
                    },
                    success: function(jsonResult) {
                        completedCount++;

                        if(jsonResult.statusCode == "0") {
                            successCount++;
                        } else {
                            failCount++;
                        }

                        // Check if all requests are completed
                        if (completedCount === selectedIds.length) {
                            processCompletedRetries(successCount, failCount);
                        }
                    },
                    error: function() {
                        completedCount++;
                        failCount++;

                        // Check if all requests are completed
                        if (completedCount === selectedIds.length) {
                            processCompletedRetries(successCount, failCount);
                        }
                    }
                });
            });
        }

        // Function to process completed retries
        function processCompletedRetries(successCount, failCount) {

            if (successCount > 0 && failCount === 0) {
                showSuccessAlert('oTableWebhookLogs-list', "All " + successCount + " webhook(s) were successfully retried.");
            } else if (successCount > 0 && failCount > 0) {
                showSuccessAlert('oTableWebhookLogs-list', successCount + " webhook(s) were successfully retried. " + failCount + " failed.");
            } else {
                showErrorAlert('oTableWebhookLogs-list', "Failed to retry webhooks.");
            }

            // Refresh the table to show updated status
            oTableWebhookLogs.draw(false);

            // Hide retry button
            $('#retry-button').hide();
        }

        // Expose the retryWebhooks function to global scope
        window.retryWebhooks = retryWebhooks;
    });
</script>