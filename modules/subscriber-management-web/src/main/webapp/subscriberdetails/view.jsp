<%@page import="com.liferay.portal.kernel.dao.search.SearchContainer"%>
<%@include file="../init.jsp" %>

<%@page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%
	String redirect = currentURL;
	
	PortletURL portletURL = renderResponse.createRenderURL();
	portletURL.setParameter("struts_action", "/ase/subscriberdetails_action");
	portletURL.setParameter("CMD", "view");
	boolean isGlobalSearchEnabled = GetterUtil.getBoolean(PropsUtil.get("alepo.globalsearch.enabled"), false);
%>
<br/>

<script type="text/javascript">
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
		oTableCustomerDetails.fnDraw(true);
	}
</script>
<div>
	<liferay-portlet:renderURL varImpl="searchURL">
		<portlet:param name="struts_action" value="/ase/subscriberdetails_action" />
		<portlet:param name="CMD" value="searchGlobal"/>
	</liferay-portlet:renderURL>
</div>

<%
	String nameString = "CUSTOMER_DETAILS";
	if(isShowable("sendSms"))nameString += ",CUSTOMER_DETAILS_SEND_SMS";
	if(isShowable("sendEmail"))nameString += ",CUSTOMER_DETAILS_SEND_EMAIL";
%>
<alepo-core:help name="manageCustomers-guide"/>

<form action="<%=searchURL%>" method="get" name="<portlet:namespace />fm1" onSubmit="submitForm(this); return false;">

	<%if(isGlobalSearchEnabled) {%>
	<liferay-portlet:renderURLParams varImpl="searchURL" />
	<input name="<portlet:namespace />redirect" type="hidden" value="<%= HtmlUtil.escape(currentURL) %>" />
	
		<div class="portlet-toolbar search-form" align="left">
			<input id="CustomerSearchKeywords" name="<portlet:namespace />keywords" size="45" placeholder="Customer Search" class="globalSearchInput" type="text" />
			<input type="submit" value="" id="alepoCustomerSearch" class="alepoGlobalSearch" border="0" style="vertical-align:top;"/>
		</div>
	<%} %>
	
</form>
<div>
	<fieldset>
		<legend ><liferay-ui:message key="CUSTOMER_DETAILS_SEARCH"/></legend>	
		<jsp:include page="subscriberdetails_search.jsp" />
	</fieldset>
</div>
<liferay-ui:tabs names="<%=nameString %>" refresh="false">
	<liferay-ui:section>
		<fieldset><legend><liferay-ui:message key="CUSTOMER_DETAILS_LIST"/></legend>
			<jsp:include page="subscriberdetails_list.jsp" />
		</fieldset>
	</liferay-ui:section>

	<liferay-ui:section>
		<div dependson="sendSMS">
			<jsp:include page="sendSmsToSubscribers.jsp" />
		</div>
	</liferay-ui:section>

	<liferay-ui:section>
		<div dependson="sendEmail">
			<jsp:include page="sendEmailToSubscribers.jsp" />
		</div>
	</liferay-ui:section>
</liferay-ui:tabs>