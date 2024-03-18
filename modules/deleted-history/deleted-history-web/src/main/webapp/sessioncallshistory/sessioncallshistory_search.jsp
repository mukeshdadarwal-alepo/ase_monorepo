
<%@ include file="../init.jsp" %>


<%
	String userId="";
	if( request.getParameter("userId")!=null &&  !request.getParameter("userId").equals("")){
		userId = request.getParameter("userId");
	
	}
 %>
<script>
jQuery(document).ready(function() {
	
});
</script>
<div class="card">
    <form id="searchsessionCalls" class="searchForm">
        <div class="alepo-card-body">
            <div class="row px-4">
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div class="row px-4">
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label>
                                        <liferay-ui:message key="ACCOUNTING_LOG_USER_ID" />
                                    </label>
                                    <br />
                                    <select id="userId">
                                        <option value="eq">Is</option>
                                    </select>
                                    <input type="text" class="search" id="customerID" size="25" name="table.a.subscriberId" maxlength="253" searchCondition="userId">
                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label>
                                        <liferay-ui:message key="SUBSCRIPTION_IDENTIFIER" />
                                    </label>
                                    <br />
                                    <select id="SubscriptionIdentifier">
                                        <option value="eq">Is</option>
                                        <option value="sw">StartsWith</option>
                                        <option value="ew">EndsWith</option>
                                        <option value="like">Contains</option>
                                    </select>
                                    <input type="text" class="search" id="SubscriptionIdentifierValue" size="25" name="table.a.SubscriptionIdentifier" maxlength="253" searchCondition="SubscriptionIdentifier">
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div class="row px-4">
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="SUBSCRIPTION_TYPE" /></label>
                                    <br/>
                                    <select class="search" name="table.a.SubscriptionType" searchCondition="subscriptionType" >
                                        <option value="">Select</option>
                                        <%	Map<String, String> subscriptionTypes = ConfUtil.getInstance().getConfiguration("admin","", "SubscriptionTypes");
                                            Iterator<Map.Entry<String, String>> itr1 = subscriptionTypes.entrySet().iterator();
                                            while (itr1.hasNext()) {
                                                Map.Entry<String, String> e1 = itr1.next();
                                        %>
                                                <option value="<%=e1.getKey()%>"><%=e1.getValue()%></option>
                                        <%	}	%>
                                    </select>
                                </div>
                            </div>
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="sessionCalls_eventType" /></label>
                                    <br/>
                                    <select class="search" name="table.a.EventType" searchCondition="eventType" >
                                        <option value="">Select</option>
                                        <%	Map<String, String> eventTypes = ConfUtil.getInstance().getConfiguration("admin","", "EventTypes");
                                            Iterator<Map.Entry<String, String>> itr2 = eventTypes.entrySet().iterator();
                                            while (itr2.hasNext()) {
                                                Map.Entry<String, String> e2 = itr2.next();
                                        %>
                                                <option value="<%=e2.getKey()%>"><%=e2.getValue()%></option>
                                        <%	}	%>
                                    </select>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <div class="row px-4">
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <div>
                                        <div>
                                            <label><liferay-ui:message key="START_TIME" /></label>
                                        </div>
                                        <select id="fromDateCheck" style="display: none;">
                                            <option value="ge">Greater Than Equals</option>
                                        </select>
                                        <input type="text" size="25" class="fromDate search sqlDate" name="table.a.StartTime" searchCondition="fromDateCheck" readonly="readonly" />
                                    </div>
                                    <div style="margin-top: 2%;">
                                        <div>
                                            <label><liferay-ui:message key="ACCOUNTING_LOG_ACCT_DATE" /></label>
                                        </div>
                                        <select id="toDateCheck" style="display: none;">
                                            <option value="le">Less Than Equals</option>
                                        </select>
                                        <input type="text" size="25" class="toDate search sqlDate" name="table.a.EndTime" searchCondition="toDateCheck" readonly="readonly" />
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <br/>
            <hr>
            <br/>
            <div class="actions alepo-card-footer p-3 mx-2">
                <input id="search-button" TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="oTableAccountingSummaryLog.draw(true); return false;"/>
                <input id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchsessionCalls');oTableAccountingSummaryLog.draw(true);"/>
                <input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onClick="toggleSearch('#searchsessionCalls','#alepo-accountingSummarylog-list');" />
            </div>
        </div>
    </form>
</div>