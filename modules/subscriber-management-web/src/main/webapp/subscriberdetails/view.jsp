<%@include file="../init.jsp" %>
<%
	/* TODO: Review the usage of isGlobalSearchEnabled */
	/* boolean isGlobalSearchEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.globalsearch.enabled"), false); */
%>
<br/>
<script type="text/javascript">
var oTableCustomerDetails;
function callSearch()
	{
		if(document.getElementById('<portlet:namespace/>country').value > 0){
			document.getElementById('countryValue').value = document.getElementById('<portlet:namespace/>country').value;
		}else{
			document.getElementById('countryValue').value = "";
		}
		if(document.getElementById('<portlet:namespace/>state').value > 0){
			document.getElementById('stateValue').value = document.getElementById('<portlet:namespace/>state').value;
		}else{
			document.getElementById('stateValue').value = "";
		}
		oTableCustomerDetails.draw(true);
}
</script>

<%
	String nameString = "CUSTOMER_DETAILS";
	if(isShowable("sendSms"))nameString += ",CUSTOMER_DETAILS_SEND_SMS";
	if(isShowable("sendEmail"))nameString += ",CUSTOMER_DETAILS_SEND_EMAIL";
%>










<alepo-core:div>
	<jsp:include page="subscriberdetails_search.jsp" />
</alepo-core:div>

<alepo-core:div class="card">
<alepo-core:div id="alepo-liferay-tabs">
<liferay-ui:tabs names="<%=nameString %>" refresh="false">
	<liferay-ui:section>
		<alepo-core:div class="row px-3">
			<alepo-core:div class="col-md-12 px-0 pb-2">
				<jsp:include page="/subscriberdetails/subscriberdetails_list.jsp" />
			</alepo-core:div>
		</alepo-core:div>
	</liferay-ui:section>	

	<liferay-ui:section>
		<alepo-core:div class="card">
			<div dependson="sendSMS">
				<jsp:include page="/subscriberdetails/sendSmsToSubscribers.jsp" />
			</div>
		</alepo-core:div>	
		</liferay-ui:section>

	<liferay-ui:section>
		<div dependson="sendEmail">
				<jsp:include page="/subscriberdetails/sendEmailToSubscribers.jsp" />
		</div> 
	</liferay-ui:section>
</liferay-ui:tabs>
</alepo-core:div>
</alepo-core:div>	