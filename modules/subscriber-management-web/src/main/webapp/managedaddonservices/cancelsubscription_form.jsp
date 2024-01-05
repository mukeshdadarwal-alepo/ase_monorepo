<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.utils.UIHelper"%>
<%@page import="com.alepo.constants.ServiceState"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.service.facade.ServiceFacade"%>
<%@ include file="../init.jsp" %>
<%
    Log logger = LogFactoryUtil.getLog("canceladdonservices_form_jsp");
	Date currentTime=new Date();
    long subscriptionIdentifierIndex = ParamUtil.getLong(request, "subscriptionIdentifierIndex",0);
    String subscriberIndex = ParamUtil.getString(request,"subscriberIndex");
    String subscriberId = ParamUtil.getString(request,"subscriberId");
    String subscriptionType = ParamUtil.getString(request,"subscriptionType","");
    SubscriptionIdentifier subscriptionIdentifier=SubscriptionIdentifierLocalServiceUtil.getSubscriptionIdentifier(subscriptionIdentifierIndex);
    List<ServicesTransactions> serviceList=ServicesTransactionsLocalServiceUtil.getServiceTransactionsBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex,0);
    boolean omsFlag = subscriptionIdentifier.isExternalActivationRequired();
    PortletURL cancelSubscriptionURL = renderResponse.createActionURL();
	if(omsFlag)
	{
		cancelSubscriptionURL.setParameter("CMD", "cancelSubscription");
	}
	else
	{
		cancelSubscriptionURL.setParameter("CMD", "cancelService");
	}
    cancelSubscriptionURL.setParameter("struts_action", "/ase/managedaddonservices_action");
    cancelSubscriptionURL.setParameter("subscriptionIdentifierIndex",String.valueOf(subscriptionIdentifierIndex));
    cancelSubscriptionURL.setParameter("subscriptionType",subscriptionType);
    cancelSubscriptionURL.setParameter("subscriberId",subscriberId);
    OperationsEvent operationsEvent=OperationsEventLocalServiceUtil.getOperationsEvent("cancelSubscription");
    OperationsHistory operationsHistory=OperationsHistoryLocalServiceUtil.getByUserAndEventIndex(Long.parseLong(subscriberIndex), operationsEvent.getOperationsEventIndex());
    
    boolean requestAlreadyRaised=operationsHistory.getUpdateSummary().contains("subscriptionIdentifierIndex="+subscriptionIdentifierIndex);
   %>
<script type="text/javascript">
jQuery(document).ready(function() {
	makeAjaxSubmit('cancel-subscription-fm', false, true);
});

function onSuccessExecute(data){
	$('.save-button').hide();
	$('#reload-account-summary').click();
	oTableManageAddonServices.fnDraw(true);
	oTableAddonServices.fnDraw(true);
}

</script>
<style type="text/css">		
@import "<%=ctxPath%>/html/css/css_wizard/smart_wizard.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css/css_wizard/wizard_custom.css?<%=currentTime%>";
@import "<%=ctxPath%>/html/css/css_wizard/togglebutton.css?<%=currentTime%>";
.taglib-search-iterator td{
	vertical-align: top;
}
</style>
<fieldset>
	
<form id="cancel-subscription-fm" name="cancel-subscription-fm" action="<%=cancelSubscriptionURL%>" method="POST">
	<input type="hidden"  name="subscriberId" value="<%=subscriberId%>"/>
		<%if(!serviceList.isEmpty() ){%>
		<div class="content-tab">
			<table class="taglib-search-iterator" style="white-space: nowrap;width:100%">
				<alepo-core:tr>
					<alepo-core:td colspan="4" >
					        <% if(omsFlag){%>
							<span class="portlet-msg-alert" style="text-align: center">
								<%if(requestAlreadyRaised){%>
								    Cancel Subscription request is already initiated on <%=AjaxHelper.formatDate(operationsHistory.getEventDate())%>. 
								<%}else {%>
								    Please confirm the subscriptions services before proceeding. Request will be initiated on OMS for cancellation.								    
								<%} %>
							</span>  
							<%} %>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr>
					<alepo-core:td colspan="2" >
						<label><liferay-ui:message key="SUBSCRIPTION_NAME"/></label>
					</alepo-core:td>
					<alepo-core:td colspan="2" >
						<%=subscriptionType %>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr>
					<alepo-core:td colspan="2" >
						<label> <%=subscriptionIdentifier.getIdentifierKey() %> </label>
					</alepo-core:td>
					<alepo-core:td colspan="2" >
							<%=subscriptionIdentifier.getIdentifierValue() %>
					</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr>
					<alepo-core:td colspan="2" >
						<label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
					</alepo-core:td>
					<alepo-core:td colspan="2" >
						<textarea name="operationComment" 
							class="required" maxchars="500" ></textarea>
					</alepo-core:td>
				</alepo-core:tr>
			</table>
		</div>
		<div class="content-tab">
			<liferay-ui:panel-container id="panel-manage-container" extended="true" persistState="<%= true %>">
				<liferay-ui:panel id='serviceList' title='<%=LanguageUtil.get(Locale.getDefault(), "SUBSCRIPTION_INFORMATION") %>'> 
					<table class="taglib-search-iterator" style="white-space: nowrap;width:100%">
							<alepo-core:tr>
								<alepo-core:td colspan="6"><hr></alepo-core:td>
							</alepo-core:tr>
							<% 
								logger.info("Size"+serviceList.size()+" subscriptionIdentifierIndex :"+subscriptionIdentifierIndex);
								for(ServicesTransactions servicesTransaction:serviceList){
								    ServiceOptions serviceOptions=ServiceOptionsLocalServiceUtil.getServiceOptions((long)servicesTransaction.getServiceOptionIndex());
								    %>
								    <alepo-core:tr style="border-bottom: 1px solid #aaa;">
										<alepo-core:td><label>Service</label></alepo-core:td>
										<alepo-core:td><%=serviceOptions.getServiceName() %></alepo-core:td>
										<alepo-core:td><label>Option</label></alepo-core:td>
										<alepo-core:td><%=serviceOptions.getServiceOptionName() %></alepo-core:td>
										<alepo-core:td><label>Service State</label></alepo-core:td>
										<alepo-core:td class="<%=servicesTransaction.fetchServiceTransactionState() %>"><%=servicesTransaction.fetchServiceTransactionState() %></alepo-core:td>
									</alepo-core:tr>
							<%
								List<ServiceParameters> paramaeterList =  ServiceParametersLocalServiceUtil.getServiceParamters(servicesTransaction.getServiceIndex());
								for(ServiceParameters serviceParameter: paramaeterList){
								    if(StringUtils.isNotEmpty(UIHelper.invokeMethod(servicesTransaction, serviceParameter.getServiceTransactionColumn()))){
								    %>
								    <alepo-core:tr>
										<alepo-core:td>&nbsp;</alepo-core:td>
										<alepo-core:td>&nbsp;</alepo-core:td>
										<alepo-core:td ><label><%=serviceParameter.getParameterName() %> :</label> </alepo-core:td>
										<alepo-core:td ><%=UIHelper.invokeMethod(servicesTransaction, serviceParameter.getServiceTransactionColumn()) %></alepo-core:td>
										<alepo-core:td>&nbsp;</alepo-core:td>
										<alepo-core:td>&nbsp;</alepo-core:td>
									</alepo-core:tr>
								    <%
								    }
								}%>
								<alepo-core:tr>
									<alepo-core:td colspan="6"><hr></alepo-core:td>
								</alepo-core:tr>
								<%
							}
							%>
					</table>
				</liferay-ui:panel>
			</liferay-ui:panel-container>	
		</div>
		<hr/>
	<%}else{%>
		<table class="taglib-search-iterator" style="white-space: nowrap;width:100%">
				<alepo-core:tr>
					<alepo-core:td colspan="4" >
							<span class="portlet-msg-error" style="text-align: center">
								There are no active services to cancel in this subscription.
							</span>    
					</alepo-core:td>
				</alepo-core:tr>
			</table>
	<%} %>
	<div class="actions">
			<%if(!serviceList.isEmpty() && ((!requestAlreadyRaised && omsFlag) ||  !omsFlag ) ){%>
			<input type="submit" class="save-button" value="<liferay-ui:message key="CANCEL_SUBSCRIPTION" />"/>    
		    <%} %>	
			<input type="button" class="cancel-button" 	value="<liferay-ui:message key="CLOSE"/>" onclick="Liferay.Popup.close(this);"/>
		</div>
	</form>
</fieldset>
