
<%@ include file="../../../init.jsp"%>







<script type="text/javascript" src="/o/wintersky-theme/javascript/ase/onload.js?t=' + <%=request.getSession().getCreationTime()%> + '">
</script>
<%
    String recId = (String) request.getParameter("recId");
	Log logger = LogFactoryUtil.getLog("account type edit.jsp");
    Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL accountInforUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    accountInforUpdateURL.setParameter("subscriberIndex", recId);
    accountInforUpdateURL.setParameter("mvcPath", "/360customerview/view.jsp");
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
    DynamicQuery query = SubscriberDetailLocalServiceUtil.dynamicQuery()
	.add(PropertyFactoryUtil.forName("mbrUserIndex").ge((int)userDetails.getUserIndex()));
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


<script type="text/javascript">
jQuery(document).ready(function() {
	if ($('#paymentResponsible').val() == "true") {
		$("#payRes").prop('checked', 'checked');
		if(<%=customerHierarchyControlValue%> == "1" && <%=parentSubscriberPaymentResponsible%> == "0") {
			$("#payRes").prop('disabled', true);
		}
	}
	hideMbrUserContainer();
	makeAjaxSubmit('accountTypeEdit-fm', false, true);
	$('#payRes').change(function(){
     if($("#payRes").prop('checked')){
          $('[name="paymentResponsible"]').val('true');
     }else{
          $('[name="paymentResponsible"]').val('false');
     }
	});
});
function onSuccessExecute(data){
	 parent.$('#reload-account-summary').click();
	 $('.update-button').remove();
}
function setNameandIndexValue(index,name){
	jQuery('#index').val(index);
	jQuery('#name').val(name);
}
function hideMbrUserContainer(){
	//$('#mbrUserContainer').hide();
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
			$("#name").prop("required", "true");
		}
}
function hideOnlyMbrUserContainer() {
	$('#mbrUserContainer').show();
	$('#index').val('');
	$('#name').val('');
	$('#parentBlock').hide();
	$('#paymentResponsibleBlock').show();
	$("#payRes").prop('disabled', 'disabled');
	$("#payRes").prop('readonly', 'readonly');
	$("#payRes").prop('checked', 'checked');
	$('[name="paymentResponsible"]').val('true');
	$("#name").removeAttr('required');
}
function showMbrUserContainer(){
	$('#mbrUserContainer').show();
	$('#parentBlock').show();
	$("#payRes").prop('disabled', '');
	$("#payRes").prop('readonly', '');
	$("#payRes").prop('checked', '');
	$('[name="paymentResponsible"]').val('false');
	$("#name").prop("required", "true");
	<%if(parentSubscriber != null)
	{%>
	$('#index').val('<%=parentSubscriber.getSubscriberIndex()%>');
	$('#name').val('<%=parentSubscriber.getSubscriberId()%>');
	<% if(userDetails.getPaymentResponsible()){%>
			$('[name="paymentResponsible"]').val('true');
			$("#payRes").prop('checked', 'checked');
		<%}else{%>
			$('[name="paymentResponsible"]').val('false');
			$("#payRes").prop('checked', '');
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
<alepo-core:div class="container-fluid">
<form id="accountTypeEdit-fm" action="<%=accountInforUpdateURL%>" method="POST">
			<alepo-core:div id="updateAccountTypeTable">
					<alepo-core:div class="row px-4">
						<alepo-core:div class="col-md-12 pb-2 pt-1">
							<%
							    if (request.getAttribute("mbrParentIndex") == null)
							    {
							%>
								<input type="radio" id="is_ind" name="<portlet:namespace/>isMBR" value="false"  
									onclick="hideMbrUserContainer();" <% if(!userDetails.isIsMbr() && (userDetails.getMbrUserIndex()==0)){%>checked="checked"<%}%>/>
								&nbsp;&nbsp;<liferay-ui:message key="INDIVIDUAL_ACCOUNT"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								<input type="radio" id="is_mbr" name="<portlet:namespace/>isMBR" value="true" 
									onclick="hideOnlyMbrUserContainer();" <%if(userDetails.isIsMbr()){%>checked="checked"<%} %> <%if(childToParentFlag){%>disabled="disabled"<%} %>/>
								&nbsp;&nbsp;<liferay-ui:message key="PARENT_ACCOUNT"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
								<input type="radio" id="is_not_mbr" <%if(userDetails.isIsMbr()){%>disabled="disabled"<%}%>
									name="<portlet:namespace/>isMBR" value="false"																		
									onclick="showMbrUserContainer();" <% if(!userDetails.isIsMbr() && (userDetails.getMbrUserIndex()!=0)){%>checked="checked"<%}%>/>
								&nbsp;&nbsp;<liferay-ui:message key="CHILD_ACCOUNT" />
							<%
							    }
							%>
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="row px-4">
						<alepo-core:div class="col-md-12 pb-2" id="mbrUserContainer">
								<div id="parentBlock">
									<b for="mbrUserIndex" class="row px-4">
											<liferay-ui:message key="PARENT_ACCOUNT" /></b>
									<div class="row px-4">
										<input type="hidden" name="mbrUserIndex" id="index"
										value="<%=""%>">					
											<input type="text" name="mbrUserName" readonly="readonly" id="name" value="<%=""%>">
										<%
											if (request.getAttribute("mbrParentIndex") == null)
											{
										%>
										<portlet:renderURL var="mbrSearchUrl"
											windowState="<%= LiferayWindowState.POP_UP.toString() %>">
											<portlet:param name="mvcPath"
												value="/360customerview/accountsummary/userpopup.jsp" />
											<portlet:param name="CMD" value="user_popup" />
										</portlet:renderURL>

										<button  type="button" name="search" class="btn btn-outline-primary"
											onclick="activateSubmitButton(); var acWindow = modalPopup('Parent User','<%=mbrSearchUrl%>',800,600,'listsPopup'); acWindow.focus();"><i class="fa-solid fa-magnifying-glass"></i></button>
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
						
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="row px-4">
						<alepo-core:div class="col-md-12 pb-2">
							<b><liferay-ui:message key="Comments" /></b><font color="red">*</font>
						<br>
							<textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
		<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
			<input type="submit" class="update-button" value="<liferay-ui:message key="UPDATE"/>">
			<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
		</alepo-core:div>
	</form>
</alepo-core:div>