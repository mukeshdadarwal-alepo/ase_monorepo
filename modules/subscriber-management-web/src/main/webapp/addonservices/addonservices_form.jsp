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

        PortletURL esimURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
        esimURL.setWindowState(LiferayWindowState.POP_UP);
        esimURL.setParameter("mvcPath", "/managedaddonservices/esimswitchservice.jsp");
        esimURL.setParameter("userId", subscriberId);

%>
<style>
.moon #ServiceViewer table tr.header {
    background: var(--alepo-dark700) !important;
</style>

<script type="text/javascript">
    jQuery(document).ready(function() {
        makeAjaxSubmit('alepo-addonservices-fm', false, true,false,false,false,false,true);
    });

    function onSuccessExecute(data){
        $('#reload-account-summary').click();
        parent.oTableAddonServices.draw(true);
        parent.oTableManageAddonServices.draw(true);
    }

    function onErrorExecute(data)
    {
        if (data.statusCode == 900100206){

            modalPopup('<liferay-ui:message key="ESIM_SWITCH_SERVICES"/>', '<%=esimURL%>','500','280','esimPopup');
        }
        else{
            showErrorAlert('', data.statusText);
        }
    }

    function forceCancellationOfEsimService()
    {
        var actionForm = document.getElementById('alepo-addonservices-fm');
        actionForm.action = actionForm.action + '&forceCancellationOfEsimService=true';
        document.getElementById('update-button').click();
    }
</script>
<alepo-core:div class="container-fluid">
<form id="alepo-addonservices-fm" name="<portlet:namespace/>fm" action="<%=purchaseServiceURL%>" method="POST">
	<div>
	    <%if(subscriber.getState().equals(SubscriberState.EXPIRED)) {%>
    			<liferay-ui:message key="USER_ACCOUNT_IS_EXPIRED_MESSAGE" />
    	<% }else if(subscriber.getState().equals(SubscriberState.FINALIZED)){ %>
    			<liferay-ui:message key="USER_ACCOUNT_IS_FINALIZED_MESSAGE" />
    	<%}%>
	</div>
	<%@ include file="addonservices_content_purchase.jsp"%>
	<div class="actions alepo-card-footer pt-3 mr-0 pr-0 p-3 mx-2">
		<% if (subscriber.getState().equals(SubscriberState.ACTIVE) || subscriber.getState().equals(SubscriberState.UNAPPROVED)) { %>
		<button type="submit" class="update-button" id="update-button">
            <i class="fa-solid fa-cart-shopping btn-icon"></i>
            <liferay-ui:message key="PURCHASE" />
        </button>
		<% } %>
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this)">
            <i class="fa-solid fa-xmark  btn-outline-icon"></i>
            <liferay-ui:message key="CANCEL" />
        </button>
	</div>
</form>
</alepo-core:div>
        <%} catch (Exception e) {
            logger.error("Error occurred: " + e.getMessage());
        }%>