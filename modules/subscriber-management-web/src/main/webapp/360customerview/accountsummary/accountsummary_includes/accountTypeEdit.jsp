<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@ include file="../../../init.jsp"%>

<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=' + <%=request.getSession().getCreationTime()%> + '">
</script>
<%
    String recId = (String) request.getParameter("recId");
	Log logger = LogFactoryUtil.getLog("account type edit.jsp");
    Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL accountInforUpdateURL = renderResponse.createActionURL();
    accountInforUpdateURL.setParameter("subscriberIndex", recId);
    accountInforUpdateURL.setParameter("struts_action", "/ase/customerview_action");
    accountInforUpdateURL.setParameter("CMD", "updateAccountType");
    accountInforUpdateURL.setParameter("ENTITY", SubscriberDetail.class.getName());
%>
<%
    boolean userActive = false;
	String customerHierarchyControlValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc","CustomerHierarchyControl");
	SubscriberDetail userDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(recId));
    int newUserfromusersis = userDetails.getNewUser();
    boolean parentHasChild=false;
    String oldAccountType="";
    Subscriber parentSubscriber = null;
	String parentSubscriberPaymentResponsible = null;
    if(userDetails.isIsMbr()){
        oldAccountType="parent";	
	}else{
	    if(userDetails.getMbrUserIndex()==0){
	    	oldAccountType="individual";
	    }else{
	    	oldAccountType="child";
	    	parentSubscriber = SubscriberLocalServiceUtil.getSubscriber(new Long(userDetails.getMbrUserIndex()));
			SubscriberDetail parentSubscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(new Long(userDetails.getMbrUserIndex()));
			parentSubscriberPaymentResponsible = String.valueOf(parentSubscriberDetail.getPaymentResponsible());
			logger.info("parentSubscriberIndex ="+ parentSubscriber.getSubscriberIndex() +" parentSubscriberId ="+ parentSubscriber.getSubscriberId());
	    }
	}
    DynamicQuery query = DynamicQueryFactoryUtil
    .forClass(SubscriberDetail.class)
    .add(PropertyFactoryUtil.forName("mbrUserIndex").eq(userDetails.getUserIndex().intValue()));
	List<Object> childUserList=SubscriberDetailLocalServiceUtil.dynamicQuery(query);
	logger.info(""+userDetails.getMbrUserIndex());
	logger.info(""+childUserList.size());
	if(userDetails.isIsMbr() && childUserList.size()>0){
	    parentHasChild=true;
	}
	
	SubscriberHierarchy subHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(new Long(recId));
	boolean isParent = (subHierarchy != null && subHierarchy.getIsParent() == 1);
	
	boolean childToParentFlag=false;
	if(!userDetails.isIsMbr()&&userDetails.getMbrUserIndex()!=0){
	    childToParentFlag=true;
	}
%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<script type="text/javascript">
jQuery(document).ready(function() {
	if ($('#paymentResponsible').val() == "true") {
		$("#payRes").attr('checked', 'checked');
		if(<%=customerHierarchyControlValue%> == "1" && <%=parentSubscriberPaymentResponsible%> == "0") {
			$("#payRes").attr('disabled', true);
		}
	}
	hideMbrUserContainer();
	makeAjaxSubmit('accountTypeEdit-fm', false, true);
	$('#payRes').change(function(){
     if($("#payRes").attr('checked')){
          $('[name="paymentResponsible"]').val('true');
     }else{
          $('[name="paymentResponsible"]').val('false');
     }
	});
});
function onSuccessExecute(data){
	 $('#reload-account-summary').click();
	 $('.update-button').remove();
}
function hideMbrUserContainer()
	{
		hideView();		
		if ($('#is_ind').is(':checked'))
		{
			$('#index').val('');
			$('#name').val('');
			$("#name").removeAttr('required');
			$('[name="paymentResponsible"]').val('true');
		}	
		if ($('#is_not_mbr').is(':checked')) 
		{
			<%if(parentSubscriber != null)
			{%>
			$('#index').val('<%=parentSubscriber.getSubscriberIndex()%>');
			$('#name').val('<%=parentSubscriber.getSubscriberId()%>');
			<%}%>
			$("#name").attr("required", "true");
		}
	}
	function hideOnlyMbrUserContainer() {
		$('#mbrUserContainer').show();
		$('#index').val('');
		$('#name').val('');
		$('#parentBlock').hide();
		$('#paymentResponsibleBlock').show();
		$("#payRes").attr('disabled', 'disabled');
		$("#payRes").attr('readonly', 'readonly');
		$("#payRes").attr('checked', 'checked');
		$('[name="paymentResponsible"]').val('true');
		$('#name').prop('required', false);
	}
	function showMbrUserContainer() {
		$('#mbrUserContainer').show();
		$('#parentBlock').show();
		$("#payRes").attr('disabled', '');
		$("#payRes").attr('readonly', '');
		$("#payRes").attr('checked', '');
		$('[name="paymentResponsible"]').val('false');
		$("#name").attr("required", "true");
		<%if(parentSubscriber != null)
		{%>
		$('#index').val('<%=parentSubscriber.getSubscriberIndex()%>');
		$('#name').val('<%=parentSubscriber.getSubscriberId()%>');
		<% if(userDetails.getPaymentResponsible()){%>
			$('[name="paymentResponsible"]').val('true');
			$("#payRes").attr('checked', 'checked');
		<%}else{%>
			$('[name="paymentResponsible"]').val('false');
			$("#payRes").attr('checked', '');
		<%}%>
		<%}%>
	}
	function hideView() {
		if ($('#is_not_mbr').is(':checked')) {
			$('#mbrUserContainer').show();
		} else {
			$('#mbrUserContainer').hide();
		}
		$('#paymentResponsibleBlock').show();
	}
	<%if(parentHasChild){
    %>
    $('#updateAccountTypeTable').remove();
    $('.update-button').remove();
    $("#accountTypeEdit-fm").find('legend').after('<span style="color:red;">Parent account has active child hence can not change account type!</span><br><br>');
    <%}%>
	
	<%if(isParent){
    %>
    $("#accountTypeEdit-fm").find('legend').after('<span style="color:red;">Please remove child under this account to switch to individual account</span><br><br>');
	$("#is_ind").attr('disabled', 'disabled');
    <%}%>
	
function formValidation(){
  var idxchild=<%=userDetails.getUserIndex()%>
  var idxparent=$('#index').val();
  if(idxchild==idxparent){
      document. getElementById("errorMsg").innerHTML = "<p style='color: red; font-size: 0.500em;'>A Child can not be parent of itself please select another parent !</p>";
	  document. getElementById("BUTTON_ID"). disabled = true;
	  $('#BUTTON_ID').hide();
  } 
}
	
function activateSubmitButton(){
     document. getElementById("errorMsg").innerHTML="";
	 document. getElementById("BUTTON_ID"). disabled = false;
	 $('#BUTTON_ID').show();
}	
</script>
<form id="accountTypeEdit-fm" action="<%=accountInforUpdateURL%>" method="POST">
	<fieldset>
		<legend id="errorMsg"></legend>
			<table id="updateAccountTypeTable">
					<alepo-core:tr>
						<alepo-core:td colspan="2">
							<%
							    if (request.getAttribute("mbrParentIndex") == null)
							    {
							%>
								<input type="radio" id="is_ind" name="<portlet:namespace/>isMBR" value="false"  
									onclick="hideMbrUserContainer();" <% if(!userDetails.isIsMbr() && (userDetails.getMbrUserIndex()==0)){%>checked="checked"<%}%>/>
								<liferay-ui:message key="INDIVIDUAL_ACCOUNT"/>
								<input type="radio" id="is_mbr" name="<portlet:namespace/>isMBR" value="true" 
									onclick="hideOnlyMbrUserContainer();" <%if(userDetails.isIsMbr()){%>checked="checked"<%} %> <%if(childToParentFlag){%>disabled="disabled"<%} %>/>
								<liferay-ui:message key="ROOT_ACCOUNT"/>
								<input type="radio" id="is_not_mbr" <%if(userDetails.isIsMbr()){%>disabled="disabled"<%}%>
									name="<portlet:namespace/>isMBR" value="false"																		
									onclick="showMbrUserContainer();" <% if(!userDetails.isIsMbr() && (userDetails.getMbrUserIndex()!=0)){%>checked="checked"<%}%>/>
								<liferay-ui:message key="CHILD_ACCOUNT" />
							<%
							    }
							%>
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td colspan="2" id="mbrUserContainer">
								<div id="parentBlock">
									<b for="mbrUserIndex">
											<liferay-ui:message key="PARENT_ACCOUNT" /></b>
										<input type="hidden" name="mbrUserIndex" id="index"
											value="<%=""%>">
										<input type="text" name="mbrUserName" readonly="readonly" id="name" value="<%=""%>">
										<%
											if (request.getAttribute("mbrParentIndex") == null)
											{
										%>
										<portlet:renderURL var="mbrSearchUrl"
											windowState="<%= LiferayWindowState.POP_UP.toString() %>">
											<portlet:param name="struts_action"
												value="/ase/openPageOn360Action" />
											<portlet:param name="CMD" value="user_popup" />
										</portlet:renderURL>

										<input  type="button" name="search" id="search-button" 
											onclick="activateSubmitButton(); var acWindow = modalPopup('Parent User','<%=mbrSearchUrl%>'); acWindow.focus();">
								</div>
								<div id="paymentResponsibleBlock" style="display:none">
									<br>
									<input type="checkbox" id="payRes"/>&nbsp;
									<b><liferay-ui:message key="PAYMENT_RESPONSIBLE" /></b>
									<input type="hidden" id="paymentResponsible"  name="paymentResponsible" <% if(userDetails.getPaymentResponsible()){%>value="true"<%}else{%>value="false"<%}%>/> 
								</div>	
								<%
								    }
								%>
						
						</alepo-core:td>
					</alepo-core:tr>
					<alepo-core:tr>
						<alepo-core:td>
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
		<input type="submit" class="update-button" id="BUTTON_ID" value="<liferay-ui:message key="UPDATE"/>" onclick="formValidation()">
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
		</div>
	</fieldset>
</form>
