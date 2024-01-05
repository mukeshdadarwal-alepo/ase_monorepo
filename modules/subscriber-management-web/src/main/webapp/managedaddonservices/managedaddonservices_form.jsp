
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>
<%@page import="com.alepo.product.ase.service.ServiceParametersLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ServiceParameters"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.HashSet"%>
<%@page import="java.util.*"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>
<%
    Log logger = LogFactoryUtil.getLog("managedaddonservices_form_jsp");
    PortletURL updateURL = renderResponse.createActionURL();
    updateURL.setParameter("CMD", "updateSubscriberService");
    updateURL.setParameter("struts_action", "/ase/customerdetails_action");
    String serviceName = request.getParameter("Name");
    String serviceOptionName = request.getParameter("OptionName");
    String userIndex = (String) request.getParameter("userIndex");
    String serviceTransactionIndex =  request.getParameter("serviceTransactionIndex");
    System.out.println("userIndex : " + userIndex);
    String userIdd = (String) request.getParameter("subscriberId");
    String expiredServiceCall =  (String) request.getParameter("expiredServiceCall");
    System.out.println("userIdd : " + userIdd);
    Services service=ServicesLocalServiceUtil.getServices(serviceName);
    //getting all the services of user
    //logger.info("------------usersservices.jsp-------------");
    Map<String, Object> responseMap = new HashMap<String, Object>();
    Set<String> serviceSet = new HashSet<String>();
    int tempCount = 1;
    Map<String, String>[] rowMap = new Map[0];
    DelegateContext context = new DelegateContext();
	if(StringUtils.isNotEmpty(expiredServiceCall))
	{
		context.setOperationCode("getUsersExpiredServices");
	}
	else
	{
		context.setOperationCode(Operations.GET_USERS_SERVICES);
	}
    context.setValue("subscriberId", userIdd);
    DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context);
    if (delegateResponse.getStatusCode() == 0)
    {
        if (delegateResponse.getKeyparamMap().size() != 0)
        {
            responseMap = delegateResponse.getKeyparamMap();
            if (responseMap.containsKey("rowMap"))
            {
                rowMap = (Map<String, String>[]) responseMap.get("rowMap");
                logger.debug("rowmap size---" + rowMap.length);
            }
        }
    }
    
    String inv="inventoryrepository_WAR_inventorymanagement5231";
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, inv);
	
	PortletURL url = new PortletURLImpl(request, inv, plidVal, PortletRequest.RENDER_PHASE);
	url.setParameter("struts_action", "/ase/inventoryrepository_action");
	url.setParameter("CMD", "popup");
	url.setParameter("subscriberIndex", ""+userIndex);
	url.setWindowState(LiferayWindowState.EXCLUSIVE);
	url.setParameter("counter", "");
	int counter = 0;
	
	
	
	boolean callingJSPFlag=false;
%>

<%@page import="com.alepo.product.customclass.Operations"%><script type="text/javascript">
jQuery(document).ready(function() {
	makeAjaxSubmit('alepo-manageservice-fm', false, true);
});

function onSuccessExecute(data){
	loadLeftTreePane();
	<%if(service.isExternalActivationRequired()){%>
		$('.response').remove();
		$('#alepo-manageservice-fm').parent('<fieldset>').before('<span class="response portlet-msg-success"> <liferay-ui:message key="EXTERNAL_ORDER_MESSAGE"/></span>');    
	<%}%> 
	$('#savebutton').hide();	
	$('#reload-account-summary').click();
	oTableManageAddonServices.fnDraw(true);
	oTableAddonServices.fnDraw(true);	
	
}

</script>

<fieldset>
<form id="alepo-manageservice-fm" name="<portlet:namespace/>mangeservice-fm" action="<%=updateURL%>" method="POST">
	
	<%@ include file="addonservices_content.jsp"%>
	<div class="actions">
		<input type="submit" id="savebutton" class="save-button" value="<liferay-ui:message key="UPDATE"/>" />
		<input type="button" class="cancel-button" 	value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);"/>
	</div>
</form>
</fieldset>
