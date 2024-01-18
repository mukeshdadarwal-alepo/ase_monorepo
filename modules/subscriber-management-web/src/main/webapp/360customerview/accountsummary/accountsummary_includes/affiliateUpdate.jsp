<%@ include file="../../../init.jsp"%>






<%
    String affiliateName = (String) request.getParameter("affiliateName");
	String recId = (String) request.getParameter("recId");
	Log logger = LogFactoryUtil.getLog("affiliate Edit.jsp");
    Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL affiliateUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    affiliateUpdateURL.setParameter("subscriberIndex", recId);
    affiliateUpdateURL.setParameter("mvcPath", "/360customerview/view.jsp");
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

        <div class="card">
            <form id="affiliateEdit-fm" action="<%=affiliateUpdateURL%>" method="POST">
                <h4 class="alepo-card-header generic-text-color"></h4>
                <div class="alepo-card-body">
                    <div id="affiliateUpdateTable" class="row px-4">
                        <alepo-core:div class="col-md-6 pb-2"> 
                            <alepo-core:div class="row">
                                <b><liferay-ui:message key="AFFILIATE_ID" /></b><font color="red">*</font>
                                <alepo-core:input type="text" readonly="readonly" id="affiliateName"  name="affiliateName" class="required" value="<%=affiliateName%>" />
                                <portlet:renderURL var="affiliateByUrl" windowState="pop_up">
                                    <portlet:param name="mvcPath" value="/ase/openPageOn360Action" />
                                    <portlet:param name="CMD" value="affiliateIdUpdate_popup" />
                                </portlet:renderURL>
                                <input type="button" name="searchActiveAffiliates" id="search-button" onclick="var acWindow = modalPopup('<liferay-ui:message key="AFFILIATE_ACTIVE_USERS"/>', '${affiliateByUrl}'); acWindow.focus();" class="hight22px">
                            </alepo-core:div>							
                        </alepo-core:div>
                        <alepo-core:div class="col-md-6 pb-2">
                            <alepo-core:div class="row">
                                <br>	
                                <b><liferay-ui:message key="Comments" /></b><font color="red">*</font>
                                <br>
                                <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
                            </alepo-core:div>
                        </alepo-core:div>
                    </div> 
                </div>
                <div class="actions alepo-card-footer p-3 mx-2">
                    <input type="submit" class="update-button" value="<liferay-ui:message key="UPDATE"/>">
                    <input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
                </div>
            </form>
        </div>