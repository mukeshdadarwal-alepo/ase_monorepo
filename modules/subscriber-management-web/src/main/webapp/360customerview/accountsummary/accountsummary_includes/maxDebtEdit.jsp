
<jsp:directive.include file="../../../init.jsp"/>







<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('maxDebt-fm', false, true);
	});
	
	function onSuccessExecute(data)
	{
		$('#reload-account-summary').click();
	}
</script>

<%
    String invoicePreferenceIndex = "";
    String recId = (String) request.getParameter("recId");
    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    
    PortletURL maxDebtUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    maxDebtUpdateURL.setParameter("subscriberIndex", recId);
    maxDebtUpdateURL.setParameter("mvcPath", "/360customerview/view.jsp");
    maxDebtUpdateURL.setParameter("CMD", "updateSubscriberMaxDebt");
    maxDebtUpdateURL.setParameter("ENTITY", Subscriber.class.getName());
    String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
    request.setAttribute("currencySymbol", currencySymbol);
%>
<div class="card">
<form id="maxDebt-fm" action="<%=maxDebtUpdateURL%>" method="POST">
	<div class='alepo-card-header generic-text-color'>
	  <h4></h4>
	</div>
	<div class="alepo-card-body">	
		<div class="row px-4 taglib-search-iterator">
			<alepo-core:div dependson="maxDebt" class="cDisplay col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="MAXDEBT"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:input name="maxDebt" id="maxDebt" class="digits" value="<%=subscriber.getMaxDebt()%>" dependson="maxDebt"/>${currencySymbol}
				</alepo-core:div>				
			</alepo-core:div>
			<alepo-core:div dependson="operationcomment" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="Comments"/><font color="red">*</font></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<textarea name="operationcomment" id="operationcomment" class="required operationcomment" maxchars="750"></textarea>
				</alepo-core:div>
			</alepo-core:div>	
		</div>
	</div>
		<div class="actions alepo-card-footer p-3 mx-2">
			<alepo-core:submit id="maxDebtSubmit" class="update-button" languageKey='UPDATE'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</div>
</form>
</div>