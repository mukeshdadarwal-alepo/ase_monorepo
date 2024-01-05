<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<jsp:directive.page isELIgnored="false"/>
<%@ include file="../init.jsp"%>
<%
	String userId=request.getParameter("userId");
    Subscriber subscriber=SubscriberLocalServiceUtil.getSubscriber(userId);
    String userRewardPoint=String.valueOf(SubscriberRewardPointLocalServiceUtil.getRewardPoint(subscriber.getSubscriberIndex()));
    actionURL.setParameter("struts_action","/ase/openPageOn360Action");
    actionURL.setParameter("CMD","redeemRewardPoints");
    actionURL.setParameter("subscriberId",userId);
    
    DelegateContext context=new DelegateContext();
	context.setValue("subscriberId",userId);
	context.setOperationCode("getRedemptionOffers");
	DelegateResponse delegateResponse=DelegateHandler.getInstance().process(context);
	request.setAttribute("offerList",delegateResponse.getKeyparamMap().get("rowMap"));
	request.setAttribute("userRewardPoint",userRewardPoint);
	  Map<String, String> subscriptionIdentifierMap = SubscriptionIdentifierLocalServiceUtil.fetchUnqiueSubscriptionIdentifierKeyValueMap(
	            subscriber.getSubscriberIndex());
	    request.setAttribute("idMap", subscriptionIdentifierMap);
	   
	 
%>
<script type="text/javascript">

jQuery('#voucherOfferTable').dataTable({
	"sPaginationType": "full_numbers",
	"bAutoWidth": false,
	"aoColumns": [{ "bSortable": false },{ "bSortable": false }]
	});
	
$(document).ready(function() {	
$('#alepo-pointsredemption-fm #subscriptionIdentifier').change(function(){
	 if($(this).val() && $(this).val()!=''){
		var identifier=$(this).val().split("-");
		$('#identifier').attr("name",identifier[1]);
		$('#identifier').val(identifier[0]);
	 }
});
});    
		var balanceAfterDeduction;
		function deductePoint(controlName,index)
		{
			var userBonusPoints=jQuery('.userBonusPoints').val();
			var offerPoints = jQuery(controlName).val();
			balanceAfterDeduction = parseFloat(userBonusPoints)-parseFloat(offerPoints);
			jQuery('.bonusPoints').text(balanceAfterDeduction);
			jQuery('#templates').val(jQuery('#templates'+index).val());
			$('.selectedOfferId').val(index);
			//$('.selectedOfferId').val(jQuery('#templates'+index).val());
			$('.selectedOfferPointCost').val(offerPoints);
		}
		
		
		
		function validateTransferSubmit()
		{
			
			jQuery('.userBonusPoints').val(balanceAfterDeduction);
			var flag = false;
			var pointsUsed = 0;
			$(".offerSelection").each(function()
			{
    			if(this.checked)
    			{
    				flag = true;
    				pointsUsed = jQuery(this).val();
    				
    			}
			});
			if(flag)
			{
				var bonusPoints = jQuery('.bonusPoints').text();
				if(parseFloat(bonusPoints)>=0)
				{
					var result = confirm("Are you sure?\nYour reward points used: " + pointsUsed + ".\nRemaining reward points are: " + bonusPoints);
					if(result==true)
					{
						return true;
					}
					else
					{
						return false;
					}
				}
				else
				{
					alert("You don't have sufficient reward points to redeem points with this offer.\nPlease select another offer");
					return false;
				}
			}
			else
			{
				alert("Please select atleast one offer to redeem.");
				return false;
			}
		}
		
	
$(document).ready(function() {
  makeAjaxSubmit("alepo-pointsredemption-fm", false, true);			
});

function onSuccessExecute(data){
	$('#reload-account-summary').click();
	$('#cancel-button').click();
}
</script>

<form id="alepo-pointsredemption-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>"	method="POST">
	<input type="hidden" id="identifier" name="" value=""/>
		<table class="taglib-search-iterator">
		 	  <alepo-core:tr>
				<alepo-core:td>
						<label><liferay-ui:message key="SELECT_SUBSCRIPTION" /><font color="red">*</font></label>
				</alepo-core:td>
				<alepo-core:td>
						<alepo-core:select style="width: 150px;" name="subscriptionIdentifier" class="required">
								<option value="">--Select Subscription--</option>
								<c:forEach items="${idMap}" var="identifier">
									<option value="${identifier.key}">${identifier.value}</option>
					          </c:forEach>
					    </alepo-core:select>		
				</alepo-core:td>
			</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td width="50%">
				<label><liferay-ui:message key="BONUSPOINTSBALANCES"/></label>	
			</alepo-core:td>
			<alepo-core:td width="50%">
				<span >${userRewardPoint}</span>
			</alepo-core:td>
        </alepo-core:tr>
        <alepo-core:tr style="display:none">
           <alepo-core:td width="50%">
				<label><liferay-ui:message key="REMAININGBONUSPOINTSBALANCES"/></label>	
			</alepo-core:td>
			<alepo-core:td width="50%">
				 	<input type="hidden" class="userBonusPoints" name="userBonusPoints" value="${userRewardPoint}">
					<input type="hidden" class="userId" name="userId" value="<%=userId %>"> 
					<span class="bonusPoints">${userRewardPoint}</span>
			</alepo-core:td>
			<input type="hidden" class="selectedOfferId" name="offerId" />
			<input type="hidden" class="selectedOfferPointCost" name="pointCost" >
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td colspan="2"></alepo-core:td>
		</alepo-core:tr>
		<alepo-core:tr>
			<alepo-core:td colspan="2">
				<table class="taglib-search-iterator display" width="100%"  id="voucherOfferTable">
					<thead>
						<alepo-core:tr>
							<th>
							<liferay-ui:message key="VOUCHERS"/>
							</th>
							<th>
							<liferay-ui:message key="OFFER_DESCRIPTION"/>
							</th>
						
							<th>	<liferay-ui:message key="POINTSCOSTS"/></th>
						
							<th>	<liferay-ui:message key="CHOOSE"/></th>
						</alepo-core:tr>
					</thead>
			        <c:forEach items="${offerList}" var="offerObject">
					<alepo-core:tr>
						<alepo-core:td>  
						 	<input type="hidden" id="templates${offerObject.offerId}" value="${offerObject.name}">${offerObject.name}
						 	<input type="hidden" name="offerName" id="templates" />
						</alepo-core:td>
						<alepo-core:td style="width:35%">
							${offerObject.description}
						</alepo-core:td>
						<alepo-core:td>
							<input type="hidden" name="pointCostValue" value="${offerObject.pointCost}">${offerObject.pointCost}
						</alepo-core:td>
						<alepo-core:td>
							<input type="radio" name="pointsCost" class="offerSelection" value="${offerObject.pointCost}" onchange='javscript: deductePoint(this,"${offerObject.offerId}");'/>
						</alepo-core:td>
					</alepo-core:tr>
			      </c:forEach>
				</table>
			</alepo-core:td>
		</alepo-core:tr>
		</table>
		<br>
		<hr>
		<br>
		<alepo-core:div class="actions">
			<alepo-core:submit  id="save-button"  languageKey="REWARD_POINT_REDEEM" onclick="return validateTransferSubmit();" />
			<alepo-core:button id="cancel-button" languageKey="CANCEL" onClick="Liferay.Popup.close(this)"/>
		</alepo-core:div>
</form>
