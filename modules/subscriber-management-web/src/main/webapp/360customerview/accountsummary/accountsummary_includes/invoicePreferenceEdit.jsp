<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../../../init.jsp"/>
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberDetail"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>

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
    
    PortletURL invoicePreferenceUpdateURL = renderResponse.createActionURL();
    invoicePreferenceUpdateURL.setParameter("subscriberIndex", recId);
    invoicePreferenceUpdateURL.setParameter("struts_action", "/ase/customerview_action");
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
<form id="invoicePreference-fm" action="<%=invoicePreferenceUpdateURL%>" method="POST">
	<fieldset>
		<table class="taglib-search-iterator" width="100%">
			<alepo-core:td><input type="hidden" value="<%=subscriber.getSubscriberId()%>" name="subscriberId"></alepo-core:td>
			 <alepo-core:tr>
                <alepo-core:td>
                    <label>
                        <liferay-ui:message key="SEND_INVOICE_VIA" />
                    </label>
                </alepo-core:td>
                <alepo-core:td>
                	<alepo-core:select style="width: 200px;" name="invoicePreference" id="invoicePreference" >
	                   <c:forEach items="${invoicePreferenceMap}" var="invoicePreferenceEntry">
							<option value="${invoicePreferenceEntry.key}" <c:out value="${invoicePreferenceIndex == invoicePreferenceEntry.key? 'selected' : ''}" />>${invoicePreferenceEntry.value}</option>
					   </c:forEach>
				   </alepo-core:select>
                </alepo-core:td>
            </alepo-core:tr>
			<alepo-core:tr dependson="operationcomment" >
				<alepo-core:td><label><alepo-core:message key="Comments"/> <font color="red">*</font></label> </alepo-core:td>
				<alepo-core:td>
				<textarea name="operationcomment"  	class="required operationcomment" maxchars="750"></textarea>
				</alepo-core:td>
			</alepo-core:tr>	
		</table>
		<div class="actions">
			<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</div>
	</fieldset>
</form>