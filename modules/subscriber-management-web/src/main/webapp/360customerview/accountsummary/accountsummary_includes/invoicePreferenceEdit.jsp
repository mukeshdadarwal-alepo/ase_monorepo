<jsp:directive.include file="../../../init.jsp"/>

<script type="text/javascript">
	jQuery(document).ready(function() {
		
		makeAjaxSubmit('invoicePreference-fm', false, true);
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
    
    Map<String, String> invoicePreferenceMap = ConfUtil.getInstance().getKeyValues("[invoicePreference]", "admin.conf");
    
    PortletURL invoicePreferenceUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    invoicePreferenceUpdateURL.setParameter("subscriberIndex", recId);
    invoicePreferenceUpdateURL.setParameter("CMD", "updateAccountInformation");
    invoicePreferenceUpdateURL.setParameter("ENTITY", SubscriberDetail.class.getName());
    
    SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
    invoicePreferenceIndex = String.valueOf(subscriberDetail.getInvoicePreference());
    request.setAttribute("subscriber", subscriber);
    request.setAttribute("invoicePreferenceMap", invoicePreferenceMap);
    request.setAttribute("invoicePreferenceIndex", invoicePreferenceIndex);
    
%>
        
<div class="container-fluid">
   <form id="invoicePreference-fm" action="<%=invoicePreferenceUpdateURL%>" method="POST">
   	  <input type="hidden" value="<%=subscriber.getSubscriberId()%>" name="subscriberId">
      <alepo-core:div class="row px-4">
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="SEND_INVOICE_VIA" /></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <alepo-core:select name="invoicePreference" id="invoicePreference">
                    <c:forEach items="${invoicePreferenceMap}" var="invoicePreferenceEntry">
                        <option value="${invoicePreferenceEntry.key}" <c:out value="${invoicePreferenceIndex == invoicePreferenceEntry.key ? 'selected' : ''}" />>${invoicePreferenceEntry.value}</option>
                    </c:forEach>
                </alepo-core:select>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" dependson="operationcomment">
            <alepo-core:div class="row">
               <label><alepo-core:message key="COMMENTS"/> <font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="operationcomment" class="required operationcomment" maxchars="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer mx-2">
      <%if(isShowable("invoicePreference")){ %>
         <alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' iconClass="fa-solid fa-floppy-disk btn-icon"/>
         <%} %>
         <alepo-core:button class="cancel-button" languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/>
      </div>
   </form>
</div>