<%@include file="../init.jsp" %>
<script type="text/javascript">
var oTableCustomerDetails;
function callSearch()
	{
		 if($('#<portlet:namespace/>country').val() > 0)
         {
                 $('#countryValue').val($('#<portlet:namespace/>country').val());
         }
         else
         {
                $('#countryValue').val("");
         }
         if($('#<portlet:namespace/>state').val() > 0)
         {
                 $('#stateValue').val($('#<portlet:namespace/>state').val());
         }
         else
         {
                 $('#stateValue').val("");
         }
	oTableCustomerDetails.draw(true);
	oTableDeletedCustomerDetails.draw(true);
}
</script>
<div>
	<liferay-portlet:renderURL varImpl="searchURL">
		<portlet:param name="mvcPath" value="/subscriberdetails/search.jsp" />
		<portlet:param name="CMD" value="searchGlobal"/>
	</liferay-portlet:renderURL>
</div>

<%
	String nameString = "CUSTOMER_DETAILS";
	if(isShowable("sendSms"))nameString += ",CUSTOMER_DETAILS_SEND_SMS";
	if(isShowable("sendEmail"))nameString += ",CUSTOMER_DETAILS_SEND_EMAIL";
%>











<alepo-core:div class="card" id="alepo-liferay-tabs">
<liferay-ui:tabs names="<%=nameString %>" refresh="false">
	<liferay-ui:section>
		<alepo-core:div class="row px-3">
			<alepo-core:div class="col-md-12 pb-2">
				<jsp:include page="/subscriberdetails/subscriberdetails_list.jsp" />
			</alepo-core:div>
		</alepo-core:div>
	</liferay-ui:section>	

	<liferay-ui:section>
		<div dependson="sendSMS">
			<jsp:include page="/subscriberdetails/sendSmsToSubscribers.jsp" />
		</div>	
		</liferay-ui:section>

	<liferay-ui:section>
		<div dependson="sendEmail">
				<jsp:include page="/subscriberdetails/sendEmailToSubscribers.jsp" />
		</div>
	</liferay-ui:section>
</liferay-ui:tabs>
</alepo-core:div>	