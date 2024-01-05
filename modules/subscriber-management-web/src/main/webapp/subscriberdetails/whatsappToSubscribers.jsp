<jsp:directive.page isELIgnored="false"/>
<%@include file="../init.jsp"%>
<jsp:directive.page import= "java.time.temporal.ChronoUnit"/>
<jsp:directive.page import= "org.apache.commons.lang.time.DateUtils"/>
<jsp:directive.page import= "com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import= "org.apache.commons.lang.StringUtils"/>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>

<%
	String strutsPath = "/ase/subscriberdetails_action";
	actionURL.setParameter("struts_action", strutsPath);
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
	<form id="event-whatsapp-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" width="80%"  method="POST">

		<table  class="taglib-search-iterator">
		
		<tr><td><br/></td></tr>
		<tr>
			<td colspan=2><label><liferay-ui:message
					key="CUSTOMER_DETAILS_SMS_BODY" /> <font color="red">*</font></label></td>
		</tr>
		<tr>
			<td colspan=2><textarea rows="20" cols="100"
					name="WhatsappMessagebody" class="required"></textarea>
			</td>
		</tr>	 
		</table>
			<br/>
			<hr/>
			<br/>
            		
			<div class="actions">
				 <%if(mobileNOExist){%>	
				 <input type="SUBMIT" class="sms-button" value="<liferay-ui:message key="SEND"/>" /> 
				 <%}else{%>
				   <span class="response portlet-msg-error"><liferay-ui:message key="WHATSAPP_NO_NOT_FOUND" /></span>
				 <%}%>
			</div>
			 
		<input type="hidden" name="RECEPIENTS" value="<%=mobileNoString%>" /> 
	</form>
	
</fieldset>