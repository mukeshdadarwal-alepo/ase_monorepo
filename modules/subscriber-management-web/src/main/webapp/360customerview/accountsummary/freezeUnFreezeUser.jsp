<%@ include file="../../init.jsp"%>
<%@page import="java.text.DateFormat"%>
<%@page import="java.text.SimpleDateFormat"%>


<%
	String mode = (String) request.getParameter("mode");
	String subscriberId = request.getParameter("recId");
	String subscriberIndex = request.getParameter("userIndex");
    String freezeUnFreezeMessage = "";
    String fixedFreezeFee = "0";
    String freezeFeePerBillingCycle = "0" ;
	String endFreezeDate = "";
	String startFreezeDate = "";
	String freezeRequestIndex = null;
	SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy");
	String currentDate = df.format(new Date());
	
	List<FreezeRequests> freezeRequestsList = null;
	FreezeRequests freezeRequests = null;
    FreezeAccountPolicy freezeAccountPolicy = null;
    Subscriber subscriber = null;
    String loggedInUserId = (String) sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("Constants","admin.conf");

    subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(subscriberIndex));
   	freezeAccountPolicy =  BillingPolicyLocalServiceUtil.fetchFreezeAccountPolicy(subscriber.getBillingPolicyIndex());
   	fixedFreezeFee = String.valueOf(freezeAccountPolicy.getFixedFreezeFee());
   	freezeFeePerBillingCycle = String.valueOf(freezeAccountPolicy.getFreezeFeePerBillingCycle());

 
	freezeRequestsList = FreezeRequestsLocalServiceUtil.getSubscriberCurrentYearActiveFreezeRequests(GetterUtil.getLong(subscriberIndex));
	if(freezeRequestsList.size() > 0)
	{
		freezeRequests = freezeRequestsList.get(0);
		startFreezeDate =  AjaxHelper.formatDate(freezeRequests.getStartFreezeDate());
		endFreezeDate =  AjaxHelper.formatDate(freezeRequests.getEndFreezeDate());
	}
	
    
    actionURL.setParameter("subscriberId", subscriberId);
    actionURL.setParameter("subscriberIndex", subscriberIndex);
    actionURL.setParameter("ENTITY", FreezeRequests.class.getName());
    
    
    if(mode.equals("Freeze"))
    {
    	freezeUnFreezeMessage = "Are you sure you want to freeze account ?";
    	actionURL.setParameter("CMD", "FreezeSubscriber");
    }
    else
    {
		 freezeRequestIndex = request.getParameter("freezeRequestIndex");
		 if(freezeRequestIndex == null) 
		 {
			freezeUnFreezeMessage = "Are you sure you want to unfreeze account ?";
			actionURL.setParameter("CMD", "UnfreezeSubscriber");
		 }
		 else 
		 {
			freezeUnFreezeMessage = "Are you sure you want to cancel freeze request ?";
			actionURL.setParameter("freezeRequestIndex", freezeRequestIndex);
			actionURL.setParameter("CMD", "cancelFreezeRequest");
		 }
    }
    
	
	String freezeStartDate = subscriber.getExpiryDateString();
	String freezeDuration = startFreezeDate +" To "+ endFreezeDate;
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("freezeUnFreezeMessage", freezeUnFreezeMessage);
    request.setAttribute("loggedInUserId", loggedInUserId);
    request.setAttribute("fixedFreezeFee", fixedFreezeFee);
    request.setAttribute("subscriberIndex", subscriberIndex);
    request.setAttribute("mode", mode);
    request.setAttribute("currencySymbol", constantsMap.get("CurrencySymbol"));
    request.setAttribute("freezeFeePerBillingCycle", freezeFeePerBillingCycle);
	request.setAttribute("freezeDuration", freezeDuration);
	request.setAttribute("freezeStartDate", freezeStartDate);
	request.setAttribute("freezeRequestIndex", freezeRequestIndex);
%>
<script type="text/javascript">
jQuery(document).ready(function() {
 	makeAjaxSubmit('alepo-freezeunfreeze-fm', true, true);
 	$('#alepo-freezeunfreeze-fm').submit(function() {
 	    var selectedDate = $('#fromDate').val();
 	    $('#fromDate_Field').val(selectedDate);
 	  });
 	$( ".datePicker" ).datepicker({
		showButtonPanel: true,
		changeMonth: true,
		changeYear: true,
		yearRange: "1900:2100",
        dateFormat: "MM dd, yy",
        buttonImageOnly: true,
        onSelect: function(selectedDate) {	
        	 if(selectedDate != '') {
        		 $(this).val(getDisplayDateFormat().format(new Date(selectedDate + " 00:00:00")));
            	$("#"+$(this).attr("id")+"_Field").val(getSearchDateFormat().format(new Date(selectedDate)));
				if("toDate" == $(this).attr("id") ||"fromDate" == $(this).attr("id") )
				{
					var today = new Date();
					hour = today.getHours();
					minuts = today.getMinutes();
					second = today.getSeconds();
					var currentTime = hour + ":" + minuts + ":" + second;
					$("#"+$(this).attr("id")+"_Field").val(getDisplayDateFormat().format(new Date(selectedDate)) + " " + currentTime);
				}
        	 }
        	 else
        	 {
        		 $("#"+$(this).attr("id")+"_Field").val("");
        	 }
         }
	});
});
    
    function onSuccessExecute(data)
    {
    	$('#reload-account-summary').click();
    	$('#update-button').css('display','none');
    	$('#comment').hide();
		parent.oTableFreezeRequests.draw(true);
    }
    
    function checkConfirmation() 
    {
    	var flag = false;
        var freezeUnFreezeMessage = '<%=freezeUnFreezeMessage%>';
        var r = confirm(freezeUnFreezeMessage);
		if (r == true) 
		{
			flag = true;
		}
		else 
		{
			flag = false;
		}
       	return flag;
    }
</script>
<alepo-core:div class="container-fluid">
    <form id="alepo-freezeunfreeze-fm" name="fm" action="${actionURL}" method="POST">
        <input type="hidden" name="loggedInUserId" value="${loggedInUserId}"/>
		<input type="hidden" name="fixedFreezeFee" value="${fixedFreezeFee}"/>
		<input type="hidden" name="processingFee" value="${fixedFreezeFee}"/>
		<input type="hidden" name="subscriberIndex" value="${subscriberIndex}"/>
		<input type="hidden" name="active" value="0"/>
		<input type="hidden" name="freezeFeePerBillingCycle" value="${freezeFeePerBillingCycle}"/>
        <alepo-core:div class="taglib-search-iterator row px-4">
	                    <c:if test="${mode eq 'Freeze'}">
	                        <alepo-core:div class="col-md-12 pb-2" dependson="startFreezeDate">
								<alepo-core:div class="row">
									<label><alepo-core:message key="FREEZEACCOUNTPOLICY_FROMDATE" dependson="startFreezeDate"/></label>&nbsp;&nbsp;
									<%if(subscriber.isPrepaid()){%>
										<alepo-core:input name="startFreezeDate" id="fromDate" readonly="readonly" class="datepicker"/>
									<%}else{%>
										<label id="fromDateField" ><%=currentDate %></label>
									<%}%>
									<%if(subscriber.isPrepaid()){%>
										<input type="hidden" name="<portlet:namespace/>startFreezeDate" id="fromDate_Field" readonly="readonly" class="datePicker"/>
									<%}else{%>
										<input type="hidden" name="<portlet:namespace/>startFreezeDate" id="fromDate_Field" readonly="readonly" value="<%=currentDate %> 00:00:00"/>
									<%}%>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-12 pb-2" dependson="endFreezeDate">
								<alepo-core:div class="row">
									<label><alepo-core:message key="FREEZEACCOUNTPOLICY_TODATE" dependson="endFreezeDate"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:input name="endFreezeDate1" id="toDate" readonly="readonly" class="datePicker"/>
									<input type="hidden" name="<portlet:namespace/>endFreezeDate" id="toDate_Field" readonly="readonly" class="datePicker form-control dateTime toDate hasDatepicker datetimepicker valid" />
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-12 pb-2 px-0" dependson="fixedFreezeFee">
								<alepo-core:div class="row px-3">
										<label><alepo-core:message key="FREEZEACCOUNTPOLICY_FIXEDFREEZEFEE" dependson="fixedFreezeFee"/></label>
									<alepo-core:div class="ml-8">
										<label id="fixedFreezeFee" for="fixedFreezeFee" >${currencySymbol} ${fixedFreezeFee}</label>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-12 pb-2 px-0" dependson="freezeFeePerBillingCycle">
								<alepo-core:div class="row px-3">
										<label class="pl-1"><alepo-core:message key="FREEZEACCOUNTPOLICY_FREEZEFEEPERBILLINGCYCLE" dependson="freezeFeePerBillingCycle"/></label>
									<alepo-core:div class="ml-6 pl-2">
										<label id="freezeFeePerBillingCycle" for="freezeFeePerBillingCycle" >${currencySymbol} ${freezeFeePerBillingCycle}</label>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-12 pb-2" dependson="operationComments">
								<alepo-core:div class="row">
									<label><alepo-core:message key="Comments" dependson="operationComments"/></label>
	                            </alepo-core:div>
								<alepo-core:div class="row">
	                                <textarea name="<portlet:namespace/>operationComments" id="operationComments" class="required" maxchars="750"></textarea>
	                            </alepo-core:div>
	                        </alepo-core:div>
						</c:if>
						
						<c:if test="${mode ne 'Freeze'}">
							<c:if test="${freezeRequestIndex eq null}">
								<alepo-core:div class="col-md-12 pb-2" dependson="unFreezeDuration">
									<alepo-core:div class="row">
										<label><alepo-core:message key="FREEZE_UPTO" dependson="unFreezeDuration"/></label>
									</alepo-core:div>
									<alepo-core:div class="row">
										<label id="freezeDuration"><%=freezeDuration%></label>
									</alepo-core:div>
								</alepo-core:div>
							</c:if>
	                        <alepo-core:div class="col-md-12 pb-2" dependson="unFreezeComments">
								<alepo-core:div class="row">
									<label><alepo-core:message key="Comments" dependson="unFreezeComments"/></label>
	                            </alepo-core:div>
								<alepo-core:div class="row">
	                                <textarea name="<portlet:namespace/>unFreezeComments" id="unFreezeComments" class="w-100 required" maxchars="750"></textarea>
	                            </alepo-core:div>
	                        </alepo-core:div>
						</c:if>
        </alepo-core:div>

        <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
        	<c:choose>
				<c:when test="${mode eq 'Freeze'}">
        			<alepo-core:submit id="freeze-button" class="freeze-button btn btn-primary" languageKey="FREEZE_BUTTON" dependson="freeze" onclick="return checkConfirmation()"/>
        		</c:when>
				<c:when test="${mode ne 'Freeze' && freezeRequestIndex eq null }">
        			<alepo-core:submit id="unfreeze-button" class="unfreeze-button btn btn-primary" languageKey="UNFREEZE_BUTTON" dependson="unfreeze" onclick="return checkConfirmation()"/>
        		</c:when>
				<c:otherwise>
        			<alepo-core:submit id="unfreeze-button" class="unfreeze-button btn btn-primary" languageKey="CANCEL_REQUEST" dependson="unfreeze" onclick="return checkConfirmation()"/>
        		</c:otherwise>
			</c:choose>
            <alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="Liferay.Popup.close(this);"/>
        </alepo-core:div>
    </form>
</alepo-core:div>