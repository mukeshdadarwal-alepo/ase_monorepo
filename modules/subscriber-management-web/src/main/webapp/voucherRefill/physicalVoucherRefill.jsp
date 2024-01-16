

<%@ include file="../init.jsp"%>

<%
	//Log logger_ = LogFactoryUtil.getLog(this.getClass());
	String subscriberID=ParamUtil.getString(request, "subscriberId");
	String subscriberIndex=ParamUtil.getString(request, "subscriberIndex");
	actionURL.setParameter("mvcPath", "/ase/customerview_action");
	actionURL.setParameter("subscriberId",subscriberID);
	actionURL.setParameter("subscriberIndex",subscriberIndex);
	actionURL.setParameter("CMD", "refillAccountByVoucher");
	//logger_.info(" system cofiguration "+ ConfUtil.getInstance().getConfiguration("admin","scratchCardEnabled","cardRecharge"));
	Map<String, String> configuration =ConfUtil.getInstance().getConfiguration("admin","scratchCardEnabled","cardRecharge");
	
	request.setAttribute("scratchCardEnabled",configuration.get("scratchCardEnabled"));
	//logger_.info("fetching subscription identifier for , subscriberID: "+subscriberID+" , subscriberIndex :"+subscriberIndex);
	Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(subscriberID);
	Map<String, String> subscriptionIdentifierMap = ServicesTransactionsLocalServiceUtil.fetchUnqiueServiceIdentifierMap(
            subscriber.getSubscriberIndex(), subscriber.getProductIndex());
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
		 		$('#identifier').val(identifier[2]);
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
<alepo-core:div class="container">
<form id="alepo-physicalvoucherrefill-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<input type="hidden" id="identifier" name="" value=""/>
	<alepo-core:div class="taglib-search-iterator">
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-6 pb-2">
								<label><alepo-core:message key="SELECT_SUBSCRIPTION" /> <font color="red">*</font></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:select name="subscriptionIdentifier" class="required">
										<option value="">--Select Subscription--</option>
										<c:forEach items="${idMap}" var="identifier">
											<option value="${identifier.key}">${identifier.value}</option>
										</c:forEach>
								</alepo-core:select>		
							</alepo-core:div>
						</alepo-core:div>
				<!-- this below block is visible depend on  scratchCardEnabled system configuration -->
					<c:choose>
					<c:when test="${scratchCardEnabled}">
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-6 pb-2">
								<label>
									<alepo-core:message key="SCRATCH_CARD"  /></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:input name="pin"  id="pin"   />
								 <input type="hidden" name="<portlet:namespace/>voucherId"  id="voucherId"   />
							</alepo-core:div>
						</alepo-core:div>
					 </c:when>
					 <c:when test="${ not scratchCardEnabled}">
					    <alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-6 pb-2">
								<label>
									<alepo-core:message key="PREPAID_CARD_ID"  /></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:input name="voucherId"  id="voucherId"   />
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-6 pb-2">
								<label>
									<alepo-core:message key="CARD_PASSWORD" /></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:input name="pin" id="pin" />
							</alepo-core:div>
						</alepo-core:div>
					 </c:when>
					 </c:choose>
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-6 pb-2">
								<label><alepo-core:message key="Comments" /><font color="red">*</font></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:textarea name="operationComment" class="required" maxchars="750"></alepo-core:textarea>
							</alepo-core:div>
						</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
	
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
			<alepo-core:submit class="save-button" id="save-button" languageKey="Recharge"/>
	</alepo-core:div>
</form>
</alepo-core:div>