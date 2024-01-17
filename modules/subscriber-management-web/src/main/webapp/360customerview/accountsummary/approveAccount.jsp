<%@ include file="../../init.jsp"%>

<%
	

	String strutsPath = "/ase/user_autoapprove_action";
	
	actionURL.setParameter("CMD", "approveSubscriber");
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
<fieldset>

 

<div class="card">
    <form id="alepo-approveAccount-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
        <input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
        <h4 class="alepo-card-header generic-text-color"></h4>
        <div class="div alepo-card-body">
            <div class="row px-4">
                <div class="col-md-6 pb-2" valign="top">
                    <div class="row">
                        <div class="row px-4">
                            <div class="col-md-6 pb-2" id="comment">
                                <div class="row" colspan="2"><liferay-ui:message key="CUSTOMER_ACCOUNT_APPROVE"/></div>
                            </div>              
                            <div class="col-md-6 pb-2">
                                <div class="row">
                                    <label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
                                </div>
                                <div class="row">
                                    <textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            <br>
            <hr>
            <br>
            <div class="actions alepo-card-footer p-3 mx-2"> 
                <input id="update-button" type="submit" value="Approve">
                <input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
            </div>
        </div>
    </form>
</div>
</fieldset>