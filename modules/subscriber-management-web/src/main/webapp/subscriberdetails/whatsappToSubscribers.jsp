
<%@include file="../init.jsp"%>






<%
	String strutsPath = "/ase/subscriberdetails_action";
	
	actionURL.setParameter("CMD", "WhatsappBroadcastMessage");
	
	String mobileNoString="";
	boolean mobileNOExist = false; 
	String userIndexes = GetterUtil.getString(request.getParameter("userIndexes"));
	for(String userIndex:userIndexes.split(",")){
		long recId = Long.parseLong(userIndex);
		Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(recId);
		SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(recId);	
		if(!StringUtils.isEmpty(subscriberDetail.getMobile())){
			mobileNoString = mobileNoString +","+subscriberDetail.getMobile();
			mobileNOExist =true;
		}
	}
	
	if(mobileNOExist){
		mobileNoString = mobileNoString.replaceFirst(",", "");
	}
		
%>

<script type="text/javascript">

	jQuery(document).ready(function() {
	    makeAjaxSubmit('event-whatsapp-fm', true, true);		
		$("#event-whatsapp-fm").removeClass("crudform");
		$(".portlet-msg-success").html('');
	});

	
	function onSuccessExecute(data)	
	{
		$(".portlet-msg-success").html('<liferay-ui:message key="WHATSAPP_MESSAGE_QUEUED" />');
	}
	
	
</script>	
<style>
#event-whatsapp-fm label{
	padding-top:10px;
}
</style>	
<fieldset>
	
         
        <div class="card">
        <form id="event-whatsapp-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">

		<div class="alepo-card-body">
            <div class="row px-4 taglib-search-iterator">
		
		        <div class="col-md-6 pb-2"><div class="row"><br/></div></div>
		        <div class="col-md-6 pb-2">
			        <div class="row"><label><liferay-ui:message
					        key="CUSTOMER_DETAILS_SMS_BODY" /> <font color="red">*</font></label></div>
		        </div>
		        <div class="col-md-6 pb-2">
			        <div class="row"><textarea rows="20" cols="100"
					        name="WhatsappMessagebody" class="required"></textarea>
			        </div>
		        </div>	 
	        </div>
	        <br/>
	        <hr/>
	        <br/>
		</div>

		<div class="actions alepo-card-footer p-3 mx-2">
			 <%if(mobileNOExist){%>	
			 <input type="SUBMIT" class="sms-button" value="<liferay-ui:message key="SEND"/>" /> 
			 <%}else{%>
			   <span class="response portlet-msg-error"><liferay-ui:message key="WHATSAPP_NO_NOT_FOUND" /></span>
			 <%}%>
		</div>
			 
		<input type="hidden" name="RECEPIENTS" value="<%=mobileNoString%>" /> 
	</form>
    </div>
	
</fieldset>