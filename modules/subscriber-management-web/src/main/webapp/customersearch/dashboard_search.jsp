<%@ include file="../init.jsp" %>
<div class="card">
    <form id="alepo-searchUserAccounts-fm" name="<portlet:namespace/>fm"  method="POST">
      <h4 class="alepo-card-header generic-text-color">Search Customer</h4>
        <div class="alepo-card-body">
            <div class="row px-4">
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="USER_ID" /></label>
                    </div>
                    <div class="row pr-4">
                        <input class="search userId" type="text" size="16" name="table.Users.userID" searchCondition="userId">
                    </div>
                </div>
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="MOBILE" /></label>
                    </div>
                    <div class="row">
                        <input class="search mobile" type="text" size="16" name="table.userDetails.mobile" searchCondition="mobile">
                    </div>
                </div>
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="FIRST_NAME" /></label>
                    </div>
                    <div class="row pr-4">
                        <input class="search firstName" type="text" size="16" name="table.userDetails.firstName" searchCondition="firstName">
                    </div>
                </div>
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="LAST_NAME" /></label>
                    </div>
                    <div class="row">
                        <input class="search lastName" type="text" size="16" name="table.userDetails.lastName" searchCondition="lastName">
                    </div>
                </div>

            </div>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <button type="submit" id="search-button" class="search-button"><i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH_BUTTON"/></button>
        </div>
    </form>
    </div>