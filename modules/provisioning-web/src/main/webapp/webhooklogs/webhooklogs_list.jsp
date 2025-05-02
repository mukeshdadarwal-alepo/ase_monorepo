<%@page import="com.alepo.se.crm.provisioning.webhook.WebhookUtil"%>
<jsp:directive.include file="../init.jsp" />
<%
    List<KeyValuePair> eventTypes = WebhookUtil.getEventTypes();
    String currentTime = String.valueOf(System.currentTimeMillis());

    actionURL.setParameter("ENTITY",WebhookExecutionLog.class.getName());
    actionURL.setParameter("CMD", "RetryWebhook");
%>

<!-- Include the external CSS file -->
<link href="<%=request.getContextPath()%>/css/json_viewer/json_viewer.css?<%=currentTime%>" rel="stylesheet" type="text/css" />

<!-- Backdrop with loader -->
<div id="ajaxLoaderBackdrop" style="display: none;">
    <div class="loader"></div>
</div>

<style>
    #ajaxLoaderBackdrop {
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background: rgba(0, 0, 0, 0.5);
        z-index: 9999;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .loader {
        border: 8px solid #f3f3f3;
        border-top: 8px solid var(--alepo-color500);
        border-radius: 50%;
        width: 50px;
        height: 50px;
        animation: spin 1s linear infinite;
    }

    @keyframes spin {
        0% { transform: rotate(0deg); }
        100% { transform: rotate(360deg); }
    }
</style>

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
        table.p.errorMessage"
    searchColumns="
    table.p.eventType,
    [d]table.p.createDate"
    queryId="WEBHOOKLOGS.LIST"
    languageKeyPrefix="WEBHOOKLOG"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    entityClass="<%=WebhookExecutionLog.class.getName()%>"
    defaultDate="0"
    dataColumnToAddDefaultDateSearch="table.p.createDate"
    addVisible="false"
    deleteVisible="false"
    aaSorting="[[ 10, 'desc' ]]"
    hiddenColumnsIndex="1,2,3,5,11,12">

    <fnrender columnIndex="0">
        var disabled = (row['status'] == '1' || row['status'] == 'true') ? 'disabled' : '';
        return "<input type='checkbox' class='webhook-checkbox' name='deleteItem' value='" + row['executionLogId'] + 
               "' onClick='checkAllWebhookLogs(this);' " + disabled + " />";
    </fnrender>

    <fnrender columnIndex="3">
        var eventTypeCode = row['eventType'];
        var eventTypeName = '';

        var eventTypes = <%=new org.json.JSONArray(eventTypes).toString()%>;

        for(var i=0; i<eventTypes.length; i++) {
            if(eventTypes[i].key === eventTypeCode) {
                eventTypeName = eventTypes[i].value;
                break;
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
                    'title="Response Body"><i class="fa-solid fa-download action-icon"></i></a>';
        }

        if (row['errorMessage']) {
            icons += '<a href="javascript:void(0);" class="retry-webhook-error" data-execution-log-id="' + row['executionLogId'] + '" title="' + row['errorMessage'] + '"><i class="fa-solid fa-triangle-exclamation action-icon error"></i></a>';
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
        // Show loader before AJAX request
        $(document).ajaxStart(function() {
            $('#ajaxLoaderBackdrop').fadeIn(200);
        });

        // Hide loader after AJAX request completes
        $(document).ajaxStop(function() {
            $('#ajaxLoaderBackdrop').fadeOut(200);
        });

        // Override showSuccessAlert to hide loader after showing success
        var originalShowSuccessAlert = window.showSuccessAlert;
        window.showSuccessAlert = function(tableId, message) {
            $('#ajaxLoaderBackdrop').fadeOut(200); // Hide loader
            originalShowSuccessAlert(tableId, message); // Call original function
        };

        // Override showErrorAlert to hide loader after showing error
        var originalShowErrorAlert = window.showErrorAlert;
        window.showErrorAlert = function(tableId, message) {
            $('#ajaxLoaderBackdrop').fadeOut(200); // Hide loader
            originalShowErrorAlert(tableId, message); // Call original function
        };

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
            // Also add a style to enforce non-editability
            $('#jsonViewerContent').css({'user-select': 'text', 'pointer-events': 'auto'});
            $('#submitJsonBtn').hide();
            
            // Only make content editable for request bodies of non-successful webhooks
            if (type === 'request' && !isSuccess) {
                title = 'Edit Request Body';
                $('#submitJsonBtn').show();
                $('#jsonViewerContent').attr('contenteditable', 'true');
                $('#jsonViewerContent').css({'user-select': 'auto', 'pointer-events': 'auto'});
            } else if (type === 'request') {
                title = 'View Request Body';
            } else {
                title = 'View Response Body';
            }

            try {
                // Decode the base64 encoded content
                var jsonString = decodeURIComponent(escape(atob(content)));

                // Parse and format the JSON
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
                $('#jsonViewerContent').text(decodeURIComponent(escape(atob(content))));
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
        
        // Handle click on error icon to retry webhook
        $(document).on('click', '.retry-webhook-error', function() {
            var executionLogId = $(this).data('execution-log-id');
            
            if (confirm("Do you want to retry this webhook?")) {
                
                $.ajax({
                    type: "POST",
                    url: "<%=actionURL%>",
                    dataType: "json",
                    data: { 
                        "webhooklogId": executionLogId
                    },
                    success: function(jsonResult) {
                        if(jsonResult.statusCode == "0") {
                            showSuccessAlert('oTableWebhookLogs-list', "Webhook retry submitted successfully");
                            // Refresh the table to show updated status
                            oTableWebhookLogs.draw(false);
                        } else {
                            showErrorAlert('oTableWebhookLogs-list', "" + (jsonResult.message || "Unknown error"));
                        }
                    }, 
                    error: function(xhr, status, error) {
                        showErrorAlert('oTableWebhookLogs-list', "Failed to retry webhook: " + error);
                    }
                });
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

