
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
<form id="maxDebt-fm" action="<%=maxDebtUpdateURL%>" method="POST">
	<fieldset>
		<table class="taglib-search-iterator" width="100%">
			<alepo-core:tr dependson="maxDebt" class="cDisplay">
				<alepo-core:td>
					<label><alepo-core:message key="MAXDEBT"/></label>
				</alepo-core:td>
				<alepo-core:td>
					<alepo-core:input name="maxDebt" id="maxDebt" class="digits" value="<%=subscriber.getMaxDebt()%>" dependson="maxDebt"/>${currencySymbol}
				</alepo-core:td>				
			</alepo-core:tr>
			<alepo-core:tr dependson="operationcomment" >
				<alepo-core:td>
					<label><alepo-core:message key="Comments"/><font color="red">*</font></label>
				</alepo-core:td>
				<alepo-core:td>
					<textarea name="operationcomment" id="operationcomment" class="required operationcomment" maxchars="750"></textarea>
				</alepo-core:td>
			</alepo-core:tr>	
		</table>
		<div class="actions">
			<alepo-core:submit id="maxDebtSubmit" class="update-button" languageKey='UPDATE'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</div>
	</fieldset>
</form>