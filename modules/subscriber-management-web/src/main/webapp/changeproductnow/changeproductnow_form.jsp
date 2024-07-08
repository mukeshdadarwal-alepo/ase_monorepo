<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.billing.service.InstalmentChargeLocalServiceUtil"%>
<%
	int SETUP_FEE_CHARGE_TYPE = 11;
	final Log logger = LogFactoryUtil.getLog("changeproductNOW_form.jsp");
	String subscriberIndex=(String)request.getParameter("subscriberIndex");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(subscriberIndex));
	SubscriberDetail objUserDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(subscriberIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	actionURL.setParameter("CMD", "SwitchProduct");
	actionURL.setParameter("switchType", "now");
	actionURL.setParameter("subscriberIndex", subscriberIndex);
	
	PortletURL renderServices=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderServices.setParameter("CMD","servicelist");
	renderServices.setParameter("mvcPath", "/addcustomerwizard/servicelist.jsp");
	renderServices.setParameter("subscriberId",subscriber.getSubscriberId());
	renderServices.setParameter("fromChangeProduct","true");
	renderServices.setWindowState(LiferayWindowState.POP_UP);

	Map<String, Object> responseMap = new HashMap<String, Object>();
	Map<String, String>[] rowMap = null;
	DelegateContext context = new DelegateContext();
	context.setOperationCode("getProductsListForSwitch");
	context.setValue("origAccountIndex",subscriber.getProductIndex()+"");
	context.setValue("switchType","now" );
	context.setValue("isAdmin","1" );
	String affIndex = null;
	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { 
	    affIndex = String.valueOf(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
	    context.setValue("affiliateIndex",affIndex+",0" );
	} 
	DelegateResponse delegateResponse = DelegateHandler.getInstance()
			.process(context);
	if (delegateResponse.getStatusCode() == 0) {
		if (delegateResponse.getKeyparamMap().size() != 0) {
			responseMap = delegateResponse.getKeyparamMap();
			if (responseMap.containsKey("rowMap")) {
				rowMap = (Map<String, String>[]) responseMap.get("rowMap");
				
			}
		}
	}
	 
	
%>
		

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('change-productnow-form', false, true);
		$('.cancel-button').click(function(){
			Liferay.Popup.close(this);
		})
	});
	
	jQuery.validator.addMethod("commonValidationMethod", function(value, element, params){
        var items = document.getElementsByClassName(params.waiverClass);
        for (var i = 0; i < items.length; i++) 
        {
            var waiverAmount = parseFloat($(items[i]).val());
            var eleId = $(element).attr("id");
            var itemId = $(items[i]).attr("id");
            if (eleId === itemId)
            {
                var actualItems = document.getElementsByClassName(params.actualClass);
                if (waiverAmount !== "NaN")
                {
                    var actualAmount = parseFloat($(actualItems[i]).val());
                    if (waiverAmount > actualAmount)
                    { 
                    	flag = false;
                    	params.errorMessage = "Waiver amount cannot exceed the actual fee amount.";
                    }
                    else
                    {
                    	flag = true;
                        params.errorMessage = "";
                    }
                }
            }
        }
		return flag;
	}, function(params, element){
        return params.errorMessage;
	});
	
	jQuery.validator.addClassRules("waiverDepositAmount", {
        commonValidationMethod: {
            waiverClass: "waiverDepositAmount",
            actualClass: "actualDepositAmount"
        }
    });
	
	jQuery.validator.addClassRules("SetupFeeWaiverAmount", {
        commonValidationMethod: {
            waiverClass: "SetupFeeWaiverAmount",
            actualClass: "actualSetupAmount" 
        }
    });
	
});

	
	function onSuccessExecute(data){
		$('.update-button').css('display','none');
		$('#reload-account-summary').click();
	}
	
	function finalizeconfirmation()
	{
		if(chkDestProductSelected())
		{
			var expDate = $("#expiryDateToDisplay").val();
			var conf='';
			if(expDate!="")
			{ 
				conf = confirm("Your current plan validity is upto "+expDate+". Please confirm if you still want to change the plan.");
				return conf;
			}
			else
			{
				return true;
			}
			/*}*/
		}	
		return false;
	}
</script>
 

<div class="container-fluid">
<form id="change-productnow-form" name="<portlet:namespace/>fm" action="<%=actionURL%>"	method="POST">
<%
long planIndex = subscriber.getProductIndex();
long userIndex = Long.parseLong(subscriberIndex);
String planName = PlanLocalServiceUtil.getPlanName(planIndex);
double balanceSetupFee = 0d;
List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil.getActiveServiceTransactionsOfSubscriber(userIndex,
		planIndex);
Map<ServicesTransactions,ServiceOptions> compulsoryServiceOptionmap=new HashMap<ServicesTransactions,ServiceOptions>();
for (ServicesTransactions servicesTransaction : servicesTransactions)
{
	balanceSetupFee = 0d;
	long ServiceOptionIndex = servicesTransaction.getServiceOptionIndex();
	List<InstalmentCharge> instalmentCharge = InstalmentChargeLocalServiceUtil.getBalanceSetupFee(userIndex, planIndex,
			ServiceOptionIndex, SETUP_FEE_CHARGE_TYPE);
	for (InstalmentCharge BalanceSetupFee : instalmentCharge)
	{
		if (BalanceSetupFee.getBilled() == 0)
		{
			balanceSetupFee = balanceSetupFee + BalanceSetupFee.getCharge();
		}
	}
	ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
	if(ServiceOptions.getPurchaseOption()==0){
		compulsoryServiceOptionmap.put(servicesTransaction, ServiceOptions);
		
	}
	if(balanceSetupFee > 0d)
	{
		%>
		<div class="col-md-6 pb-2 setupFee_divColor">
			<div class="row">Balance setup fee $<alepo-core:span currencyFormat="true" ><%=balanceSetupFee%></alepo-core:span> will be charged for <%=ServiceOptions.getServiceOptionName()%> of <%=planName%> on switching to a new plan
			</div>
		</div>
		<%
	}
}
session.setAttribute("compulsoryServiceOptionmap", compulsoryServiceOptionmap);
%>

	<alepo-core:div class="taglib-search-iterator row px-4">
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
				<label><liferay-ui:message key="USER_ID" /></label>
				<alepo-core:div class="ml-10">
				     <%=subscriber.getSubscriberId()%>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row">
				<input type="hidden" name="subscriberIndex" value="<%=subscriberIndex %>"/>
				<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
			</alepo-core:div>
		</alepo-core:div>
		
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
				<label><liferay-ui:message key="CHANGE_PRODUCT" /><font color="red">*</font></label>
			</alepo-core:div>
			<alepo-core:div class="row">
				<select name="<portlet:namespace/>productIndex"  class="alepo-customtag-element" id="productIndex"  class="required sort" >
					<option value=""> --- Select --- </option>
						<%
						for (int index = 0; (rowMap!=null && index < rowMap.length); index++)
						{
						    Map<String, String> objMap = rowMap[index];
						    
						  //logger.info("plan== " + objMap.toString() + "-----------------" + objMap.get("planName"));
						    if(affIndex != null && (affIndex.equals(objMap.get("affiliateIndex")) || objMap.get("affiliateIndex").equals("0"))){
						    	//logger.info("plan== " + objMap.get("planName") + " available for affilaite");
							    if(subscriber.getProductName().equalsIgnoreCase(objMap.get("planName"))){
							        continue;
							    }
						%>			
							<option value="<%=objMap.get("planIndex")%>"  <%= (objUserDetails.getNewPlanIndex()!=0 && (objUserDetails.getNewPlanIndex()== Integer.parseInt(objMap.get("planIndex")))) ?"selected":""  %> ><%=objMap.get("planName")%></option>
						<%
						}else if(affIndex == null){	
								//logger.info("in else block");
							    if(subscriber.getProductName().equalsIgnoreCase(objMap.get("planName"))){
							        continue;
							    }
						%>
							<option value="<%=objMap.get("planIndex")%>"  <%= (objUserDetails.getNewPlanIndex()!=0 && (objUserDetails.getNewPlanIndex()== Integer.parseInt(objMap.get("planIndex")))) ?"selected":""  %> ><%=objMap.get("planName")%></option>
						<%}}%>
					</select>
				</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
				<div id="ServiceViewer"><label><liferay-ui:message key="PLAN_SELECT"/></label> </div>
			</alepo-core:div>	
		</alepo-core:div>		
	
		<alepo-core:div class="col-md-12 pb-2">
			<alepo-core:div class="row">
				<label> <liferay-ui:message	key="Comments" /> <font color="red">*</font></label> 
			</alepo-core:div>	
			<alepo-core:div class="row">
				<textarea id="operationComment"	name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
			</alepo-core:div>	
		</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">						
	<button type="submit" class="update-button" onclick="return finalizeconfirmation();"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="UPDATE"/>
	</button>
	<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
	</button>
	</alepo-core:div>
</form>
</div>
	<div id="loadingdivcontent" style="display:none;">
		<div class="loadingdiv" style="text-align:center">
			<img src="<%=ctxPath%>/images/loading.gif" />
		</div>
	</div>

<script type="text/javascript">
	var previousrequest;
 	$(document).ready(function()
    {
		$("select").change(function()
       	{
			var productName=$("#productIndex option:selected").text();
			if($("#productIndex option:selected").val() !=0)
 			{
				$.blockUI({ message: "<h2><img src='/o/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>" });
				$("#avptreepane").html($("#loadingdivcontent").html());
															
				//call ajax to populate services...
				if(previousrequest != null)
					previousrequest.abort();
				var previousrequest=$.get('<%=renderServices%>&productName='+encodeURIComponent(productName)+''+'&purchaseMode=1',function(data){	
					$("#ServiceViewer").html(data);				
					$.unblockUI();	
				});
			}
			else
			{
				$("#ServiceViewer").html("");				
			}
       });
     });
</script>
<style type="text/css">	
	#ServiceViewer table th,#ServiceViewer table td{
		padding:4px;	
	}
	#ServiceViewer table tr.header{
		font-weight:bold;
		border:#999 1px solid; 
	}
	#ServiceViewer table tr.header td,#ServiceViewer table tr.header th{
		padding:6px;
	}
	
	#ServiceViewer table{
		border:#999 1px solid;
	}
	#main-content{
		position:unset !important;
	}
	.search-button{
		background-color:transparent !important;
	}
	.aleposewrapper .crudform textarea, .aleposewrapper .crudform input[type="text"], .aleposewrapper .crudform input[type="password"], .aleposewrapper .crudform select, .notificationwrapper .crudform textarea, .notificationwrapper .crudform input[type="text"], .notificationwrapper .crudform input[type="password"], .notificationwrapper .crudform select {
    width: 100% !important;
}
</style>
