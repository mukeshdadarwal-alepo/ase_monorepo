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
    maxDebtUpdateURL.setParameter("CMD", "updateSubscriberMaxDebt");
    maxDebtUpdateURL.setParameter("ENTITY", Subscriber.class.getName());
    String currencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
    request.setAttribute("currencySymbol", currencySymbol);
%>

<div class="container-fluid">
   <form id="maxDebt-fm" action="<%=maxDebtUpdateURL%>" method="POST">
      <alepo-core:div class="row px-4">
         <alepo-core:div class="col-md-6 pb-2" dependson="maxDebt">
            <alepo-core:div class="row">
               <label><alepo-core:message key="MAXDEBT"/></label>
            </alepo-core:div>
        	<alepo-core:div class="row input-group">
				<alepo-core:div class="input-group-prepend">
					<label class="input-group-text input-group-left">${currencySymbol}</label>
				</alepo-core:div>
				<alepo-core:input name="maxDebt" id="maxDebt" class="mx-0 prepend-left digits" value="<%=subscriber.getMaxDebt()%>" dependson="maxDebt"/>
			</alepo-core:div>    
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" dependson="operationcomment">
            <alepo-core:div class="row">
               <label><alepo-core:message key="COMMENTS"/><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="operationcomment" id="operationcomment" class="required operationcomment" maxchars="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <alepo-core:submit id="maxDebtSubmit" class="update-button" languageKey='UPDATE' iconClass="fa-solid fa-floppy-disk btn-icon"/>
		 <alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);" iconClass="fa-solid fa-xmark btn-outline-icon"/>
      </div>
   </form>
</div>