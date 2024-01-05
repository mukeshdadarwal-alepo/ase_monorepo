<jsp:directive.page isELIgnored="false"/>
<%@page import="com.alepo.delegate.processor.voucher.ListOfferFacade"%>
<%@page import="java.util.Map.Entry"%>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>

<%
	//Log logger_ = LogFactoryUtil.getLog(this.getClass());
	String subscriberID=ParamUtil.getString(request, "subscriberId");
	String subscriberIndex=ParamUtil.getString(request, "subscriberIndex");
	String planIndex=ParamUtil.getString(request, "planIndex");
	actionURL.setParameter("struts_action", "/ase/customerview_action");
	actionURL.setParameter("subscriberId",subscriberID);
	actionURL.setParameter("subscriberIndex",subscriberIndex);
	
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	  String  affiliateName=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex()).getAffiliateName();
		actionURL.setParameter("affiliateId",affiliateName);
	}
	actionURL.setParameter("CMD", "refillAccountByOffer");
	PortletURL fetchOnlinevoucher = renderResponse.createActionURL();
	fetchOnlinevoucher.setParameter("struts_action", "/ase/customerview_action");
	fetchOnlinevoucher.setParameter("subscriberId", subscriberID);
	fetchOnlinevoucher.setParameter("features", "money");
	fetchOnlinevoucher.setParameter("CMD", "getPCOfferList");
	//logger_.info("fetching subscription identifier for , subscriberID: "+subscriberID+" , subscriberIndex :"+subscriberIndex);
	Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(subscriberID);
    Map<String, String> subscriptionIdentifierMap = SubscriptionIdentifierLocalServiceUtil.fetchUnqiueSubscriptionIdentifierKeyValueMap(
            subscriber.getSubscriberIndex());
    //logger_.debug("fetching subscription identifier for , subscriberID: "+subscriptionIdentifierMap.size());
    request.setAttribute("idMap", subscriptionIdentifierMap);
%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 $('.dynamicoffers').hide();
		 $('.error').hide();
		 $("#save-button").attr("disabled", true);
		 var changesDone = true;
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
		 $('#balance').change(function(){
		 $.ajax({
				type: "POST",
				dataType: "json",
				url: '<%=fetchOnlinevoucher%>',
				data: {"price":$(this ).val()},
				success: function(json)
				{
					
					console.log(JSON.stringify(json));
					if(json.statusCode == "0")
					{
						$('.dynamicrow').remove();
						$.each(json.additional.rowMap, function (i,obj){
							
							var tbl = ('#pcOfferTable');
							var $row = $('<tr class ="dynamicrow">'+
								'<td>'+obj.name+'</td>'+
								'<td>'+obj.description+'</td>'+
								'<td>'+obj.price+'</td>'+
								'<td> <input class="required" type="radio" name="offerId" value="'+obj.id+'"></td>'+
								'</tr>');  
							$('table> tbody:last').append($row);
						});
						$('.dynamicoffers').show();
						$('.error').hide();
						$("#save-button").attr("disabled", false);
						 if(changesDone)
						 {
							  jQuery('#pcOfferTable').dataTable({
								"sPaginationType": "full_numbers",
								"bAutoWidth": false,
								"aoColumns": [{ "bSortable": false },{ "bSortable": false }]
							});
							changesDone = false;
						 }
					}
					else
					{
						$('.dynamicoffers').hide();
						$('.dynamicrow').remove();
						$('.error').show();
						$("#save-button").attr("disabled", true);
					}
				},
				error: function(data)
				{
					$('.dynamicrow').remove();
					$('.dynamicoffers').hide();
					$('.error').show();
					 $("#save-button").attr("disabled", true);
				}
			});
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
							<alepo-core:tr dependson="BALANCE">
								<alepo-core:td>
										<label><alepo-core:message key="BALANCE" dependson="BALANCE"/><font color="red">*</font></label>
								</alepo-core:td>
								<alepo-core:td>
									<alepo-core:input  class="alepo-customtag-element" name="offerPriceUsedForRecharge"  id="balance"   />	
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr class="dynamicoffers">
								<alepo-core:td colspan="2"><hr></alepo-core:td>
							</alepo-core:tr >
							<alepo-core:tr class="dynamicoffers">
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
										</tbody>
									</table>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr class="dynamicoffers">
								<alepo-core:td colspan="2"><hr></alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr class="dynamicoffers">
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
		<div class ="alert alert-danger fade in alert-dismissable error">
				No offer found.
		</div>
		<div class="actions" > 
				<alepo-core:submit id="save-button" type="submit" languageKey="RECHRGE" />
				<alepo-core:button class="cancel-button" onclick="Liferay.Popup.close(this);" languageKey="CANCEL" />
		</div>

</form>
</fieldset>