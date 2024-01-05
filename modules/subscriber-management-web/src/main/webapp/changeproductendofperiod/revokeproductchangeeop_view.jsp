<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.util.DateUtil"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.PlanLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.Plan"%>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.InstalmentCharge"/>
<jsp:directive.page import="com.alepo.product.ase.service.InstalmentChargeLocalServiceUtil"/>
<%@page import="java.text.DecimalFormat"%>
<%
	String userIndex=String.valueOf(request.getParameter("userIndex"));
	final Log logger = LogFactoryUtil.getLog("revokeproductchangeeop_view.jsp");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	actionURL.setParameter("struts_action", "/ase/revokeendofperiod_action");
	actionURL.setParameter("CMD", "revokeSwitchProductEOP");
	actionURL.setParameter("subscriberIndex", userIndex);	
	
	
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('revoke-changeproduct-eop-fm', false, true);
	});
	function onSuccessExecute(data){
		$('.update-button').css('display','none');
		$('#reload-account-summary').click();
	}
	
</script>

<form id="revoke-changeproduct-eop-fm" name="<portlet:namespace/>fm"  action="<%= actionURL %>" method="POST">
	<fieldset>
	<table  class="taglib-search-iterator" >
		<alepo-core:tr>
	 			<alepo-core:td><label><liferay-ui:message key="EFFECTIVE_PLAN_AFTER_REVOKE"/></label></alepo-core:td>
				<alepo-core:td><%=subscriber.getProductName()%></alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
	 			<alepo-core:td><label><liferay-ui:message key="PLAN_CHANGE_REQUESTED"/><input type="hidden" name="listType" value="cancelSwitchPlanEop"/></label></alepo-core:td>
				<alepo-core:td><%=request.getAttribute("operationDate")!=null?DateUtil.getDate((Date) request.getAttribute("operationDate"),AjaxHelper.getAlepoDateTimeFormat(),Locale.getDefault()):" " %></alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
		
			<alepo-core:td> <input type="hidden" id="operation" name="<portlet:namespace/>onExpireAction" value="0">
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td colspan="2"><hr/> 
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td><label><liferay-ui:message key="Comments"/><font color="red">*</font></label> 
			</alepo-core:td>
			<alepo-core:td>
				 <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<br/>
	<hr/>
	<br/>
	
	 <alepo-core:div class="actions">
		<alepo-core:submit class="update-button" languageKey="UPDATE" />
		<alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
	</fieldset>
</form>
