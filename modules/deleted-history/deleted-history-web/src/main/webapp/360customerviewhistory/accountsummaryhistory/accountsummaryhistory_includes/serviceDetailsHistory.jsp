<%
    long productIndex = usersHistoryObject.getPlanIndex();
    Plan plan = PlanLocalServiceUtil.getPlan(productIndex);
    String productName = "";
    String description = "";

    if (plan != null) 
    {
        productName = plan.getPlanName();
        description = plan.getDescription();
    }
%>

<alepo-core:div class="card customer360card col-md-12 serviceDetailsCard">
    <div class="customer-card-header">
        <h4>
            <liferay-ui:message key="SERVICE_DETAILS"/>
        </h4>
    </div>
    <div class="alepo-card-body">
        <alepo-core:div class="row nowrap">
            <div class="col-lg-4 col-md-4 col-xs-4">
                <label>
                    <liferay-ui:message key="PRODUCT"/>
                </label>
            </div>
            <div class="col-lg-8 col-md-8 col-xs-8">
                <span class="productName"><%= productName %></span>
            </div>
        </alepo-core:div>

        <alepo-core:div class="row nowrap">
            <div class="col-lg-4 col-md-4 col-xs-4">
                <label>
                    <liferay-ui:message key="PRODUCT_DESCRIPTION"/>
                </label>
            </div>
            <div class="col-lg-8 col-md-8 col-xs-8">
                <span class="productDescription"><%= description %></span>
            </div>
        </alepo-core:div>
    </div>
</alepo-core:div>