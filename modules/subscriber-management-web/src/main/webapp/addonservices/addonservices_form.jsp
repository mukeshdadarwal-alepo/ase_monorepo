<%@ include file="../init.jsp"%>



























<%try{%>
<%
	Log logger=LogFactoryUtil.getLog("addonservices_form_jsp");
    PortletURL purchaseServiceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    purchaseServiceURL.setParameter("CMD", "purchaseService");
    purchaseServiceURL.setParameter("mvcPath", "/ase/addonservices_action");
    String serviceName = ParamUtil.getString(request, "serviceName");
    String serviceOptionName = ParamUtil.getString(request, "serviceOptionName");
    Services service=ServicesLocalServiceUtil.getServices(serviceName);
    ServiceOptions serviceOption=ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionName);
    Long subscriberIndex = ParamUtil.getLong(request, "subscriberIndex");
    logger.debug("subscriberIndex : " + subscriberIndex);
    String subscriberId = ParamUtil.getString(request, "subscriberId");
    logger.debug("subscriberId : " + subscriberId);
    //getting all the services of user
    Map<String, Object> responseMap = new HashMap<String, Object>();
    Set<String> serviceSet = new HashSet<String>();
    int tempCount = 1;
    Map<String, String>[] rowMap = (Map<String, String>[])request.getAttribute("availableServiceRowMap");
    
    String inv="inventoryrepository_WAR_inventorymanagement5231";
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, inv);
	PortletURL url = new PortletURLImpl(request, inv, plidVal, PortletRequest.RENDER_PHASE);
	url.setParameter("mvcPath", "/ase/inventoryrepository_action");
	url.setParameter("CMD", "popup");
	url.setParameter("subscriberIndex", ""+subscriberIndex);
	url.setWindowState(LiferayWindowState.EXCLUSIVE);
	url.setParameter("counter", "");
	int counter = 0;
	
	Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
	boolean callingJSPFlag=true;
	
	Date currentTime=new Date();
		
%>

<style type="text/css">		
@import "<%=ctxPath%>/css/css_wizard/smart_wizard.css?<%=currentTime%>";
@import "<%=ctxPath%>/css/css_wizard/wizard_custom.css?<%=currentTime%>";
@import "<%=ctxPath%>/css/css_wizard/togglebutton.css?<%=currentTime%>";
.ui-dialog{
	top:0px !important;
	}
</style>

<script type="text/javascript">	
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-addonservices-fm', false, true);
});
function onSuccessExecute(data){
	$('#reload-account-summary').click();
	oTableAddonServices.draw(true);
	oTableManageAddonServices.draw(true);
}
</script>
<fieldset>
<form id="alepo-addonservices-fm" name="<portlet:namespace/>fm"	action="<%=purchaseServiceURL%>" method="POST">
	<div>
	<%if(subscriber.getState().equals(SubscriberState.EXPIRED)) {%>
			<liferay-ui:message key="USER_ACCOUNT_IS_EXPIRED_MESSAGE" />
	<% }else if(subscriber.getState().equals(SubscriberState.FINALIZED)){ %>
			<liferay-ui:message key="USER_ACCOUNT_IS_FINALIZED_MESSAGE" />
	<%}%>
	</div>
	<%@ include file="addonservices_content_purchase.jsp"%>
	<br/>
	<div class="actions">
		<% if (subscriber.getState().equals(SubscriberState.ACTIVE) || subscriber.getState().equals(SubscriberState.UNAPPROVED)) { %>
		<input class="update-button" type="submit" value="<liferay-ui:message key="PURCHASE" />">
		<% } %>
		<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this)" />
	</div>
</form>
</fieldset>
<%}catch(Exception e){
	e.printStackTrace();
}%>