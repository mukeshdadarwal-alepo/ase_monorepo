        <%@ include file="../init.jsp"%>
        <%@page import="com.alepo.se.crm.subscriber.enums.SubscriberState" %>
        <%@page import="com.alepo.se.crm.subscriber.action.utils.AvailableServiceUtil" %>
<%
    Log logger = null;
    try {

        logger = LogFactoryUtil.getLog("addonservices_form_jsp");
        PortletURL purchaseServiceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
        purchaseServiceURL.setParameter("CMD", "purchaseService");
        String serviceName = ParamUtil.getString(request, "serviceName");
        String serviceOptionName = ParamUtil.getString(request, "serviceOptionName");
        Services service = ServicesLocalServiceUtil.getServices(serviceName);
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionName);
        Long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex");
        logger.debug("subscriberIndex : " + subscriberIndex);
        String subscriberId = ParamUtil.getString(request, "subscriberId");
        logger.debug("subscriberId : " + subscriberId);
        //getting all the services of user
        Map<String, Object> responseMap = new HashMap<String, Object>();
        Set<String> serviceSet = new HashSet<String>();
        int tempCount = 1;
        Map<String, String>[] rowMap = AvailableServiceUtil.getAvailableServiceRowMap(subscriberId, serviceName,serviceOptionName);

        String inv = "inventoryrepository_WAR_inventorymanagement";
        long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, inv);
        PortletURL url = PortletURLFactoryUtil.create(request, inv, plidVal, PortletRequest.RENDER_PHASE);
        url.setParameter("mvcPath", "/inventoryrepository/inventory_popup.jsp");
        url.setParameter("CMD", "popup");
        url.setParameter("subscriberIndex", "" + subscriberIndex);
        url.setWindowState(LiferayWindowState.POP_UP);
        url.setParameter("counter", "");
        int counter = 0;

        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
        SubscriberState currentState = subscriber.getState();
        boolean callingJSPFlag = true;

        Date currentTime = new Date();

%>


<script type="text/javascript">
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-addonservices-fm', false, true);
});
function onSuccessExecute(data){
	$('#reload-account-summary').click();
	parent.oTableAddonServices.draw(true);
	parent.oTableManageAddonServices.draw(true);
}
</script>
<alepo-core:div class="container-fluid">
<legend><label>
	<liferay-ui:message key="Purchase Services" /></label>
</legend>


<div class="card">
<form id="alepo-addonservices-fm" name="<portlet:namespace/>fm" action="<%=purchaseServiceURL%>" method="POST">
<div class="alepo-card-body">
	<div>
	<%if (subscriber.getState().equals(SubscriberState.UNAPPROVED)) {%>
        <liferay-ui:message key="USER_NOT_APPROVED_MESSAGE" />
        <%} else if (subscriber.getState().equals(SubscriberState.EXPIRED)) {%>
        <liferay-ui:message key="USER_ACCOUNT_IS_EXPIRED_MESSAGE" />
        <% } else if (subscriber.getState().equals(SubscriberState.FINALIZED)) { %>
        <liferay-ui:message key="USER_ACCOUNT_IS_FINALIZED_MESSAGE" />
        <%}%>
	</div>
	<%@ include file="addonservices_content_purchase.jsp"%>
</div>	
	<div class="actions alepo-card-footer pt-3 mr-0 pr-0 p-3 mx-2">
		<% if (subscriber.getState().equals(SubscriberState.ACTIVE)) { %>
		<input class="update-button" type="submit" value="<liferay-ui:message key="PURCHASE" />">
		<% } %>
		<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this)" />
	</div>
</form>
</div>
</alepo-core:div>
        <%} catch (Exception e) {
            logger.error("Error occurred: " + e.getMessage());
        }%>