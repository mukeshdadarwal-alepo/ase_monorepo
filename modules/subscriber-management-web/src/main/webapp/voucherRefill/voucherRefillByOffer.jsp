<jsp:directive.page isELIgnored="false"/>
<%@page import="com.alepo.delegate.processor.voucher.ListOfferFacade"%>
<%@page import="java.util.Map.Entry"%>
<%@ include file="../init.jsp"%>

<%
	//Log logger_ = LogFactoryUtil.getLog(this.getClass());
	String subscriberID=ParamUtil.getString(request, "subscriberId");
	String subscriberIndex=ParamUtil.getString(request, "subscriberIndex");
	String planIndex=ParamUtil.getString(request, "planIndex");
	actionURL.setParameter("struts_action", "/ase/customerview_action");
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
<form id="alepo-physicalvoucherrefill-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<c:if test="${noOfOffers > 0}">
		<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
		<input type="hidden" id="identifier" name="" value=""/>
		<table class="taglib-search-iterator" width="90%">
			<alepo-core:tr valign="top">
				<alepo-core:td>
					<table class="taglib-search-iterator" >
							<alepo-core:tr dependson="subscriptionIdentifier">
								<alepo-core:td>
										<label><alepo-core:message key="SELECT_SUBSCRIPTION" dependson="subscriptionIdentifier"/><font color="red">*</font></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:select style="width: 140px;" name="subscriptionIdentifier" class="required">
											<option value="">--Select Subscription--</option>
											<c:forEach items="${idMap}" var="identifier">
												<option value="${identifier.key}">${identifier.value}</option>
											</c:forEach>
									</alepo-core:select>		
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td colspan="2"><hr></alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td colspan="2">
									<table class="taglib-search-iterator" class="display" id="pcOfferTable" >
										<thead>
											<alepo-core:tr>		
												<th><liferay-ui:message key="OFFER_NAME" /><br></th>
												<th><liferay-ui:message key="OFFER_DESCRIPTION" /><br></th>
												<th><liferay-ui:message key="OFFER_PRICE" /><br></th>
												<th><liferay-ui:message key="SELECT_OFFER" /><br></th>
											</alepo-core:tr>
										</thead>
										<tbody>
											<c:forEach items="${offerList}" var="offerObject">
												<alepo-core:tr>
													<alepo-core:td>${offerObject.name}</alepo-core:td>
													<alepo-core:td>${offerObject.description}</alepo-core:td>
													<alepo-core:td><alepo-core:span currencyFormat="true" >${offerObject.price}</alepo-core:span></alepo-core:td>
													<alepo-core:td><input class="required" type="radio" name="offerId" value="${offerObject.id}"></alepo-core:td>
												</alepo-core:tr>
											</c:forEach>
										</tbody>
									</table>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td colspan="2"><hr></alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td >
									<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
									</alepo-core:td>
								<alepo-core:td >
									<textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
								</alepo-core:td>
							</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<br>
		<hr>
		<br>
	
		<div class="actions" > 
				<alepo-core:submit id="save-button" type="submit" languageKey="RECHRGE"/>
				<alepo-core:button class="cancel-button" onclick="Liferay.Popup.close(this);" languageKey="CANCEL" />
		</div>
	</c:if>
	<c:if test="${noOfOffers == 0}">
		<label><alepo-core:message key="OFFERS_UNAVAILABLE"/></label>
	</c:if>
</form>
</fieldset>