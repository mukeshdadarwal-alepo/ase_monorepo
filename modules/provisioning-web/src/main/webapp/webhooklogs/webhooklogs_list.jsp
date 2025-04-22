<%@page import="com.alepo.se.crm.provisioning.webhook.WebhookUtil"%>
<jsp:directive.include file="../init.jsp" />
<%
    List<KeyValuePair> eventTypes = WebhookUtil.getEventTypes();
    String currentTime = String.valueOf(System.currentTimeMillis());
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
            <pre id="jsonViewerContent"></pre>
        </div>
        <div class="json-viewer-footer alepo-card-footer">
            <button id="copyJsonBtn" class="btn btn-primary" type="button">
                <i class="fa-solid fa-copy btn-icon"></i>Copy to Clipboard
            </button>
            <button id="closeJsonBtn" class="btn cancel-button" type="button">
                <i class="fa-solid fa-xmark btn-outline-icon"></i>Close
            </button>
        </div>
    </div>
</div>

<alepo-datatable:datatable tableIdentifier="oTableWebhookLogs"
    datatableColumns="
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
    aaSorting="[[ 9, 'desc' ]]"
    hiddenColumnsIndex="0,1,3,4,10,11">

    <fnrender columnIndex="2">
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

    <fnrender columnIndex="5">
        return row['requestUrl'] ? row['requestUrl'] : '<span class="text-muted">Not Available</span>';
    </fnrender>

    <fnrender columnIndex="6">
        return row['requestMethod'] ? row['requestMethod'] : '<span class="text-muted">Not Available</span>';
    </fnrender>

    <fnrender columnIndex="8">
        if (row['status'] == '1' || row['status'] == 'true') {
            return '<span style="color: green;">Success</span>';
        } else {
            return '<span style="color: red;">Failed</span>';
        }
    </fnrender>

    <fnrender columnIndex="12">
        var requestBody = row['requestBody'];
        var responseBody = row['responseBody'];
        var icons = '';

        if (requestBody) {
            var encodedRequestBody = btoa(unescape(encodeURIComponent(requestBody)));
            icons += '<a href="javascript:void(0);" class="view-json-data" data-type="request" data-content="' + encodedRequestBody + '" title="View Request"><i class="fa-solid fa-upload action-icon"></i></a>';
        }

        if (responseBody) {
            var encodedResponseBody = btoa(unescape(encodeURIComponent(responseBody)));
            icons += '<a href="javascript:void(0);" class="view-json-data" data-type="response" data-content="' + encodedResponseBody + '" title="View Response"><i class="fa-solid fa-download action-icon"></i></a>';
        }

        if (row['errorMessage']) {
            icons += '<a href="javascript:void(0);" title="' + row['errorMessage'] + '"><i class="fa-solid fa-triangle-exclamation action-icon error"></i></a>';
        }

        return icons || '<span class="text-muted">No Data</span>';
    </fnrender>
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
            var title = (type === 'request') ? 'Request Body' : 'Response Body';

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
    });
</script>