<%@page import="java.util.Map.Entry"%>
<jsp:directive.page isELIgnored="false"/>
<%@ include file="../init.jsp"%>

<%
	//Log logger_ = LogFactoryUtil.getLog(this.getClass());
	String subscriberID=ParamUtil.getString(request, "subscriberId");
	String subscriberIndex=ParamUtil.getString(request, "subscriberIndex");
	actionURL.setParameter("struts_action", "/ase/customerview_action");
	actionURL.setParameter("subscriberId",subscriberID);
	actionURL.setParameter("subscriberIndex",subscriberIndex);
	actionURL.setParameter("CMD", "refillAccountByVoucher");
	//logger_.info(" system cofiguration "+ ConfUtil.getInstance().getConfiguration("admin","scratchCardEnabled","cardRecharge"));
	Map<String, String> configuration =ConfUtil.getInstance().getConfiguration("admin","scratchCardEnabled","cardRecharge");
	
	request.setAttribute("scratchCardEnabled",configuration.get("scratchCardEnabled"));
	//logger_.info("fetching subscription identifier for , subscriberID: "+subscriberID+" , subscriberIndex :"+subscriberIndex);
	Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(subscriberID);
	Map<String, String> subscriptionIdentifierMap = SubscriptionIdentifierLocalServiceUtil.fetchUnqiueSubscriptionIdentifierKeyValueMap(
            subscriber.getSubscriberIndex());
   // logger_.info("fetching subscription identifier for , subscriberID: "+subscriptionIdentifierMap.size());
    request.setAttribute("idMap", subscriptionIdentifierMap);
%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-physicalvoucherrefill-fm', true, true);
	 	 $('#subscriptionIdentifier').change(function(){
	 		 if($(this).val() && $(this).val()!=''){
	 			console.log('selected value : '+$(this).val());		
	 			var identifier=$(this).val().split("-");
		 		$('#identifier').attr("name",identifier[1]);
		 		$('#identifier').val(identifier[0]);
	 		 }else{
	 			console.log('selected value in else : '+$(this).val());
	 		 }
	 		
	 	 });
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
	function onfailureExecute(data){
		console.log('data',data);
		if(data.statusCode=='900100155'){
			$('.response').remove();	
			var actionHTML = $('#alepo-physicalvoucherrefill-fm').find('.actions').html();
			data.statusText='Refill unsuccessfull, Invalid VoucherID or Pin';
			$('#alepo-physicalvoucherrefill-fm').parent('<filedset>').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
			$('#alepo-physicalvoucherrefill-fm').find('.actions').html(actionHTML);
		}
	}
</script>
<fieldset>
<form id="alepo-physicalvoucherrefill-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<input type="hidden" id="identifier" name="" value=""/>
	<table class="taglib-search-iterator" width="90%">
		<alepo-core:tr valign="top">
			<alepo-core:td>
				<table class="taglib-search-iterator">
						<alepo-core:tr>
							<alepo-core:td>
								<label><alepo-core:message key="SELECT_SUBSCRIPTION" /> <font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:select name="subscriptionIdentifier" class="required alepo-customtag-element">
										<option value="">--Select Subscription--</option>
										<c:forEach items="${idMap}" var="identifier">
											<option value="${identifier.key}">${identifier.value}</option>
										</c:forEach>
								</alepo-core:select>		
							</alepo-core:td>
						</alepo-core:tr>
				<!-- this below block is visible depend on  scratchCardEnabled system configuration -->
					<c:choose>
					<c:when test="${scratchCardEnabled}">
						<alepo-core:tr>
							<alepo-core:td>
								<label>
									<alepo-core:message key="SCRATCH_CARD"  /></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input  class="alepo-customtag-element" name="pin"  id="pin"   />
								 <input type="hidden"  class="alepo-customtag-element"  name="<portlet:namespace/>voucherId"  id="voucherId"   />
							</alepo-core:td>
						</alepo-core:tr>
					 </c:when>
					 <c:when test="${ not scratchCardEnabled}">
					    <alepo-core:tr>
							<alepo-core:td>
								<label>
									<alepo-core:message key="PREPAID_CARD_ID"  /><font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input   name="voucherId"  id="voucherId"   class="required alepo-customtag-element" />
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr>
							<alepo-core:td>
								<label>
									<alepo-core:message key="CARD_PASSWORD" /></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:input class="alepo-customtag-element" name="pin" id="pin" />
							</alepo-core:td>
						</alepo-core:tr>
					 </c:when>
					 </c:choose>
						<alepo-core:tr>
							<alepo-core:td>
								<label><alepo-core:message key="Comments" /><font color="red">*</font></label>
							</alepo-core:td>
							<alepo-core:td>
								<alepo-core:textarea name="operationComment" class="required alepo-customtag-element" maxchars="750"></alepo-core:textarea>
							</alepo-core:td>
						</alepo-core:tr>
				</table>
			</alepo-core:td>
		</alepo-core:tr>
	</table>
	<br>
	<hr>
	<br>
	<div class="actions"> 
			<alepo-core:submit class="save-button" id="save-button" languageKey="Recharge"/>
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
	</div>
</form>
</fieldset>