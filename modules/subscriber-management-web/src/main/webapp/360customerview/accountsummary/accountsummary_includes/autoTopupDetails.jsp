<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../../../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState" />
<jsp:directive.page import="com.liferay.portal.kernel.log.Log" />
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil" />
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber" />
<jsp:directive.page import="com.alepo.product.ase.model.SubscriberAccount" />
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberAccountLocalServiceUtil"/>
<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=' + <%=request.getSession().getCreationTime()%> + '">
</script>

<%
	final Log logger = LogFactoryUtil.getLog("bankAccountDetails.jsp");
    String subscriberIndex = (String) request.getParameter("recId");
	Subscriber subscriberObj = SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndex));
	String autoTopupDataOffer = subscriberObj.getAutoTopAssociatedServiceOption();
	String autoTopupOn = subscriberObj.getAutoTopupOnName();
	String autoTopupFrequencyPeriod = subscriberObj.getAutoTopupFrequencyPeriod();
	String autoTopupFrequency = subscriberObj.getAutoTopupFrequency();
	String autoTopupInterval = "";
	if((autoTopupFrequencyPeriod != null && autoTopupFrequencyPeriod.length() != 0) && 
	(autoTopupFrequency != null && autoTopupFrequency.length() != 0)) {
		autoTopupInterval = autoTopupFrequencyPeriod + " (" + autoTopupFrequency + ")";
	}
%>

<fieldset>
	<table class="taglib-search-iterator" width="100%">
		<alepo-core:tr>
			<alepo-core:td>
				<label>Data Offer</label>
			</alepo-core:td>
			<alepo-core:td>
				<%=autoTopupDataOffer%>
			</alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td>
				<label>Auto Data Top-Up On</label>
			</alepo-core:td>
			<alepo-core:td>
				<%=autoTopupOn%>
			</alepo-core:td>
		</alepo-core:tr>
		<% if(autoTopupInterval != null && autoTopupInterval.length() != 0) { %>
		<alepo-core:tr>
			<alepo-core:td>
				<label>Interval</label>
			</alepo-core:td>
			<alepo-core:td>
				<%=autoTopupInterval%>
			</alepo-core:td>
		</alepo-core:tr>
		<%}%>
	</table>
	<br/>
	<hr/>
	<br/>
	<div class="actions"> 
		<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
	</div>
</fieldset>