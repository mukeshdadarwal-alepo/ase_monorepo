



<%@ include file="../init.jsp" %>










<%
	DecimalFormat decimalFormat = new DecimalFormat("0.00");
	int SETUP_FEE_CHARGE_TYPE = 11;
	final Log logger = LogFactoryUtil.getLog("changeproductendofperiod_form.jsp");

	String affIndex = null;
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { 
		affIndex = String.valueOf(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
	} 

	String userIndex=request.getParameter("userIndex").toString();
	Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
	SubscriberDetail objUserDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIndex));
	String productIndex = String.valueOf(subscriber.getProductIndex());
	actionURL.setParameter("mvcPath", "/ase/changeproductendofperiod_action");
	actionURL.setParameter("CMD", "switchProductEOP");
	actionURL.setParameter("subscriberIndex", userIndex);	
		
	Map<String, Object> responseMap = new HashMap<String, Object>();
	Map<String, String>[] rowMap = null;
	DelegateContext context = new DelegateContext();
	context.setOperationCode("getProductsListForSwitch");
	context.setValue("origAccountIndex",subscriber.getProductIndex()+"");
	context.setValue("switchType","eop" );
	context.setValue("isAdmin","1" );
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
	var planMap = {};
	var selectedProductType;
	jQuery(document).ready(function() {
		selectedProductType=$('#productIndex').val();
		 $("#productIndex").change(function()
			       {
		 				var productName=$(this).val();
		 				if(productName != "")
		 				{
		 					$('.productDescription').html(planMap[productName]);
						}							
			       });
		makeAjaxSubmit('changeproduct-eop-fm', false, true);
	});
	function onSuccessExecute(data){
		$('.update-button').css('display','none');
		$('#reload-account-summary').click();
	}
	
</script>
<alepo-core:div class="container">
<form id="changeproduct-eop-fm" name="<portlet:namespace/>fm"  action="<%= actionURL %>" method="POST">
	<alepo-core:div class="taglib-search-iterator" >
		<%
			    long planIndex = subscriber.getProductIndex();
			    long SubscriberIndex = subscriber.getSubscriberIndex();
			    String planName = PlanLocalServiceUtil.getPlanName(planIndex);
				double balanceSetupFee = 0d;
			    List<ServicesTransactions> servicesTransactions = ServicesTransactionsLocalServiceUtil
			            .getActiveServiceTransactionsOfSubscriber(SubscriberIndex, planIndex);
			    for (ServicesTransactions servicesTransaction : servicesTransactions)
			    {
			        long ServiceOptionIndex = servicesTransaction.getServiceOptionIndex();
			        List<InstalmentCharge> instalmentCharge = InstalmentChargeLocalServiceUtil.getBalanceSetupFee(SubscriberIndex, planIndex,
			                ServiceOptionIndex, SETUP_FEE_CHARGE_TYPE);
			        balanceSetupFee = 0d;
			        for (InstalmentCharge BalanceSetupFee : instalmentCharge)
			        {
			            if (BalanceSetupFee.getBilled() == 0)
			            {
			                balanceSetupFee = balanceSetupFee + BalanceSetupFee.getCharge();
			            }
			        }
			        ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
			        if (balanceSetupFee > 0d)
			        {	
			%>
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2">Balance setup fee $<alepo-core:span currencyFormat="true" ><%=balanceSetupFee%></alepo-core:span> will be charged for <%=ServiceOptions.getServiceOptionName()%> of <%=planName%> on switching to a new plan
			</alepo-core:div>
			</alepo-core:div>
			<%
			    	}
			    }
			%>
		<alepo-core:div class="row px-4">
	 			<alepo-core:div class="col-md-6 pb-2"><label><liferay-ui:message key="NEXT_PERIOD"/><input type="hidden" name="listType" value="eop"/></label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2"><b>(<%=subscriber.getExpiryDate()!=null?(DateUtil.getDate(subscriber.getExpiryDate(),AjaxHelper.getAlepoDateFormat(),Locale.getDefault())):" " %>) Operation for user : <%=subscriber.getSubscriberId() %> </b></alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-6 pb-2"><label><liferay-ui:message key="OPERATION"/> </label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2">
					<span><liferay-ui:message key="CHANGE_PLAN"/><input type="hidden" name="<portlet:namespace/>onExpireAction" value="1"/></span>
				</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="row px-4">
			 	<alepo-core:div class="col-md-6 pb-2"><label><liferay-ui:message key="NEXT_PRODUCT_TYPE"/><font color="red">*</font></label></alepo-core:div>
				<alepo-core:div class="col-md-6 pb-2"><select id="productIndex" class="required sort"  name="<portlet:namespace/>productIndex"> 
				<option value=""></option>
				<%
				for (int index = 0; (rowMap!=null && index < rowMap.length); index++)
				{
				    Map<String, String> objMap = rowMap[index];
				  %>  
				    <script>
					planMap["<%=objMap.get("planIndex")%>"] ="<%=objMap.get("description") %>";
					</script>
				<%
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
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2"><label><liferay-ui:message key="DESCRIPTION"/></label> 
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2"><b><liferay-ui:message key="DESCRIPTION"/></b> <br /> 
				<textarea  class="productDescription" readonly="readonly" maxchars="750" cols="50" rows="5"></textarea>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2">
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-6 pb-2"><label><liferay-ui:message key="Comments"/></label> 
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2">
				 <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>

	
	 <alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
		<alepo-core:submit class="update-button" languageKey="UPDATE" />
		<alepo-core:button class="cancel-button" languageKey="CANCEL" onclick="Liferay.Popup.close(this);"/>
	</alepo-core:div>
</form>
</alepo-core:div>