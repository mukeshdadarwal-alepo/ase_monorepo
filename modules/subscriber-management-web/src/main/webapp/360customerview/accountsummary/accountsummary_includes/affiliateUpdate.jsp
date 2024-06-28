<%@ include file="../../../init.jsp"%>

<%
    String affiliateName = (String) request.getParameter("affiliateName");
	String recId = (String) request.getParameter("recId");
    Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL affiliateUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    affiliateUpdateURL.setParameter("subscriberIndex", recId);
    affiliateUpdateURL.setParameter("CMD", "updateSubscriberAdditionalInformation");
    affiliateUpdateURL.setParameter("ENTITY", SubscriberDetail.class.getName());
%>

<script type="text/javascript">
jQuery(document).ready(function(){
	makeAjaxSubmit('affiliateEdit-fm', false, true, false, false, true);
});
function onSuccessExecute(data){
	if(data.statusCode == 0)
	{
		showSuccessAlert('', '<liferay-ui:message key="AFFILIATE_UPDATED_SUCCESS"/>');
	}
	else
	{
		showErrorAlert('', data.statusText);
	}
	$('#reload-account-summary').click();
	$('.update-button').remove();
}
</script>

<div class="container-fluid">
   <form id="affiliateEdit-fm" action="<%=affiliateUpdateURL%>" method="POST">
      <alepo-core:div class="row px-4" id="affiliateUpdateTable">
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
            	<label class="pt-2"><liferay-ui:message key="AFFILIATE_ID" /><font color="red">*</font></label>
				<portlet:renderURL var="affiliateByUrl" windowState="pop_up">
		        <portlet:param name="mvcPath" value="/addcustomerwizard/affiliate_popup.jsp" />
				<portlet:param name="CMD" value="affiliateIdUpdate_popup" />
				<portlet:param name="isFromCust360" value="true" />
				</portlet:renderURL>
				<alepo-core:buttonsearch id="affiliateName" class="required" inputValue="<%=affiliateName%>" readOnly="readonly" buttonName="searchActiveAffiliates" buttonClass="mt-4" iconClass="pt-3 pr-3" name="affiliateName" popuptitle="AFFILIATE_ACTIVE_USERS" modalurl='${affiliateByUrl}' popupwidth="700" popupheight="600" popupId="affiliateListPopup" />
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <label><liferay-ui:message key="COMMENTS" /><font color="red">*</font></label>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <button type="submit" class="update-button"><i class="fa-solid fa-pencil btn-icon"></i> <liferay-ui:message key="UPDATE"/>
         </button>
        <button type="button" class="cancel-button btn-outline-icon" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-icon"></i> <liferay-ui:message key="CANCEL"/>
        </button>
      </div>
   </form>
</div>