<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.util.Map"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%	
	String recId1 = (String) request.getParameter("recId");
	SubscriberDetail subscriberDetailObject =SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId1));
	
	
	actionURL.setParameter("struts_action", "/ase/customerview_action");
	actionURL.setParameter("userIndex",(String) request.getParameter("recId"));
	actionURL.setParameter("CMD", "updateSubscriberDetailAdditionalInformation");
	actionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
	
	PortletURL openUpdatePopup1 = renderResponse.createRenderURL();
	openUpdatePopup1.setParameter("struts_action", "/ase/customerdetailsdelete_action");
	openUpdatePopup1.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePopup1.setParameter("formId", "customFields-fm");
	openUpdatePopup1.setParameter("operationComment", "operationComment4");
%>

<script type="text/javascript">	
	jQuery(document).ready(function() {
		makeAjaxSubmit('customFields-fm', false, true);
		$('#customFields-fm td').each(function(){
			$(this).removeAttr("width");
		});
		$('#customFields-fm td').each(function () { 
			$(this).parents("td:first").attr("width","32%");
		});
		$('#customFields-fm label').each(function () { 
			$(this).parents("td:first").attr("width","32%");
		});
	});
</script>
<style type="text/css">
#customFields-fm input[type=text]{
	width: 200px;
}
#customFields-fm select{
	width: 210px;
}
</style>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/custom.js"></script>
<link href="<%=ctxPath%>/html/css/custom.css?14" rel="stylesheet" type="text/css" />	
<fieldset>
	<legend><liferay-ui:message key="ADDITIONAL_INFORMATION" /></legend>
	<form id="customFields-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<customfields:customfields entity="SubscriberDetail" recordId="<%=String.valueOf(subscriberDetailObject.getUserIndex())%>" />
		<br/>
		<hr/>
		<br/>
		<div>
		<%if(currentState != SubscriberState.FINALIZED){%>
			<input class="update-button" type="Button" onClick="validateAndPopup('customFields-fm','Update Custom Details', '<%=openUpdatePopup1.toString() %>');"  value="<liferay-ui:message key='UPDATE'/>">
		<%} %>
		</div>	
		<input type="hidden" name="<portlet:namespace/>operationComment" id="operationComment4" />
	</form>
</fieldset>