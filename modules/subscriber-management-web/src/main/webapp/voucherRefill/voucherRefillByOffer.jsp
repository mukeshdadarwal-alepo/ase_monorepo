


<%@ include file="../init.jsp"%>

<%
	//Log logger_ = LogFactoryUtil.getLog(this.getClass());
	String subscriberID=ParamUtil.getString(request, "subscriberId");
	String subscriberIndex=ParamUtil.getString(request, "subscriberIndex");
	String planIndex=ParamUtil.getString(request, "planIndex");
	
	actionURL.setParameter("subscriberId",subscriberID);
	actionURL.setParameter("subscriberIndex",subscriberIndex);
	actionURL.setParameter("CMD", "refillAccountByOffer");
	//logger_.info("fetching subscription identifier for , subscriberID: "+subscriberID+" , subscriberIndex :"+subscriberIndex);
	Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(subscriberID);
    Map<String, String> subscriptionIdentifierMap = SubscriptionIdentifierLocalServiceUtil.fetchUnqiueSubscriptionIdentifierKeyValueMap(
            subscriber.getSubscriberIndex());
    //logger_.debug("fetching subscription identifier for , subscriberID: "+subscriptionIdentifierMap.size());
    request.setAttribute("idMap", subscriptionIdentifierMap);
    
    try{
        ListOfferFacade facade=new ListOfferFacade("getPCOfferList");
        List<Map<String, String>> mapObj =facade.convertJSONArrayInRowMap(facade.getJSONArray("onlineOffers"), Long.parseLong(planIndex), "onlineOffers");
        //logger_.debug("No of offers for rechrge : "+mapObj.size());
        request.setAttribute("noOfOffers",mapObj.size());
        request.setAttribute("offerList",mapObj);
        }catch(Exception e){
            request.setAttribute("noOfOffers",0);	
            //logger_.error(e);        
        }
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
	 	jQuery('#pcOfferTable').dataTable({
 			"sPaginationType": "full_numbers",
			"bAutoWidth": false,
			"aoColumns": [{ "bSortable": false },{ "bSortable": false }]
 		});
	 });
	function onSuccessExecute(data){
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
</script>
<fieldset>

         <div class="card"><form id="alepo-physicalvoucherrefill-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<c:if test="${noOfOffers > 0}">
		<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
		<input type="hidden" id="identifier" name="" value=""/>
		<div class="taglib-search-iterator row px-4">
			<alepo-core:div class="col-md-6 pb-2" valign="top">
				<alepo-core:div class="row">
					<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="subscriptionIdentifier">
								<alepo-core:div class="row">
										<label><alepo-core:message key="SELECT_SUBSCRIPTION" dependson="subscriptionIdentifier"/><font color="red">*</font></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:select name="subscriptionIdentifier" class="required">
											<option value="">--Select Subscription--</option>
											<c:forEach items="${idMap}" var="identifier">
												<option value="${identifier.key}">${identifier.value}</option>
											</c:forEach>
									</alepo-core:select>		
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:div class="row" colspan="2"><hr></alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:div class="row" colspan="2">
									<div class="taglib-search-iterator row px-4" class="display" id="pcOfferTable">
										<thead>
											<alepo-core:div class="col-md-6 pb-2">		
												<th><liferay-ui:message key="OFFER_NAME" /><br></th>
												<th><liferay-ui:message key="OFFER_DESCRIPTION" /><br></th>
												<th><liferay-ui:message key="OFFER_PRICE" /><br></th>
												<th><liferay-ui:message key="SELECT_OFFER" /><br></th>
											</alepo-core:div>
										</thead>
										<tbody>
											<c:forEach items="${offerList}" var="offerObject">
												<alepo-core:div class="col-md-6 pb-2">
													<alepo-core:div class="row">${offerObject.name}</alepo-core:div>
													<alepo-core:div class="row">${offerObject.description}</alepo-core:div>
													<alepo-core:div class="row"><alepo-core:span currencyFormat="true" >${offerObject.price}</alepo-core:span></alepo-core:div>
													<alepo-core:div class="row"><input class="required" type="radio" name="offerId" value="${offerObject.id}"></alepo-core:div>
												</alepo-core:div>
											</c:forEach>
										</tbody>
									</div>
								</alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:div class="row" colspan="2"><hr></alepo-core:div>
							</alepo-core:div>
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:div class="row">
									<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
									</alepo-core:div>
								<alepo-core:div class="row">
									<textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
								</alepo-core:div>
							</alepo-core:div>
					</div>
				</alepo-core:div>
			</alepo-core:div>
		</div>
		<div class="alepo-card-body">
			<br>
			<hr>
			<br>
			<div class="actions alepo-card-footer p-3 mx-2"> 
				<alepo-core:submit id="save-button" type="submit" languageKey="RECHRGE"/>
				<alepo-core:button class="cancel-button" onclick="Liferay.Popup.close(this);" languageKey="CANCEL" />
			</div>
		</div>
	</c:if>
	<c:if test="${noOfOffers == 0}">
		<label><alepo-core:message key="OFFERS_UNAVAILABLE"/></label>
	</c:if></div>
</form> </div>

</fieldset>