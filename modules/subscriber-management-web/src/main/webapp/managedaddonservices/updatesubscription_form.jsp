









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
    
    PortletURL updateSubscriptionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    updateSubscriptionURL.setParameter("CMD", "updateSubscription");
    updateSubscriptionURL.setParameter("mvcPath", "/managedaddonservices/managedaddonservices_form.jsp");
    updateSubscriptionURL.setParameter("subscriptionIdentifierIndex",String.valueOf(subscriptionIdentifierIndex));
    updateSubscriptionURL.setParameter("subscriptionType",subscriptionType);
    updateSubscriptionURL.setParameter("subscriberId",subscriberId);
    
    OperationsEvent operationsEvent=OperationsEventLocalServiceUtil.getOperationsEvent("updateSubscription");
    OperationsHistory operationsHistory=OperationsHistoryLocalServiceUtil.getByUserAndEventIndex(Long.parseLong(subscriberIndex), operationsEvent.getOperationsEventIndex());
    
    boolean requestAlreadyRaised=operationsHistory.getUpdateSummary().contains("subscriptionIdentifierIndex="+subscriptionIdentifierIndex);
   %>
<script type="text/javascript">
jQuery(document).ready(function() {
	makeAjaxSubmit('update-subscription-fm', false, true);
});

function onSuccessExecute(data){
	$('.save-button').hide();
	$('#reload-account-summary').click();
	oTableManageAddonServices.draw(true);
	oTableAddonServices.draw(true);
}

</script>
<style type="text/css">		
@import "<%=ctxPath%>/css/css_wizard/smart_wizard.css?<%=currentTime%>";
@import "<%=ctxPath%>/css/css_wizard/wizard_custom.css?<%=currentTime%>";
@import "<%=ctxPath%>/css/css_wizard/togglebutton.css?<%=currentTime%>";
.taglib-search-iterator td{
	vertical-align: top;
}
</style>
<fieldset>
	

         <div class="card"><form id="update-subscription-fm" name="update-subscription-fm" action="<%=updateSubscriptionURL%>" method="POST">
	<input type="hidden"  name="subscriberId" value="<%=subscriberId%>"/>
		<%if(!serviceList.isEmpty()){%>
		<div class="alepo-card-body">
			<div class="content-tab row px-4">
				<div class="taglib-search-iterator row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div colspan="4" class="row">
							<span class="portlet-msg-alert">
								<%if(requestAlreadyRaised){%>
								    Update Subscription request is already initiated on <%=AjaxHelper.formatDate(operationsHistory.getEventDate())%>. 
								<%}else{%>
								    Please confirm the subscription's services before proceeding.								    
								<%} %>
							</span>    
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div colspan="2" class="row">
						<label><liferay-ui:message key="SUBSCRIPTION_NAME"/></label>
					</alepo-core:div>
					<alepo-core:div colspan="2" class="row">
						<%=subscriptionType %>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div colspan="2" class="row">
						<label> <%=subscriptionIdentifier.getIdentifierKey() %> </label>
					</alepo-core:div>
					<alepo-core:div colspan="2" class="row">
							<%=subscriptionIdentifier.getIdentifierValue() %>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div colspan="2" class="row">
						<label><liferay-ui:message key="Comments"/><font color="red">*</font></label>
					</alepo-core:div>
					<alepo-core:div colspan="2" class="row">
						<textarea name="operationComment" 
							class="required" maxchars="500" ></textarea>
					</alepo-core:div>
				</alepo-core:div>
				</div>
			</div>
		<div class="content-tab">
			<liferay-ui:panel-container id="panel-manage-container" extended="true" persistState="<%= true %>">
				<liferay-ui:panel id='serviceList' title='<%=LanguageUtil.get(Locale.getDefault(), "SUBSCRIPTION_INFORMATION") %>'> 
					<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:div colspan="6" class="row"><hr></alepo-core:div>
							</alepo-core:div>
							<% 
								logger.info("Size"+serviceList.size()+" subscriptionIdentifierIndex :"+subscriptionIdentifierIndex);
								for(ServicesTransactions servicesTransaction:serviceList){
								    ServiceOptions serviceOptions=ServiceOptionsLocalServiceUtil.getServiceOptions((long)servicesTransaction.getServiceOptionIndex());
								    %>
								    <alepo-core:div class="col-md-6 pb-2" style="border-bottom: 1px solid #aaa;">
										<alepo-core:div class="row"><label>Service</label></alepo-core:div>
										<alepo-core:div class="row"><%=serviceOptions.getServiceName() %></alepo-core:div>
										<alepo-core:div class="row"><label>Option</label></alepo-core:div>
										<alepo-core:div class="row"><%=serviceOptions.getServiceOptionName() %></alepo-core:div>
										<alepo-core:div class="row"><label>Service State</label></alepo-core:div>
										<alepo-core:div class="<%=servicesTransaction.fetchServiceTransactionState() %>" class="row"><%=servicesTransaction.fetchServiceTransactionState() %></alepo-core:div>
									</alepo-core:div>
							<%
								List<ServiceParameters> paramaeterList =  ServiceParametersLocalServiceUtil.getServiceParamters(servicesTransaction.getServiceIndex());
								for(ServiceParameters serviceParameter: paramaeterList){
								    if(StringUtils.isNotEmpty(UIHelper.invokeMethod(servicesTransaction, serviceParameter.getServiceTransactionColumn()))){
								    %>
								    <alepo-core:div class="col-md-6 pb-2">
										<alepo-core:div class="row">&nbsp;</alepo-core:div>
										<alepo-core:div class="row">&nbsp;</alepo-core:div>
										<alepo-core:div class="row" ><label><%=serviceParameter.getParameterName() %> :</label> </alepo-core:div>
										<alepo-core:div class="row" ><%=UIHelper.invokeMethod(servicesTransaction, serviceParameter.getServiceTransactionColumn()) %></alepo-core:div>
										<alepo-core:div class="row">&nbsp;</alepo-core:div>
										<alepo-core:div class="row">&nbsp;</alepo-core:div>
									</alepo-core:div>
								    <%
								    }
								}%>
								<alepo-core:div class="col-md-6 pb-2">
									<alepo-core:div colspan="6" class="row"><hr></alepo-core:div>
								</alepo-core:div>
								<%
							}
							%>
					</div>
				</liferay-ui:panel>
			</liferay-ui:panel-container>	
		</div>
		<hr/>
	<%}else{%>
		<div class="taglib-search-iterator row px-4">
				<alepo-core:div class="col-md-6 pb-2">
					<alepo-core:div colspan="4" class="row">
							<span class="portlet-msg-error">
								There are no active services to update in this subscription.
							</span>    
					</alepo-core:div>
				</alepo-core:div>
			</div>
	<%} %>
	<div class="actions alepo-card-footer p-3 mx-2">
			<%if(!serviceList.isEmpty() && !requestAlreadyRaised){%>
			<button type="submit" class="save-button">
             <i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE_SUBSCRIPTION" />
           </button>  
		    <%} %>	
			<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CLOSE" />
           </button>
		</div>
		</div>
	</form></div>
        
</fieldset>