<jsp:directive.include file= "360CustomerView.js.jsp"/>
<jsp:directive.include file= "accountSummaryScriptlet.jsp"/> 

<%
	Log loggerHERE = LogFactoryUtil.getLog("acccount and billing jsp");
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(recId));
	String subID=subscriberObj.getSubscriberId();
	DelegateContext updateUserCTX = new DelegateContext();
	updateUserCTX.setValue("subscriberId", subID);
	updateUserCTX.setOperationCode("getAAAUserDetails"); 
	DelegateResponse resp=DelegateHandler.getInstance().process(updateUserCTX);
	
	RestResponse respREST = new RestResponse(9001, "Status Not Set");
	
	long respSTATUS=0;
	try {
	if(resp.getStatusCode()==0)
	{
		Map<String, Object>[] rows = (Map[])resp.getKeyparamMap().get("rowMap");
	    JSONObject json = JSONFactoryUtil.createJSONObject();
		for (Map<String, Object> row : rows)
	      {
	      	for(Map.Entry entry:row.entrySet())
	      	{
	      		json.put(String.valueOf(entry.getKey()),String.valueOf(entry.getValue()));
	      	}
	      }
		respSTATUS = 200;
		respREST.setResponseObject(json);
	loggerHERE.info("AAA GetUser API Object: "+respREST.getResponseObject().toString());
	}
	loggerHERE.info("AAA GetUser API Response StatusCode:  "+respSTATUS);
	} catch (Exception e) {
	   loggerHERE.error("AAA GetUser API Response Exception: "+e.getMessage());
	}	
%>

<form id="alepo-acountSummary-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">


	<alepo-core:div class="row" style="padding:5px">
		
  		<c:if test="${quickLinksEnabled}"> 
			<alepo-core:div class="col-lg-2  col-md-2 col-sm-2">
				<%@ include file="accountsummary_includes/quickLink.jsp"%>
			</alepo-core:div>
  		</c:if> 
		<alepo-core:div class="col-lg-5  col-md-5 col-sm-5">
			<%@ include file="accountsummary_includes/account_and_billing.jsp"%>
		</alepo-core:div>
		<alepo-core:div class="col-lg-5  col-md-5 col-sm-5">
					<%@ include file="accountsummary_includes/subscription.jsp"%>
		</alepo-core:div>
		<c:if test="${not quickLinksEnabled}">
			<alepo-core:div class="col-lg-4  col-md-4">
				<%@ include file="accountsummary_includes/offers_and_reports.jsp"%>
			</alepo-core:div>
		</c:if>	
	</alepo-core:div>	 

	<alepo-core:div id="actions-alepo-acountSummary-fm">
		<input id="reload-account-summary" class="reset-button float-right" type="button" value="<liferay-ui:message key="REFRESH"/>" />
		<%if(isShowable("delete")){%>
		<input id="delete-button" class="delete-button float-right" type="Button"
		value="<liferay-ui:message key="CUSTOMER_DETAILS_DELETECUSTOMER"/>"
		onClick="modalPopup('Delete User', '<%=openDeletePopup.toString() %>',400,350);" />	
		<%}%>
		<%if(currentState != SubscriberState.FINALIZED){%>
			<%if(isShowable("SendSMS360")){%>
			<input type="button" class="sms-button view-button float-right" value="<liferay-ui:message key="CUSTOMER_DETAILS_SEND_SMS" />" onclick="sendSms();"/>
			<%}if(isShowable("SendEmail")){ %>
			<input type="button" class="email-button view-button float-right" value="<liferay-ui:message key="CUSTOMER_DETAILS_SEND_EMAIL" />" onclick="sendEmail();"/>
		<%} }%>
	</alepo-core:div>
</form>