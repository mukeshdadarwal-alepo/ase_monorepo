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
	makeAjaxSubmit('affiliateEdit-fm', false, true);
});
function onSuccessExecute(data){
	var boundary = $(affiliateUpdateTable).parent().parent();
	if(data.statusCode == 0)
	{
		$('.response').remove(); 
		$(boundary).before('<span class="response portlet-msg-success"> '+ "Affiliate Updated successfully" +' </span>');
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
            	<b class="pt-2"><liferay-ui:message key="AFFILIATE_ID" /></b><font color="red" class="pt-1">*</font>
				<alepo-core:input type="text" readonly="readonly" id="affiliateName"  name="affiliateName" class="required" style="width:55%;margin-left:10px;" value="<%=affiliateName%>" />
				<portlet:renderURL var="affiliateByUrl" windowState="pop_up">
		        <portlet:param name="mvcPath" value="/addcustomerwizard/affiliate_popup.jsp" />
				<portlet:param name="CMD" value="affiliateIdUpdate_popup" />
				</portlet:renderURL>
				<button id="search-button" type="button" name="searchActiveAffiliates" class="btn btn-outline-primary"  onclick="javascript:modalPopup('<liferay-ui:message key="AFFILIATE_ACTIVE_USERS"/>', '${affiliateByUrl}', 600, 400);">
					<i class="fa-solid fa-magnifying-glass"></i></button>
            </alepo-core:div>
         </alepo-core:div>
         <alepo-core:div class="col-md-6 pb-2" >
            <alepo-core:div class="row">
               <b><liferay-ui:message key="COMMENTS" /></b><font color="red">*</font>
            </alepo-core:div>
            <alepo-core:div class="row">
               <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
            </alepo-core:div>
         </alepo-core:div>
      </alepo-core:div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
         <input type="submit" class="update-button" value="<liferay-ui:message key="UPDATE"/>">
         <input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
      </div>
   </form>
</div>