<%@ include file="../init.jsp"%>
<%@page import="com.alepo.delegate.handler.DelegateHandler"%>
<%@page import="com.alepo.delegate.handler.DelegateResponse"%>
<%@page import="com.alepo.delegate.handler.DelegateContext"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.product.ase.model.Subscriber"%>
<%@page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.product.ase.model.SubscriberDetail"%>
<%@page import="com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%@page import="com.alepo.product.ase.model.InstalmentCharge"%>
<%@page import="com.alepo.product.ase.service.InstalmentChargeLocalServiceUtil"%>
<%@page import="java.text.DecimalFormat"%>
<%
	DecimalFormat decimalFormat = new DecimalFormat("0.00");
	int SETUP_FEE_CHARGE_TYPE = 11;
	final Log logger = LogFactoryUtil.getLog("changeproductNOW_form.jsp");
	String subscriberIndex=(String)request.getParameter("subscriberIndex");
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(subscriberIndex));
	SubscriberDetail objUserDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(subscriberIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	actionURL.setParameter("struts_action", "/ase/changeproductnow_action");
	actionURL.setParameter("CMD", "SwitchProduct");
	actionURL.setParameter("switchType", "now");
	actionURL.setParameter("subscriberIndex", subscriberIndex);
	
	PortletURL renderServices=renderResponse.createRenderURL();
	renderServices.setParameter("CMD","servicelist");
	renderServices.setParameter("struts_action","/ase/customerdetails_action");
	renderServices.setParameter("subscriberId",subscriber.getSubscriberId());
	renderServices.setParameter("fromChangeProduct","true");
	renderServices.setWindowState(LiferayWindowState.EXCLUSIVE);

	Map<String, Object> responseMap = new HashMap<String, Object>();
	Map<String, String>[] rowMap = null;
	DelegateContext context = new DelegateContext();
	context.setOperationCode("getProductsListForSwitch");
	context.setValue("origAccountIndex",subscriber.getProductIndex()+"");
	context.setValue("switchType","now" );
	context.setValue("isAdmin","1" );
	String affIndex = null;
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { 
	    affIndex = String.valueOf(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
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
		
<style>
.setupFee_divColor
{
	background-color: #eee;
	text-align: center;
}	
</style>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('change-productnow-form', false, true);
		$('.cancel-button').click(function(){
			Liferay.Popup.close(this);
		})
		
		var flag=true;
    	jQuery.validator.addMethod("waiverDepositAmount", function(value,element){
    		var items = document.getElementsByClassName("waiverDepositAmount");
    		for (var i=0; i<items.length; i++) 
    		{
    			var waiverAmount = parseFloat($(items[i]).val());
    			var eleId = $(element).attr("id");
    			var itemId = $(items[i]).attr("id");
    			if(eleId === itemId)
    			{
    				var actualDepositeItems = document.getElementsByClassName("actualDepositAmount");
    				if(waiverAmount !== "NaN")
    				{
    					var depositAmount = parseFloat($(actualDepositeItems[i]).val());
    					if(waiverAmount > depositAmount) 
    						flag=false;
    					else 
    						flag=true;
    				}
    			}
    		}
    		return flag;
    	}, "Amount cannot exceed the actual deposit fee.");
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

<form id="change-productnow-form" name="<portlet:namespace/>fm" action="<%=actionURL%>"	method="POST" >
<fieldset>
	
		<table class="taglib-search-iterator" width="90%">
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
						<tr class="setupFee_divColor">
							<td colspan="2">Balance setup fee $<alepo-core:span currencyFormat="true" ><%=balanceSetupFee%></alepo-core:span> will be charged for <%=ServiceOptions.getServiceOptionName()%> of <%=planName%> on switching to a new plan
							</td>
						</tr>
						<%
			        }
			    }
			    session.setAttribute("compulsoryServiceOptionmap", compulsoryServiceOptionmap);
			%>
			<tr>
				<td>
					<label><liferay-ui:message key="USER_ID" /></label>
				</td>
				<td>
					<b><%=subscriber.getSubscriberId()%></b>
				</td>
				<td colspan="3">
					<input type="hidden" name="subscriberIndex" value="<%=subscriberIndex %>"/>
					<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
				</td>
			</tr>
			<tr>
				<td>
					<label><liferay-ui:message key="CHANGE_PRODUCT" /><font color="red">*</font></label>
				</td>
				<td>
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
					</td>
			</tr>
			<tr>
				<td colspan="2"> <div id="ServiceViewer"></div></td>
			</tr>			
			
			<tr>	
				<td><label> <liferay-ui:message	key="Comments" /> <font color="red">*</font></label> </td>
				<td><textarea id="operationComment"
						name="<portlet:namespace/>operationComment" maxchars="750"
						cols="50" rows="5" class="required"></textarea> </td>
			</tr>
		</table>
			<div class="actions">				
				<hr>		
					<input class="update-button" type="submit" value="<liferay-ui:message key="UPDATE" />" onclick=" return finalizeconfirmation();">
					<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this);"/>
			</div>
	</fieldset>
	</form>
	<div id="loadingdivcontent" style="display:none;">
		<div class="loadingdiv" style="text-align:center">
			<img src="<%=ctxPath%>/html/images/loading.gif" />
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
				$.blockUI({ message: "<h2><img src='/wintersky-theme/images/ajax/loader-small.gif' /> Loading data, Please wait...</h2>" });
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
		background:#eee;
		border:#999 1px solid; 
	}
	#ServiceViewer table tr.header td,#ServiceViewer table tr.header th{
		padding:6px;
	}
	
	#ServiceViewer table{
		border:#999 1px solid;
	}
</style>