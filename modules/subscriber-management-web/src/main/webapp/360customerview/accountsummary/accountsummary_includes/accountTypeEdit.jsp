<%@ include file="../../../init.jsp"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil" %>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.userhierarchy.SubscriberHierarchyFacade" %>
<%@ page import="com.liferay.portal.kernel.json.JSONFactoryUtil" %>
<%@ page import="com.liferay.portal.kernel.json.JSONArray" %>

<%
    String recId = (String) request.getParameter("recId");
	Log logger = LogFactoryUtil.getLog("account type edit.jsp");
    Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
    PortletURL accountInforUpdateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    accountInforUpdateURL.setParameter("subscriberIndex", recId);
    accountInforUpdateURL.setParameter("mvcPath", "/360customerview/view.jsp");
    accountInforUpdateURL.setParameter("CMD", "updateAccountType");
    accountInforUpdateURL.setParameter("ENTITY", SubscriberDetail.class.getName());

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
    DynamicQuery query = SubscriberDetailLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("mbrUserIndex").eq((int)userDetails.getUserIndex()));
	List<Object> childUserList=SubscriberDetailLocalServiceUtil.dynamicQuery(query);
	if(userDetails.isIsMbr() && childUserList.size()>0){
	    parentHasChild=true;
	}
	
	SubscriberHierarchy subHierarchy = SubscriberHierarchyLocalServiceUtil.findBySubscriberIndex(new Long(recId));
	boolean isParent = (subHierarchy != null && subHierarchy.getIsParent() == 1);
	
	boolean childToParentFlag=false;
	if(!userDetails.isIsMbr()&&userDetails.getMbrUserIndex()!=0){
	    childToParentFlag=true;
	}
	Set<String> childSubscribers = SubscriberHierarchyFacade.findSubscriberChildrenIndexes(new Long(recId));
    JSONArray jsonChildSubscribers = JSONFactoryUtil.createJSONArray();
    for (String childSubscriber : childSubscribers) {
        jsonChildSubscribers.put(childSubscriber);
    }
%>

<script type="text/javascript">
jQuery(document).ready(function() {
	<%if(parentHasChild){%>
    	$('#updateAccountTypeTable').remove();
    	$('.update-button').remove();
		$("#accountTypeEdit-fm").find('legend').after('<span style="color:red;"><liferay-ui:message key="CANNOT_CHANGE_ACCOUNT_TYPE"/></span><br><br>');
    <%}%>
	
	<%if(isParent){%>
		$("#accountTypeEdit-fm").find('legend').after('<span style="color:red;"><liferay-ui:message key="REMOVE_CHILD_UNDER_ACCOUNT"/></span><br><br>');
		$("#is_ind").attr('disabled', 'disabled');
    <%}%>
    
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
function setNameAndIndexValue(index,name){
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
	
function formValidation(){
  var idxchild=<%=userDetails.getUserIndex()%>
  var subscriber=<%=childSubscribers%>
  var childSubscribers = <%= jsonChildSubscribers.toJSONString() %>;
  var idxparent=$('#index').val();
  if(idxchild==idxparent){
      showErrorAlert('', '<liferay-ui:message key="CHILD_CANNOT_BE_PARENT_OF_ITSELF"/>');
	  document.getElementById("updateAccountType").disabled = true;
	  $('#updateAccountType').hide();
  } 
  if (childSubscribers.indexOf(idxparent) !== -1) {
      showErrorAlert('', '<liferay-ui:message key="PARENT_CANNOT_BE_CHILD_OF_SUBSCRIBER"/>');
      document.getElementById("updateAccountType").disabled = true;
      $('#updateAccountType').hide();
      return;
  }
}
	
function activateSubmitButton(){
	 document.getElementById("updateAccountType").disabled = false;
	 $('#updateAccountType').show();
}	
</script>

<alepo-core:div class="container-fluid">
   <form id="accountTypeEdit-fm" action="<%=accountInforUpdateURL%>" method="POST">
   <legend id="errorMsg"></legend>
      <alepo-core:div class="row px-4" id="updateAccountTypeTable">
         <alepo-core:div class="col-md-12 pb-4 pt-2 px-0">
            <div class="row">
            <%if (request.getAttribute("mbrParentIndex") == null){%>
            <div class="col-4 d-flex">
               <input type="radio" class="mr-2" id="is_ind" name="<portlet:namespace/>isMBR" value="false"  
                  onclick="hideMbrUserContainer();" <% if(!userDetails.isIsMbr() && (userDetails.getMbrUserIndex()==0)){%>checked="checked"<%}%>/><liferay-ui:message key="INDIVIDUAL_ACCOUNT"/>
            </div>
            <div class="col-4 d-flex">
               <input type="radio" class="mr-2" id="is_mbr" name="<portlet:namespace/>isMBR" value="true" 
                  onclick="hideOnlyMbrUserContainer();" <%if(userDetails.isIsMbr()){%>checked="checked"<%} %> <%if(childToParentFlag){%>disabled="disabled"<%} %>/><liferay-ui:message key="ROOT_ACCOUNT"/>
            </div>
            <div class="col-4 d-flex">
               <input type="radio" class="mr-2" id="is_not_mbr" <%if(userDetails.isIsMbr()){%>disabled="disabled"<%}%>
                  name="<portlet:namespace/>isMBR" value="false"																		
                  onclick="showMbrUserContainer();" <% if(!userDetails.isIsMbr() && (userDetails.getMbrUserIndex()!=0)){%>checked="checked"<%}%>/><liferay-ui:message key="CHILD_ACCOUNT" />
            </div>
               <%}%>
            </div>
         </alepo-core:div>
         <alepo-core:div class="col-md-12 pb-4" id="mbrUserContainer">
            <div class="row" id="parentBlock">
               <b class="pt-2" for="mbrUserIndex"><liferay-ui:message key="PARENT_ACCOUNT" /></b>
               <input type="hidden" name="mbrUserIndex" id="index" value="<%=""%>">
               <%
                  if (request.getAttribute("mbrParentIndex") == null)
                  {
                  %>
               <portlet:renderURL var="mbrSearchUrl"
                  windowState="pop_up">
                  <portlet:param name="mvcPath" value="/360customerview/accountsummary/userpopup.jsp" />
                  <portlet:param name="CMD" value="user_popup" />
               </portlet:renderURL>
               <alepo-core:buttonsearch id="name" readOnly="readonly" preJs="activateSubmitButton();" buttonName="search" buttonClass="" iconClass="" name="mbrUserName" popuptitle="PARENT_USER" modalurl="<%=mbrSearchUrl.toString()%>" popupwidth="700" popupheight="600" popupId="listsPopup" />
            </div>
            <div class="row" id="paymentResponsibleBlock" style="display:none">
               <input type="checkbox" id="payRes"/>&nbsp;
               <b><liferay-ui:message key="PAYMENT_RESPONSIBLE" /></b>
               <input type="hidden" id="paymentResponsible"  name="paymentResponsible" <% if(userDetails.getPaymentResponsible()){%>value="true"<%}else{%>value="false"<%}%>/> 
            </div>
            <%}%>
         </alepo-core:div>
         <alepo-core:div class="col-md-12 pb-2">
            <div class="row">
               <b><liferay-ui:message key="COMMENTS" /></b>
               <font color="red">*</font>
            </div>
            <div class="row">
               <textarea name="<portlet:namespace/>operationComment" class="required" maxlength="750"></textarea>
            </div>
         </alepo-core:div>
      </alepo-core:div>
      <alepo-core:div class="actions alepo-card-footer mx-2">
      	<%if(isShowable("userAccountType")){ %>
			 <button type="submit" id="updateAccountType" class="update-button" onclick="formValidation()"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
			</button>
		<%} %>
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
		</button>
      </alepo-core:div>
   </form>
</alepo-core:div>