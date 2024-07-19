<%@ include file="../../init.jsp"%>

<%
	actionURL.setParameter("CMD", "approvePaymentPending");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
	actionURL.setParameter("overridePrimaryKeyWith", "subscriberIndex");
	String suspendUserId=request.getParameter("recId");
	actionURL.setParameter("subscriberId",suspendUserId);
%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-approveAccount-fm', true, true);
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
</script>

<div class="container-fluid">
   <form id="alepo-approveAccount-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
      <input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
         <div class="row px-4">
            <div class="col-md-6 pb-2" id="comment">
               <div class="row"><liferay-ui:message key="APPROVE_PAYMENT_PENDING"/></div>
            </div>
            <div class="col-md-6 pb-2">
               <div class="row">
                  <label><liferay-ui:message key="COMMENTS" /><font color="red">*</font></label>
               </div>
               <div class="row">
                  <textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
               </div>
            </div>
         </div>
         <div class="actions alepo-card-footer p-3 mx-2"> 
            <button id="update-button" type="submit"><i class="fa-solid fa-check btn-icon"></i><liferay-ui:message key="APPROVE"/>
           </button>           
           <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);">
            <i class="fa-solid fa-xmark btn-outline-icon"></i> 
            <liferay-ui:message key="CANCEL"/>
        </button>
         </div>
   </form>
</div>