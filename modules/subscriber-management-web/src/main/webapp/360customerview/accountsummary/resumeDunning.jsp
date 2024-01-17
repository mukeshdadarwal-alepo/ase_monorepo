<%@ include file="../../init.jsp"%>

<%

	
	actionURL.setParameter("CMD", "resumeDunning");
	actionURL.setParameter("callMethod", "resumeDunning");
	actionURL.setParameter("source", "CM");
	actionURL.setParameter("performedBy",LiferayExtensionHelper.getLoggedInUserScreenName());
	String subscriberId=request.getParameter("recId");
	actionURL.setParameter("subscriberId",subscriberId);

%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-suspendandunsuspend-fm', true, true);
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#displayError').css('display','none');
	}	
	function validateForm()
	{
		var validate = true;
		if( isEmpty($('#comment').val())){
			
			$('#displayError').html('Please enter comments');
			validate = false;
		}
		return validate;
	}
	function isEmpty(val){

		return (val === undefined || val == null || val.length <= 0) ? true : false;
	}
</script>
<fieldset>
         <div class="card">
            <form id="alepo-suspendandunsuspend-fm" name="<portlet:namespace/>fm"
                action="<%=actionURL%>" method="POST">
                <label id="displayError" generated="true" class="error manualCheck" />
                <input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
                <div class="row px-4">
                    <div class="col-md-6 pb-2">
                        <div class="row">
                            <div class="row px-4">			
                                <div class="col-md-6 pb-2">
                                    <div class="row">
                                        <label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
                                    </div>
                                    <div class="row">
                                        <textarea name="operationComment" id="comment" maxchars="750"></textarea>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="alepo-card-body">
                    <div class="actions alepo-card-footer p-3 mx-2"> 
                        <input id="update-button" type="submit" value="<liferay-ui:message key="SUBMIT"/>" onclick="return validateForm()">		
                        <input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
                    </div>
                </div>
            </form>
        </div>
</fieldset>