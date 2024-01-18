



<%@ include file="../init.jsp" %>












<%
	String userIndex=String.valueOf(request.getParameter("userIndex"));
	final Log logger = LogFactoryUtil.getLog("revokeproductchangeeop_view.jsp");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	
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


         <div class="card">
<form id="revoke-changeproduct-eop-fm" name="<portlet:namespace/>fm"  action="<%= actionURL %>" method="POST">
<div class="alepo-card-body">
        <h4 class="alepo-card-header generic-text-color"><legend></legend></h4>
	<div class="taglib-search-iterator row px-4">
		<alepo-core:div class="col-md-6 pb-2">
	 			<alepo-core:div class="row"><label><liferay-ui:message key="EFFECTIVE_PLAN_AFTER_REVOKE"/></label></alepo-core:div>
				<alepo-core:div class="row"><%=subscriber.getProductName()%></alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
	 			<alepo-core:div class="row"><label><liferay-ui:message key="PLAN_CHANGE_REQUESTED"/><input type="hidden" name="listType" value="cancelSwitchPlanEop"/></label></alepo-core:div>
				<alepo-core:div class="row"><%=request.getAttribute("operationDate")!=null?DateUtil.getDate((Date) request.getAttribute("operationDate"),AjaxHelper.getAlepoDateTimeFormat(),Locale.getDefault()):" " %></alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
		
			<alepo-core:div class="row"> <input type="hidden" id="operation" name="<portlet:namespace/>onExpireAction" value="0">
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row" colspan="2"><hr/> 
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-6 pb-2">
			<alepo-core:div class="row"><label><liferay-ui:message key="Comments"/><font color="red">*</font></label> 
			</alepo-core:div>
			<alepo-core:div class="row">
				 <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
			</alepo-core:div>
		</alepo-core:div>
	<br/>
	<hr/>
	<br/>
	
<div class="alepo-card-footer p-3 mx-2 actions">
		<alepo-core:submit class="update-button" languageKey="UPDATE" />
		<alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="Liferay.Popup.close(this);"/>
</div>
</div>
</form>
</div>