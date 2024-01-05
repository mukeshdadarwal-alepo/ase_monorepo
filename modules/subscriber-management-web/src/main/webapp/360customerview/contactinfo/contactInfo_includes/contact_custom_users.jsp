<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="java.util.Map"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%	
	//subscribers = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong((String) request.getParameter("recId")));
	PortletURL accountInforUpdateURL = renderResponse.createActionURL();
	accountInforUpdateURL.setParameter("userIndex",(String) request.getParameter("recId"));
	accountInforUpdateURL.setParameter("struts_action", "/ase/customerview_action");
	accountInforUpdateURL.setParameter("CMD", "updateSubscriberAdditionalInformation");
	accountInforUpdateURL.setParameter("ENTITY", Subscriber.class.getName());
	
	PortletURL openUpdatePp = renderResponse.createRenderURL();
	openUpdatePp.setParameter("struts_action", "/ase/customerdetailsdelete_action");
	openUpdatePp.setParameter("CMD", "OpenUpdatePopup"); 
	openUpdatePp.setParameter("formId", "customFieldsUsers-fm");
	openUpdatePp.setParameter("operationComment", "contactCustomUsersComments");
	String recId2 = (String) request.getParameter("recId");
	Subscriber	subscriberObject = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId2));	
%>


<script type="text/javascript">	
	jQuery(document).ready(function() {
		makeAjaxSubmit('customFieldsUsers-fm', false, false);
		$('#customFieldsUsers-fm td').each(function(){
			$(this).removeAttr("width");
		});
		$('#customFieldsUsers-fm label').each(function () { 
			$(this).parents("td:first").attr("width","32%");
		});
	});
</script>
<style type="text/css">
#customFieldsUsers-fm input[type=text]{
	width: 200px;
}
#customFieldsUsers-fm select{
	width: 210px;
}
</style>
<fieldset>
	<legend><liferay-ui:message key="ADDITIONAL_USERS_INFORMATION" /></legend>
	<form id="customFieldsUsers-fm" name="<portlet:namespace/>fm" action="<%= accountInforUpdateURL %>" method="POST">
	<input type="hidden" name="<portlet:namespace/>subscriberIndex" value="<%=subscriberOj.getSubscriberIndex()%>" />
		<customfields:customfields entity="Subscriber" recordId="<%=String.valueOf(subscriberObject.getSubscriberIndex())%>" />
		<br/>
		<hr/>
		<br/>
		<%if(currentState != SubscriberState.FINALIZED){%>
			<input class="update-button" type="Button" onClick="validateAndPopup('customFieldsUsers-fm','Update Custom Users Details', '<%=openUpdatePp.toString() %>');"  value="<liferay-ui:message key='UPDATE'/>">
		<%}%>
		<input type="hidden" name="<portlet:namespace/>operationComment" id="contactCustomUsersComments" />
	</form>
</fieldset>