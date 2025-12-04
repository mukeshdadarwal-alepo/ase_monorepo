<%@ include file="../../init.jsp" %>
<%@ page import="com.alepo.se.crm.pc.model.Plan" %>
<%@ page import="com.alepo.se.crm.subscriber.model.Subscriber" %>
<%@ page import="com.alepo.se.crm.subscriber.model.SubscriberDetail" %>
<%@ page import="com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.util.GetterUtil" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="org.apache.commons.lang.StringUtils" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.alepo.se.workflow.handler.DelegateContext" %>
<%@ page import="com.alepo.se.workflow.handler.DelegateHandler" %>
<%@ page import="com.alepo.se.workflow.handler.DelegateResponse" %>

<%
    String subscriberIndex = ParamUtil.getString(request, "subscriberIndex");
    String currentPlanName = ParamUtil.getString(request, "currentPlanName");
    String newCity = ParamUtil.getString(request, "newCity");

    // Date format for displaying dates
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");

    // Also try to get from session storage fallback
    if (Validator.isNull(currentPlanName)) {
        currentPlanName = "Current Plan";
    }
    if (Validator.isNull(newCity)) {
        newCity = "new location";
    }

    // Get subscriber
    Subscriber subscriber = null;
    try {
        subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(subscriberIndex));
    } catch (Exception e) {
        // Handle error
    }

    // Get plans using DelegateHandler like in changeproductnow_form.jsp
    Map<String, Object> responseMap = new HashMap<String, Object>();
    Map<String, String>[] rowMap = null;
    String errorMessage = "";

    // Use DelegateContext to call getProductsListForSwitch
    DelegateContext context = new DelegateContext();
    context.setOperationCode("getProductsListForSwitch");
    context.setValue("origAccountIndex", subscriber != null ? String.valueOf(subscriber.getProductIndex()) : "0");
    context.setValue("switchType", "now");
    context.setValue("isAdmin", "1");
    context.setValue("subscriberIndex", subscriberIndex);
    context.setValue("NewCity", newCity);

    try {
        DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context);
        if (delegateResponse.getStatusCode() == 0) {
            if (delegateResponse.getKeyparamMap().size() != 0) {
                responseMap = delegateResponse.getKeyparamMap();
                if (responseMap.containsKey("rowMap")) {
                    rowMap = (Map<String, String>[]) responseMap.get("rowMap");
                }
            }
        } else {
            errorMessage = "Failed to load available plans: " + delegateResponse.getStatusMessage();
        }
    } catch (Exception e) {
        errorMessage = "Error loading plans: " + e.getMessage();
    }

    // Create action URLs - rename to avoid conflict with init.jsp
    PortletURL switchPlanActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    switchPlanActionURL.setParameter("CMD", "SwitchProduct");
    switchPlanActionURL.setParameter("switchType", "now");
    switchPlanActionURL.setParameter("NewCity", newCity);


    PortletURL renderServices = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    renderServices.setParameter("mvcPath", "/addcustomerwizard/servicelist.jsp");
    renderServices.setParameter("CMD", "servicelist");
    renderServices.setParameter("subscriberId", subscriber != null ? subscriber.getSubscriberId() : "");
    renderServices.setParameter("fromChangeProduct", "true");
    renderServices.setWindowState(LiferayWindowState.POP_UP);
%>

<style>
    .plan-selection-container {
        padding: 20px;
        height: 100%;
        overflow-y: auto;
    }
    .plan-selection-header {
        margin-bottom: 20px;
        padding: 15px;
        background-color: #f8f9fa;
        border-radius: 5px;
    }
    .plan-selection-message {
        color: #dc3545;
        font-weight: 500;
        margin-bottom: 10px;
    }
    .plan-selection-info {
        color: #6c757d;
        font-size: 14px;
    }
    .form-group label {
        font-weight: 500;
    }
    .required-mark {
        color: red;
    }
    #service-section {
        margin-top: 20px;
        min-height: 200px;
    }
    #service-label {
        display: block;
        margin-bottom: 10px;
        font-weight: 500;
    }
    #ServiceViewer {
        margin-top: 10px;
        min-height: 150px;
        max-height: 300px;
        overflow-y: auto;
        overflow-x: auto;
        padding: 10px;
        border-radius: 4px;
    }
    /* Ensure proper scrolling for service content */
    #ServiceViewer::-webkit-scrollbar {
        width: 8px;
        height: 8px;
    }
    #ServiceViewer::-webkit-scrollbar-track {
        background: #f1f1f1;
        border-radius: 4px;
    }
    #ServiceViewer::-webkit-scrollbar-thumb {
        background: #888;
        border-radius: 4px;
    }
    #ServiceViewer::-webkit-scrollbar-thumb:hover {
        background: #555;
    }
    #ServiceViewer table th, #ServiceViewer table td {
        padding: 4px;
    }
    #ServiceViewer table tr.header {
        font-weight: bold;
        border: #999 1px solid;
    }
    #ServiceViewer table tr.header td, #ServiceViewer table tr.header th {
        padding: 6px;
    }
    #ServiceViewer table {
        border: #999 1px solid;
    }
    .action-buttons {
        text-align: right;
        padding-top: 20px;
        border-top: 1px solid #dee2e6;
        margin-top: 20px;
    }
    /* Fix for modal interactions */
    .blockUI.blockOverlay {
        z-index: 1050 !important;
    }
    .blockUI.blockMsg {
        z-index: 1051 !important;
    }
</style>

<!-- jQuery UI and blockUI should already be loaded by the parent page -->

<script type="text/javascript">
    var previousrequest;

    // Add form pre-submission handler to include address data
    window.beforeFormSubmit = function() {
        // Get the original form data from sessionStorage
        var addressData = sessionStorage.getItem('addressUpdateData');
        var form = document.getElementById('change-plan-location-form');

        if (addressData && form) {
            try {
                var dataArray = JSON.parse(addressData);
                // Remove any existing hidden fields to avoid duplicates
                $('input[type="hidden"][data-address="true"]').remove();

                for (var i = 0; i < dataArray.length; i++) {
                    // Skip subscriberIndex to avoid duplicates
                    if (dataArray[i].name.indexOf('subscriberIndex') === -1) {
                        var input = document.createElement('input');
                        input.type = 'hidden';
                        input.name = dataArray[i].name;
                        input.value = dataArray[i].value;
                        input.setAttribute('data-address', 'true');
                        form.appendChild(input);
                    }
                }
            } catch (e) {
                console.error('Error parsing address data:', e);
            }
        }
    };

    $(document).ready(function() {
        // Initialize form validation
        $('#change-plan-location-form').validate({
            errorPlacement: function(error, element) {
                error.insertAfter(element);
            }
        });

        // Define success callback first
        window.onSuccessExecute = function(data) {
            // Check for success - handle both string "0" and number 0
            var isSuccess = (data.statusCode == 0) || (data.statusCode === "0") ||
                           (data.statusText && data.statusText.indexOf('Request Processed Successfully') > -1);

            if (isSuccess) {
                // Show success message in parent window (outside the popup)
                if (parent && parent.showSuccessAlert) {
                    parent.showSuccessAlert(parent.$('body'), data.statusText || 'Plan switched and address updated successfully');
                }

                // Clear session storage
                sessionStorage.removeItem('availablePlansForNewLocation');
                sessionStorage.removeItem('addressUpdateData');
                sessionStorage.removeItem('currentPlanName');
                sessionStorage.removeItem('newCity');

                // Close popup immediately
                closePopup('plan-selection-dialog');

                // Refresh the parent page to show updated data
                setTimeout(function() {
                    if (parent && parent.location) {
                        parent.location.reload();
                    }
                }, 2000);
            } else {
                // Re-enable the submit button on failure
                $('#submitBtn').prop('disabled', false);

                // Show error message in parent window
                if (parent && parent.showErrorAlert) {
                    parent.showErrorAlert(parent.$('body'), data.statusText || 'Failed to update. Please try again.');
                } else {
                    showErrorAlert($('#change-plan-location-form'), data.statusText || 'Failed to update. Please try again.');
                }
            }
        };

        window.onErrorExecute = function(data) {
            // Re-enable the submit button on error
            $('#submitBtn').prop('disabled', false);

            // Show error message in parent window
            if (parent && parent.showErrorAlert) {
                if (data && data.statusText) {
                    parent.showErrorAlert(parent.$('body'), data.statusText);
                } else {
                    parent.showErrorAlert(parent.$('body'), 'An error occurred. Please try again.');
                }
            } else {
                // Fallback to local error alert if parent function not available
                if (data && data.statusText) {
                    showErrorAlert($('#change-plan-location-form'), data.statusText);
                } else {
                    showErrorAlert($('#change-plan-location-form'), 'An error occurred. Please try again.');
                }
            }
        };

        // Add a pre-submit handler to add address data and disable button
        $('#change-plan-location-form').on('submit.address', function(e) {
            // Disable the submit button to prevent multiple clicks
            $('#submitBtn').prop('disabled', true);

            // Add address data before the AJAX submission
            beforeFormSubmit();
            // Let the form continue to submit via AJAX
        });

        // Initialize AJAX form submission with custom callbacks
        // This must be called AFTER any other submit handlers
        // Pass customMsgFlag as true (6th parameter) to prevent automatic success message
        makeAjaxSubmit('change-plan-location-form', false, true, window.onSuccessExecute, window.onErrorExecute, true);

        // Handle plan selection change
        $("#productIndex").change(function() {
            var productIndex = $("#productIndex option:selected").val();
            var selectedOption = $("#productIndex option:selected");
            var productName = $.trim(selectedOption.text());

            // Extract just the plan name if there's a description
            if (productName.indexOf(' - ') > -1) {
                productName = $.trim(productName.split(' - ')[0]);
            }

            if(productIndex && productIndex != "") {
                // Show loading
                if (typeof $.blockUI !== 'undefined') {
                    $.blockUI({ message: "Loading services for selected plan..." });
                }

                // Cancel previous request if any
                if(previousrequest) {
                    previousrequest.abort();
                }


                // Load services for the selected plan
                var serviceUrl = '<%=renderServices%>&productName=' + encodeURIComponent(productName) + '&purchaseMode=1&subscriberIndex=<%=subscriberIndex%>';

                previousrequest = $.ajax({
                    url: serviceUrl,
                    type: 'GET',
                    success: function(data) {
                        $("#ServiceViewer").html(data);

                        // Show the service section
                        $("#service-section").show();

                        // Enable submit button
                        $("#submitBtn").prop('disabled', false);

                        if (typeof $.unblockUI !== 'undefined') {
                            $.unblockUI();
                        }
                    },
                    error: function(xhr, status, error) {
                        $("#ServiceViewer").html('<div class="alert alert-danger">Failed to load services. Please try again.</div>');
                        if (typeof $.unblockUI !== 'undefined') {
                            $.unblockUI();
                        }
                    }
                });
            } else {
                // Clear services and reset label
                $("#service-label").html('<liferay-ui:message key="PLAN_SELECT"/>');
                $("#ServiceViewer").empty();
                $("#submitBtn").prop('disabled', true);
            }
        });
    });
</script>

<alepo-core:div class="plan-selection-container">
    <form id="change-plan-location-form" name="<portlet:namespace/>fm" action="<%= switchPlanActionURL %>" method="POST">
        <input type="hidden" name="<portlet:namespace/>switchType" value="now" />
        <input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%= subscriberIndex %>" />

        <alepo-core:div class="plan-selection-header">
            <alepo-core:div class="plan-selection-message">
                <i class="fa fa-exclamation-triangle"></i>
                Your current plan "<%= currentPlanName %>" is not available in <%= newCity %>
            </alepo-core:div>
            <alepo-core:div class="plan-selection-info">
                Please select a new plan that is available in your new location to continue with the address update.
            </alepo-core:div>
        </alepo-core:div>

        <% if (StringUtils.isNotEmpty(errorMessage)) { %>
            <alepo-core:div class="alert alert-danger">
                <%= errorMessage %>
            </alepo-core:div>
        <% } %>

        <alepo-core:div class="form-group">
            <label for="productIndex">
                <liferay-ui:message key="SELECT_NEW_PLAN" />
                <span class="required-mark">*</span>
            </label>
            <select name="<portlet:namespace/>productIndex" id="productIndex" class="form-control required">
                <option value=""> --- Select a Plan --- </option>
                <% if (rowMap != null && rowMap.length > 0) {
                    for (int index = 0; index < rowMap.length; index++) {
                        Map<String, String> objMap = rowMap[index];
                        String planName = objMap.get("planName");
                        String planIndexStr = objMap.get("planIndex");
                        String description = objMap.get("description");

                        // Don't show current plan in the list
                        if (planName != null && !planName.equalsIgnoreCase(currentPlanName)) { %>
                            <option value="<%=planIndexStr%>"><%=planName%></option>
                        <% }
                    }
                } else { %>
                    <option value="" disabled>No plans available for your location</option>
                <% } %>
            </select>
        </alepo-core:div>

        <alepo-core:div class="form-group" id="service-section">
            <alepo-core:div id="ServiceViewer">
                <!-- Services will be loaded here -->
            </alepo-core:div>
        </alepo-core:div>

        <alepo-core:div class="form-group">
            <label for="operationComment">
                <liferay-ui:message key="Comments" />
                <span class="required-mark">*</span>
            </label>
            <textarea id="operationComment" name="<portlet:namespace/>operationComment"
                      class="form-control required" rows="3" maxlength="750"
                      placeholder="Please provide reason for this change"></textarea>
        </alepo-core:div>


        <alepo-core:div class="action-buttons">
            <button type="button" class="cancel-button" onclick="closePopup('plan-selection-dialog');">
                <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key='CANCEL'/>
            </button>
            <button type="submit" id="submitBtn" class="btn btn-primary update-button" disabled>
                <i class="fa fa-check"></i><liferay-ui:message key='UPDATE_ADDRESS_AND_SWITCH_PLAN'/>
            </button>
        </alepo-core:div>
    </form>
</alepo-core:div>