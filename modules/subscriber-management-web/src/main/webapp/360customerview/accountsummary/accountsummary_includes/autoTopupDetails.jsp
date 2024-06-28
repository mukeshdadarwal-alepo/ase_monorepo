<jsp:directive.include file="../../../init.jsp" />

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

<div class="container-fluid">
  <div class="row">
    <div class="col">
      <label><liferay-ui:message key="DATA_OFFER"/></label>
    </div>
    <div class="col">
      <%=autoTopupDataOffer%>
    </div>
  </div>
  <div class="row">
    <div class="col">
      <label><liferay-ui:message key="AUTO_DATA_TOP-UP_ON"/></label>
    </div>
    <div class="col">
      <%=autoTopupOn%>
    </div>
  </div>
  <% if(autoTopupInterval != null && autoTopupInterval.length() != 0) { %>
  <div class="row">
    <div class="col">
      <label><liferay-ui:message key="INTERVAL"/></label>
    </div>
    <div class="col">
      <%=autoTopupInterval%>
    </div>
  </div>
  <%}%>
  <div class="actions alepo-card-footer p-3 mx-2"> 
  	<alepo-core:button class="cancel-button"  languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/> 
  </div>
</div>