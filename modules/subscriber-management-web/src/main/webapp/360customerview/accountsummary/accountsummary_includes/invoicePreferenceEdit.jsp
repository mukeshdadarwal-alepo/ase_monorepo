
<jsp:directive.include file="../../../init.jsp"/>







<script type="text/javascript">
	var userId = $("#invoicePreference-fm #subscriberId").val();
	
	jQuery(document).ready(function() {
		
		makeAjaxSubmit('invoicePreference-fm', false, true);
	});
	
	function onSuccessExecute(data)
	{
		var newUserId = $("#accountInfoEdit-fm #subscriberId").val();
		$('#reload-account-summary').click();
	
		// url = url.replace("MyId","<%= request.getParameter("recId")%>");
	}
</script>

<%
	String invoicePreferenceIndex = "";
    String recId = (String) request.getParameter("recId");
    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    
    Map<String, String> invoicePreferenceMap = ConfUtil.getInstance().getKeyValues("[invoicePreference]", "admin.conf");
    
    PortletURL invoicePreferenceUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    invoicePreferenceUpdateURL.setParameter("subscriberIndex", recId);
    invoicePreferenceUpdateURL.setParameter("mvcPath", "/360customerview/view.jsp");
    invoicePreferenceUpdateURL.setParameter("CMD", "updateAccountInformation");
    invoicePreferenceUpdateURL.setParameter("ENTITY", SubscriberDetail.class.getName());
    
    //invoicePreferenceIndex=String.valueOf(Subscriber.);
    
    SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
    invoicePreferenceIndex = String.valueOf(subscriberDetail.getInvoicePreference());
    invoicePreferenceMap.get(invoicePreferenceIndex);
    request.setAttribute("subscriber", subscriber);
    request.setAttribute("invoicePreferenceMap", invoicePreferenceMap);
    request.setAttribute("invoicePreferenceIndex", invoicePreferenceIndex);
    
%>
<div class="card">
    <form id="invoicePreference-fm" action="<%=invoicePreferenceUpdateURL%>" method="POST">
        <h4 class="alepo-card-header generic-text-color">
            <legend></legend>
        </h4>
        <div class="alepo-card-body">

            <div class="taglib-search-iterator row px-4">
                <alepo-core:div class="row"><input type="hidden" value="<%=subscriber.getSubscriberId()%>" name="subscriberId"></alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2">
                    <alepo-core:div class="row">
                        <label>
                            <liferay-ui:message key="SEND_INVOICE_VIA" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <alepo-core:select name="invoicePreference" id="invoicePreference">
                            <c:forEach items="${invoicePreferenceMap}" var="invoicePreferenceEntry">
                                <option value="${invoicePreferenceEntry.key}" <c:out value="${invoicePreferenceIndex == invoicePreferenceEntry.key ? 'selected' : ''}" />>${invoicePreferenceEntry.value}</option>
                            </c:forEach>
                        </alepo-core:select>
                    </alepo-core:div>
                </alepo-core:div>
                <alepo-core:div class="col-md-6 pb-2" dependson="operationcomment" >
                    <alepo-core:div class="row"><label><alepo-core:message key="Comments"/> <font color="red">*</font></label></alepo-core:div>
                    <alepo-core:div class="row">
                        <textarea name="operationcomment" class="required operationcomment" maxchars="750"></textarea>
                    </alepo-core:div>
                </alepo-core:div>
            </div>
        </div>
        <div class="actions alepo-card-footer p-3 mx-2">
            <alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE'/>
            <alepo-core:button class="cancel-button" languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/>
        </div>
    </form>
</div>