<%@ include file="../../../init.jsp"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>

<%
    String affiliateName = (String) request.getParameter("affiliateName");
	String recId = (String) request.getParameter("recId");
	Log logger = LogFactoryUtil.getLog("affiliate Edit.jsp");
    Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL affiliateUpdateURL = renderResponse.createActionURL();
    affiliateUpdateURL.setParameter("subscriberIndex", recId);
    affiliateUpdateURL.setParameter("struts_action", "/ase/customerview_action");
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

<form id="affiliateEdit-fm" action="<%=affiliateUpdateURL%>" method="POST">
	<fieldset>
			<table id="affiliateUpdateTable">
			<alepo-core:tr> 
				<alepo-core:td>
							<b><liferay-ui:message key="AFFILIATE_ID" /></b><font color="red">*</font>
							<alepo-core:input type="text" readonly="readonly" id="affiliateName"  name="affiliateName" class="required" value="<%=affiliateName%>" />
							<portlet:renderURL var="affiliateByUrl" windowState="pop_up">
											<portlet:param name="struts_action" value="/ase/openPageOn360Action" />
											<portlet:param name="CMD" value="affiliateIdUpdate_popup" />
							</portlet:renderURL>
							<input type="button" name="searchActiveAffiliates" id="search-button" onclick="var acWindow = modalPopup('Affiliate Active Users','${affiliateByUrl}'); acWindow.focus();" class="hight22px">
				</alepo-core:td>							
			</alepo-core:tr>
			<alepo-core:tr>
						<alepo-core:td>
						<br>	
							<b><liferay-ui:message key="Comments" /></b><font color="red">*</font>
						<br>
							<textarea name="<portlet:namespace/>operationComment" style="width: 281px;" class="required" maxlength="750"></textarea>
						</alepo-core:td>
			</alepo-core:tr>
			
	
			</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions">
			<input type="submit" class="update-button" value="<liferay-ui:message key="UPDATE"/>">
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
		</div>
	</fieldset>
</form>
