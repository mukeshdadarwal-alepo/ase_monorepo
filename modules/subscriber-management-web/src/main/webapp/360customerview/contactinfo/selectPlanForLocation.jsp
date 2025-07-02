<%@ include file="../../init.jsp" %>
<%@ page import="com.alepo.se.crm.pc.model.Plan" %>
<%@ page import="com.alepo.se.crm.pc.service.PlanLocalServiceUtil" %>
<%@ page import="com.alepo.se.administrator.conf.ConfUtil" %>
<%@ page import="com.liferay.portal.kernel.util.GetterUtil" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Map" %>

<%
    String subscriberIndex = ParamUtil.getString(request, "subscriberIndex");
    String currentPlanName = ParamUtil.getString(request, "currentPlanName");
    String newCity = ParamUtil.getString(request, "newCity");

    // Also try to get from session storage fallback
    if (Validator.isNull(currentPlanName)) {
        currentPlanName = "Current Plan";
    }
    if (Validator.isNull(newCity)) {
        newCity = "new location";
    }

    // Get the location index for the new city
    long newLocationIndex = 0;
    Map<String, String> allowedLocations = ConfUtil.getInstance().getKeyValues("allowedplanlocations", "");
    if (allowedLocations != null && allowedLocations.containsKey(newCity)) {
        newLocationIndex = GetterUtil.getLong(allowedLocations.get(newCity), 0);
    }

    // Fetch available plans for the location (including locationIndex = 0 for "All")
    List<Plan> serverPlans = new ArrayList<>();
    try {
        // Query to get plan indices for the location
        String query = "SELECT DISTINCT PLANINDEX FROM locationplanmappings " +
                "WHERE (LOCATIONINDEX = " + newLocationIndex + " OR LOCATIONINDEX = 0) " +
                "AND companyId = " + themeDisplay.getCompanyId();

        List<?> results = com.alepo.se.administrator.service.CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, 1000);

        if (results != null) {
            for (Object result : results) {
                long planIndex = 0;

                if (result instanceof Object[]) {
                    Object[] row = (Object[]) result;
                    if (row != null && row.length > 0) {
                        planIndex = GetterUtil.getLong(row[0], 0);
                    }
                } else if (result instanceof Number) {
                    planIndex = GetterUtil.getLong(result, 0);
                }

                if (planIndex > 0) {
                    try {
                        Plan plan = PlanLocalServiceUtil.getPlan(planIndex);
                        if (plan != null && plan.isActive()) {
                            serverPlans.add(plan);
                        }
                    } catch (Exception e) {
                        // Skip plans that can't be loaded
                    }
                }
            }
        }
    } catch (Exception e) {
        // If query fails, try to get all active plans as fallback
        try {
            // Get all active plans for the company
            List<Plan> allPlans = PlanLocalServiceUtil.getPlans(0, 1000);
            for (Plan plan : allPlans) {
                if (plan.isActive() && plan.getCompanyId() == themeDisplay.getCompanyId()) {
                    serverPlans.add(plan);
                }
            }
        } catch (Exception ex) {
            // Handle error - no plans available
        }
    }

    // Create action URL for plan switch
    PortletURL switchPlanURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    switchPlanURL.setParameter("CMD", "switchPlanAndUpdateAddress");
    switchPlanURL.setParameter("subscriberIndex", subscriberIndex);
%>

<style>
    .plan-selection-container {
        padding: 20px;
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
    .plan-list {
        max-height: 300px;
        overflow-y: auto;
        border: 1px solid #dee2e6;
        border-radius: 5px;
        padding: 10px;
        margin-bottom: 20px;
    }
    .plan-item {
        padding: 10px;
        margin-bottom: 10px;
        border: 1px solid #e9ecef;
        border-radius: 3px;
        cursor: pointer;
        transition: all 0.2s;
    }
    .plan-item:hover {
        background-color: #f8f9fa;
        border-color: #007bff;
    }
    .plan-item.selected {
        background-color: #e7f3ff;
        border-color: #007bff;
    }
    .plan-name {
        font-weight: 500;
        margin-bottom: 5px;
    }
    .plan-details {
        font-size: 14px;
        color: #6c757d;
    }
    .action-buttons {
        text-align: right;
        padding-top: 15px;
        border-top: 1px solid #dee2e6;
    }
</style>

<script>
    var selectedPlanIndex = null;
    var availablePlans = [];

    // Server-side plans data
    var serverPlans = [
        <% for (int i = 0; i < serverPlans.size(); i++) {
            Plan plan = serverPlans.get(i);
        %>
        {
            planIndex: <%= plan.getPlanIndex() %>,
            planName: '<%= plan.getPlanName().replace("'", "\\'") %>',
            description: '<%= (plan.getDescription() != null ? plan.getDescription().replace("'", "\\'") : "") %>',
            active: <%= plan.isActive() %>
        }<%= (i < serverPlans.size() - 1) ? "," : "" %>
        <% } %>
    ];

    // Load available plans
    $(document).ready(function() {
        // Also get values from sessionStorage if not passed via URL
        var storedPlanName = sessionStorage.getItem('currentPlanName');
        var storedCity = sessionStorage.getItem('newCity');

        if (storedPlanName && !$('.plan-selection-message').text().includes(storedPlanName)) {
            $('.plan-selection-message').html('<i class="fa fa-exclamation-triangle"></i> Your current plan "' + storedPlanName + '" is not available in ' + (storedCity || '<%= newCity %>'));
        }

        // Try to load from sessionStorage first
        var plansData = sessionStorage.getItem('availablePlansForNewLocation');
        if (plansData) {
            try {
                availablePlans = JSON.parse(plansData);
                console.log('Loaded ' + availablePlans.length + ' plans from sessionStorage');
            } catch (e) {
                console.error('Error parsing plans data:', e);
                availablePlans = [];
            }
        }

        // If no plans from sessionStorage or it's empty, use server plans
        if (!availablePlans || availablePlans.length === 0) {
            availablePlans = serverPlans;
            console.log('Using ' + availablePlans.length + ' plans from server');
        }

        // Display the plans
        displayPlans();
    });

    function displayPlans() {
        var planListHtml = '';
        if (availablePlans && availablePlans.length > 0) {
            for (var i = 0; i < availablePlans.length; i++) {
                var plan = availablePlans[i];
                planListHtml += '<div id="plan-' + plan.planIndex + '" class="plan-item" onclick="selectPlan(' + plan.planIndex + ', \'' + plan.planName + '\')">';
                planListHtml += '<div class="plan-name">' + plan.planName + '</div>';
                if (plan.description) {
                    planListHtml += '<div class="plan-details">' + plan.description + '</div>';
                }
                planListHtml += '</div>';
            }
            $('#plan-list-container').html(planListHtml);
            $('#no-plans-message').hide();
            $('#plans-section').show();
            $('#confirmPlanSwitch').show();
        } else {
            $('#no-plans-message').show();
            $('#plans-section').hide();
            $('#confirmPlanSwitch').hide();
        }
    }

    function selectPlan(planIndex, planName) {
        // Remove previous selection
        $('.plan-item').removeClass('selected');

        // Add selection to clicked plan
        $('#plan-' + planIndex).addClass('selected');

        // Store selected plan
        selectedPlanIndex = planIndex;

        // Enable confirm button
        $('#confirmPlanSwitch').prop('disabled', false);
    }

    function confirmPlanSwitch() {
        if (!selectedPlanIndex) {
            alert('Please select a plan');
            return;
        }

        // Get the original form data from sessionStorage
        var addressData = sessionStorage.getItem('addressUpdateData');
        var formData = '';

        if (addressData) {
            var dataArray = JSON.parse(addressData);
            for (var i = 0; i < dataArray.length; i++) {
                if (i > 0) formData += '&';
                formData += encodeURIComponent(dataArray[i].name) + '=' + encodeURIComponent(dataArray[i].value);
            }
        }

        // Add plan switch parameters
        formData += '&<portlet:namespace/>productIndex=' + selectedPlanIndex;
        formData += '&<portlet:namespace/>switchType=immediate';

        // Submit plan switch request
        $.ajax({
            url: '<%=switchPlanURL.toString()%>',
            type: 'POST',
            data: formData,
            dataType: 'json',
            beforeSend: function() {
                $('#confirmPlanSwitch').prop('disabled', true);
                $('#confirmPlanSwitch').html('<i class="fa fa-spinner fa-spin"></i> Processing...');
            },
            success: function(data) {
                if (data.statusCode === 'SUCCESS') {
                    // Clear session storage
                    sessionStorage.removeItem('availablePlansForNewLocation');
                    sessionStorage.removeItem('addressUpdateData');

                    // Close popup
                    Liferay.Popup.close(this);

                    // Show success message in parent window
                    parent.window.showSuccessAlert(parent.window.$('#addressdetails-fm'),
                        'Address updated successfully and plan switched to new location');

                    // Refresh parent page if needed
                    setTimeout(function() {
                        parent.window.location.reload();
                    }, 2000);
                } else {
                    alert(data.statusText || 'Failed to switch plan');
                    $('#confirmPlanSwitch').prop('disabled', false);
                    $('#confirmPlanSwitch').html('<i class="fa fa-check"></i> Confirm & Update Address');
                }
            },
            error: function() {
                alert('An error occurred while processing your request');
                $('#confirmPlanSwitch').prop('disabled', false);
                $('#confirmPlanSwitch').html('<i class="fa fa-check"></i> Confirm & Update Address');
            }
        });
    }
</script>

<div class="plan-selection-container">
    <form id="plan-selection-form">
        <div class="plan-selection-header">
            <div class="plan-selection-message">
                <i class="fa fa-exclamation-triangle"></i>
                Your current plan "<%= currentPlanName %>" is not available in <%= newCity %>
            </div>
            <div class="plan-selection-info">
                Please select a new plan that is available in your new location to continue with the address update.
            </div>
            <% if (serverPlans.size() > 0) { %>
            <div class="plan-selection-info" style="margin-top: 10px; font-size: 12px; color: #6c757d;">
                Found <%= serverPlans.size() %> available plan(s) for <%= newCity %> (including plans available for all locations)
            </div>
            <% } %>
        </div>

        <div id="no-plans-message" class="alert alert-warning" style="display:none;">
            <i class="fa fa-info-circle"></i> No plans are currently available for <%= newCity %>.
            Please contact customer support for assistance.
        </div>

        <div id="plans-section" style="display:none;">
            <h5>Available Plans in <%= newCity %>:</h5>
            <div class="plan-list" id="plan-list-container">
                <!-- Plans will be loaded dynamically from sessionStorage -->
            </div>
        </div>

        <div class="action-buttons">
            <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);">
                <i class="fa fa-times"></i> Cancel
            </button>
            <button type="button" id="confirmPlanSwitch" class="save-button" disabled onclick="confirmPlanSwitch()">
                <i class="fa fa-check"></i> Confirm & Update Address
            </button>
        </div>
    </form>
</div>