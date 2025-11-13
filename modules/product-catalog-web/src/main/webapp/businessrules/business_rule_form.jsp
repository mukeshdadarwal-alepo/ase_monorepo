<jsp:directive.include file="../init.jsp"/>

<%@ page import="com.alepo.se.crm.pc.model.BusinessRule" %>
<%@ page import="com.alepo.se.crm.pc.service.BusinessRuleLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.util.ParamUtil" %>

<%
    String mode = ParamUtil.getString(request, "CMD", "form");
    boolean isEditMode = "edit".equals(mode);

    BusinessRule businessRule = null;
    long businessRuleIndex = 0L;

    if (isEditMode) {
        businessRuleIndex = ParamUtil.getLong(request, "businessRuleIndex");
        try {
            businessRule = BusinessRuleLocalServiceUtil.getBusinessRule(businessRuleIndex);
        } catch (Exception e) {
            // Handle error
        }
    }

    // Set default values for new rule
    String ruleId = businessRule != null ? businessRule.getRuleId() : "";
    String ruleName = businessRule != null ? businessRule.getRuleName() : "";
    String ruleDescription = businessRule != null ? businessRule.getRuleDescription() : "";
    String ruleCategory = businessRule != null ? businessRule.getRuleCategory() : "LOCATION";
    String attributeName = businessRule != null ? businessRule.getAttributeName() : "city";
    String operator = businessRule != null ? businessRule.getOperator() : "=";
    String value = businessRule != null ? businessRule.getValue() : "";
    String valueType = businessRule != null ? businessRule.getValueType() : "STRING";
    String ruleStatus = businessRule != null ? businessRule.getRuleStatus() : "ACTIVE";

    PortletURL actionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    actionURL.setParameter("javax.portlet.action", isEditMode ? "updateBusinessRule" : "createBusinessRule");

    PortletURL cancelURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    cancelURL.setParameter("mvcPath", "/businessrules/business_rules_list.jsp");
%>

<div class="container-fluid">
    <h2><%= isEditMode ? "Edit Business Rule" : "Create Business Rule" %></h2>

    <form action="<%= actionURL.toString() %>" method="post" id="businessRuleForm">
        <% if (isEditMode) { %>
        <input type="hidden" name="businessRuleIndex" value="<%= businessRuleIndex %>" />
        <% } %>

        <fieldset>
            <legend>Basic Information</legend>

            <div class="row">
                <div class="col-md-6">
                    <div class="form-group">
                        <label for="ruleId">Rule ID <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="ruleId" name="ruleId"
                               value="<%= ruleId %>" required <%= isEditMode ? "readonly" : "" %> />
                        <small class="form-text text-muted">Unique identifier (e.g., RULE_BOSTON_LOCATION)</small>
                    </div>
                </div>

                <div class="col-md-6">
                    <div class="form-group">
                        <label for="ruleName">Rule Name <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="ruleName" name="ruleName"
                               value="<%= ruleName %>" required />
                        <small class="form-text text-muted">Descriptive name for this rule</small>
                    </div>
                </div>
            </div>

            <div class="row">
                <div class="col-md-12">
                    <div class="form-group">
                        <label for="ruleDescription">Description</label>
                        <textarea class="form-control" id="ruleDescription" name="ruleDescription"
                                  rows="2"><%= ruleDescription %></textarea>
                    </div>
                </div>
            </div>

            <div class="row">
                <div class="col-md-6">
                    <div class="form-group">
                        <label for="ruleCategory">Category <span class="text-danger">*</span></label>
                        <select class="form-control" id="ruleCategory" name="ruleCategory" required>
                            <option value="LOCATION" <%= "LOCATION".equals(ruleCategory) ? "selected" : "" %>>Location-Based</option>
                            <option value="DEMOGRAPHIC" <%= "DEMOGRAPHIC".equals(ruleCategory) ? "selected" : "" %>>Demographic-Based</option>
                            <option value="FINANCIAL" <%= "FINANCIAL".equals(ruleCategory) ? "selected" : "" %>>Financial-Based</option>
                            <option value="CUSTOM" <%= "CUSTOM".equals(ruleCategory) ? "selected" : "" %>>Custom Field-Based</option>
                            <option value="ACCOUNT_STATUS" <%= "ACCOUNT_STATUS".equals(ruleCategory) ? "selected" : "" %>>Account Status</option>
                        </select>
                    </div>
                </div>

                <div class="col-md-6">
                    <div class="form-group">
                        <label for="ruleStatus">Status <span class="text-danger">*</span></label>
                        <select class="form-control" id="ruleStatus" name="ruleStatus" required>
                            <option value="ACTIVE" <%= "ACTIVE".equals(ruleStatus) ? "selected" : "" %>>Active</option>
                            <option value="INACTIVE" <%= "INACTIVE".equals(ruleStatus) ? "selected" : "" %>>Inactive</option>
                            <option value="DRAFT" <%= "DRAFT".equals(ruleStatus) ? "selected" : "" %>>Draft</option>
                        </select>
                    </div>
                </div>
            </div>
        </fieldset>

        <fieldset>
            <legend>Rule Condition</legend>

            <div class="row">
                <div class="col-md-4">
                    <div class="form-group">
                        <label for="attributeName">Attribute <span class="text-danger">*</span></label>
                        <select class="form-control" id="attributeName" name="attributeName" required
                                onchange="updateOperatorsAndValueType()">
                            <optgroup label="Location">
                                <option value="city" <%= "city".equals(attributeName) ? "selected" : "" %>>City</option>
                                <option value="state" <%= "state".equals(attributeName) ? "selected" : "" %>>State</option>
                                <option value="country" <%= "country".equals(attributeName) ? "selected" : "" %>>Country</option>
                                <option value="zipCode" <%= "zipCode".equals(attributeName) ? "selected" : "" %>>ZIP Code</option>
                            </optgroup>
                            <optgroup label="Demographics">
                                <option value="age" <%= "age".equals(attributeName) ? "selected" : "" %>>Age</option>
                                <option value="dateOfBirth" <%= "dateOfBirth".equals(attributeName) ? "selected" : "" %>>Date of Birth</option>
                            </optgroup>
                            <optgroup label="Account Status">
                                <option value="subscriberState" <%= "subscriberState".equals(attributeName) ? "selected" : "" %>>Subscriber State</option>
                                <option value="lockoutFlag" <%= "lockoutFlag".equals(attributeName) ? "selected" : "" %>>Lockout Flag</option>
                            </optgroup>
                            <optgroup label="Custom Fields">
                                <option value="customField1" <%= "customField1".equals(attributeName) ? "selected" : "" %>>Custom Field 1</option>
                                <option value="customField2" <%= "customField2".equals(attributeName) ? "selected" : "" %>>Custom Field 2</option>
                                <option value="customField3" <%= "customField3".equals(attributeName) ? "selected" : "" %>>Custom Field 3</option>
                                <option value="customField4" <%= "customField4".equals(attributeName) ? "selected" : "" %>>Custom Field 4</option>
                                <option value="customField5" <%= "customField5".equals(attributeName) ? "selected" : "" %>>Custom Field 5</option>
                            </optgroup>
                        </select>
                    </div>
                </div>

                <div class="col-md-3">
                    <div class="form-group">
                        <label for="operator">Operator <span class="text-danger">*</span></label>
                        <select class="form-control" id="operator" name="operator" required>
                            <option value="=" <%= "=".equals(operator) ? "selected" : "" %>>Equals (=)</option>
                            <option value="!=" <%= "!=".equals(operator) ? "selected" : "" %>>Not Equals (!=)</option>
                            <option value=">" <%= ">".equals(operator) ? "selected" : "" %>>Greater Than (>)</option>
                            <option value="<" <%= "<".equals(operator) ? "selected" : "" %>>Less Than (<)</option>
                            <option value=">=" <%= ">=".equals(operator) ? "selected" : "" %>>Greater or Equal (>=)</option>
                            <option value="<=" <%= "<=".equals(operator) ? "selected" : "" %>>Less or Equal (<=)</option>
                            <option value="IN" <%= "IN".equals(operator) ? "selected" : "" %>>In List (IN)</option>
                            <option value="NOT_IN" <%= "NOT_IN".equals(operator) ? "selected" : "" %>>Not In List</option>
                            <option value="BETWEEN" <%= "BETWEEN".equals(operator) ? "selected" : "" %>>Between</option>
                            <option value="CONTAINS" <%= "CONTAINS".equals(operator) ? "selected" : "" %>>Contains</option>
                            <option value="AGE_GREATER_THAN" <%= "AGE_GREATER_THAN".equals(operator) ? "selected" : "" %>>Age Greater Than</option>
                            <option value="AGE_LESS_THAN" <%= "AGE_LESS_THAN".equals(operator) ? "selected" : "" %>>Age Less Than</option>
                            <option value="AGE_BETWEEN" <%= "AGE_BETWEEN".equals(operator) ? "selected" : "" %>>Age Between</option>
                        </select>
                    </div>
                </div>

                <div class="col-md-3">
                    <div class="form-group">
                        <label for="value">Value <span class="text-danger">*</span></label>
                        <input type="text" class="form-control" id="value" name="value"
                               value="<%= value %>" required />
                        <small class="form-text text-muted">e.g., "Boston" or "18" or "Boston,NYC,LA"</small>
                    </div>
                </div>

                <div class="col-md-2">
                    <div class="form-group">
                        <label for="valueType">Value Type</label>
                        <select class="form-control" id="valueType" name="valueType">
                            <option value="STRING" <%= "STRING".equals(valueType) ? "selected" : "" %>>String</option>
                            <option value="INTEGER" <%= "INTEGER".equals(valueType) ? "selected" : "" %>>Integer</option>
                            <option value="DECIMAL" <%= "DECIMAL".equals(valueType) ? "selected" : "" %>>Decimal</option>
                            <option value="DATE" <%= "DATE".equals(valueType) ? "selected" : "" %>>Date</option>
                        </select>
                    </div>
                </div>
            </div>

            <div class="alert alert-info">
                <strong>Examples:</strong>
                <ul>
                    <li><strong>Location:</strong> city = Boston (allow subscribers from Boston)</li>
                    <li><strong>Age:</strong> age AGE_GREATER_THAN 18 (allow subscribers over 18)</li>
                    <li><strong>Multiple Cities:</strong> city IN Boston,NYC,LA (allow from multiple cities)</li>
                    <li><strong>Age Range:</strong> age AGE_BETWEEN 18,65 (allow ages 18-65)</li>
                </ul>
            </div>
        </fieldset>

        <div class="form-group">
            <button type="submit" class="btn btn-primary">
                <%= isEditMode ? "Update Rule" : "Create Rule" %>
            </button>
            <a href="<%= cancelURL.toString() %>" class="btn btn-secondary">Cancel</a>
        </div>
    </form>
</div>

<script type="text/javascript">
function updateOperatorsAndValueType() {
    var attribute = document.getElementById('attributeName').value;
    var operatorSelect = document.getElementById('operator');
    var valueTypeSelect = document.getElementById('valueType');

    // Update value type based on attribute
    if (attribute === 'age' || attribute === 'subscriberState' || attribute === 'lockoutFlag') {
        valueTypeSelect.value = 'INTEGER';
    } else if (attribute === 'dateOfBirth') {
        valueTypeSelect.value = 'DATE';
    } else {
        valueTypeSelect.value = 'STRING';
    }

    // Show/hide appropriate operators
    var allOptions = operatorSelect.options;
    for (var i = 0; i < allOptions.length; i++) {
        allOptions[i].style.display = '';
    }

    // Hide age-specific operators for non-age attributes
    if (attribute !== 'age' && attribute !== 'dateOfBirth') {
        for (var i = 0; i < allOptions.length; i++) {
            if (allOptions[i].value.startsWith('AGE_')) {
                allOptions[i].style.display = 'none';
            }
        }
    }
}

// Initialize on page load
document.addEventListener('DOMContentLoaded', function() {
    updateOperatorsAndValueType();
});
</script>
