

<jsp:directive.include file="../init.jsp" />


<%
    String struts_path = "/ase/giftingpolicy_action";
    actionURL.setParameter("mvcPath", struts_path);
    actionURL.setParameter("ENTITY", CreditTransferPolicy.class.getName());
    
    String sd = ""; 
	String ed = "";
	String plansUsedIndex="";
	List<CreditTransferPolicy>  activeCreditTransferPoliciesList = CreditTransferPolicyLocalServiceUtil.getCreditTransferPolicy();
		for (CreditTransferPolicy rowObj : activeCreditTransferPoliciesList) {
		        plansUsedIndex=plansUsedIndex+","+rowObj.getAllowedPlanIndex();
	        }
	
	List<String>	plansUsedIndexList =	Arrays.asList(plansUsedIndex.split(","));

    CreditTransferPolicy creditTransferPolicy = null;
    List<BankTypes>	activeBanksList = BankTypesLocalServiceUtil.getActiveBanks();
	List<BankTypes>	walletBanksList = BankTypesLocalServiceUtil.findByBankTypesByCategory(1);
	List<Plan> activePlansList=	PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
    long recordId = GetterUtil.getLong(request.getParameter("recId"));
	String walletBankIndexStr="";
	int gifterPlanIndex = 0;
	int gifteePlanIndex = 0;
    if(recordId == 0L)
	{
		actionURL.setParameter("CMD", "addGiftingPolicy");
		actionURL.setParameter("generatePrimaryKey", "true");
		creditTransferPolicy = CreditTransferPolicyLocalServiceUtil.createCreditTransferPolicy(recordId);		
	}
	else
	{
	    actionURL.setParameter("CMD", "updateGiftingPolicy");
	    creditTransferPolicy = CreditTransferPolicyLocalServiceUtil.getCreditTransferPolicy(recordId);
	    
	    gifterPlanIndex = Integer.valueOf(creditTransferPolicy.getAllowedPlanIndex());
	    gifteePlanIndex = Integer.valueOf(creditTransferPolicy.getDestPlanIndex());
	    
			for(BankTypes bnkType:walletBanksList){
	            if(creditTransferPolicy.getAllowedTransfer().contains(String.valueOf(bnkType.getBankTypeIndex()))){
					walletBankIndexStr += ","+String.valueOf(bnkType.getBankTypeIndex());
				}
			}
	
	}
    request.setAttribute("recordId", recordId);
    request.setAttribute("creditTransferPolicy", creditTransferPolicy);
    request.setAttribute("activeBanksList",activeBanksList);
    request.setAttribute("planList", activePlansList);
    
    String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");
    
%>

<body> 	

<form id="alepo-giftingpolicy-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<input type="hidden" name="creditTransferPolicyIndex" value="${creditTransferPolicy.creditTransferPolicyIndex}"/>
	<fieldset>
		<legend><alepo-core:message key="GIFTING_POLICY" /></legend>
			<div class="taglib-search-iterator row px-4" style="width:900px">
					<div class="col-md-6 pb-2">
						<div class="row" valign="top">
						<legend style="padding-bottom: 5px"> </legend>
							<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="PolicyName">
									<alepo-core:div class="row">
								<label><alepo-core:message key="GIFT_CREDIT_POLICYNAME"  dependson="PolicyName"/></label>
							</alepo-core:div>
							<alepo-core:div class="row" style="padding-left:4px">
								<alepo-core:input type="text"  maxchars="240"  name="PolicyName" value="${creditTransferPolicy.policyName}" class=""> </alepo-core:input>
							</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-6 pb-2" dependson="allowedPlanIndex">
								<alepo-core:div class="row" width="25%">
									<label><alepo-core:message key="GIFTER_PLANNAME" dependson="allowedPlanIndex"/></label>
								</alepo-core:div>
								<alepo-core:div class="row" width="25%">	
									<alepo-core:select name="allowedPlanIndex">				
										<option value="0" <%=gifterPlanIndex==0?"selected":""%>>All</option>
										<%for (Plan rowObj : activePlansList) 
										{
										    String	planName = rowObj.getPlanName();
										    Long planIndex = rowObj.getPlanIndex();%>
											<option value="<%=planIndex.intValue()%>" <%=planIndex.intValue()==gifterPlanIndex?"selected":"" %>><%=planName%></option>
										<%}%>
									</alepo-core:select>
								</alepo-core:div>
							</alepo-core:div>
								
							<alepo-core:div class="col-md-6 pb-2" dependson="destPlanIndex">
								<alepo-core:div class="row" width="25%">
									<label><alepo-core:message key="GIFTEE_PLANNAME" dependson="destPlanIndex"/></label>
								</alepo-core:div>
								<alepo-core:div class="row" width="25%">
									<alepo-core:select name="destPlanIndex">
										<option value="0" <%=gifteePlanIndex==0?"selected":""%>>All</option>
										<%for (Plan rowObj : activePlansList) 
										{
										    String	planName = rowObj.getPlanName();
										    Long planIndex = rowObj.getPlanIndex();%>
										    <option value="<%=planIndex.intValue()%>" <%= planIndex.intValue()==gifteePlanIndex?"selected":""%>><%=planName%></option>
										<%}%>
									</alepo-core:select>
								</alepo-core:div>
							</alepo-core:div>
							
								<alepo-core:div class="col-md-6 pb-2" dependson="allowedTransfer">
										<alepo-core:div class="row">
											<label><alepo-core:message key="CREDITTRANSFERPOLICY_allowGiftOf" dependson="allowedTransfer"/></label>
										</alepo-core:div>
										<alepo-core:div class="row" style="padding-left:4px">
											<c:choose>
												<c:when test="${recordId == 0}">
													<alepo-core:select name="allowedTransfer"  multiple="multiple" >
															<option value="0"><%=pcrfDataBank%></option>
														<c:forEach items="${activeBanksList}" var="bankTypes">
															<option value="${bankTypes.bankTypeIndex}">${bankTypes.bankName}</option>
														</c:forEach>
													</alepo-core:select>
												</c:when>
												<c:otherwise>
													<alepo-core:select name="allowedTransfer"  multiple="multiple" >
													<%	String allowedTransfer = creditTransferPolicy.getAllowedTransfer();
													List banksList = null;
													if(allowedTransfer != null){
														banksList = Arrays.asList(allowedTransfer.split(","));
													}
														for (BankTypes rowObj : activeBanksList) {
															
															String name = rowObj.getBankName();
															Long index = rowObj.getBankTypeIndex();
													%>
															<%if(recordId != 0L){ %>
																<option value="<%=index.intValue()%>" <%if(banksList.contains(index+"")){%> selected="selected" <%} %> ><%=name%></option>
															<%}else{%>
																<option value="<%=index.intValue()%>"><%=name%></option>
															<%}} %>
															<%if(banksList.contains("0")){%>
																	<option value="0" selected="selected"><%=pcrfDataBank%></option>
															<%}else{ %>
																<option value="0"><%=pcrfDataBank %></option>
															<%} %>
													</alepo-core:select>		
												</c:otherwise>
											</c:choose>
										</alepo-core:div>
									</alepo-core:div>

														
								</div>
							</div>
				<div class="row" valign="top">
				<legend style="padding-bottom: 5px"> </legend>
								<div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="description">
							<alepo-core:div class="row">
								<label><alepo-core:message key="PRODUCTS_DESCRIPTION" dependson="description"/></label>
							</alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:textarea name="description" id="description" maxchars="720"	class="">${creditTransferPolicy.description}</alepo-core:textarea>
							</alepo-core:div>
						</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2" dependson="startDate">
									<%	if(creditTransferPolicy.getStartDate() != null) {
						sd = AjaxHelper.formatDate(creditTransferPolicy.getStartDate());
					}
					if(creditTransferPolicy.getEndDate() != null) {
						ed = AjaxHelper.formatDate(creditTransferPolicy.getEndDate());
					}	%>
										<alepo-core:div class="row" style="text-align:left;">
											<label><alepo-core:message key="GIFTCREDIT_START_DATE" dependson="startDate"/></label>
										</alepo-core:div>
										<alepo-core:div class="row">
											<alepo-core:input type="text" name="startDate" readonly="readonly"  id="startDate"  class="dateTime" value="<%=sd%>"></alepo-core:input> 
										</alepo-core:div>
										</alepo-core:div>
											<alepo-core:div class="col-md-6 pb-2" dependson="endDate">
										<alepo-core:div class="row" style="text-align:left;">
											<label><alepo-core:message key="GIFTCREDIT_END_DATE" dependson="endDate"/></label>
										</alepo-core:div>
										<alepo-core:div class="row">
											<alepo-core:input type="text" name="endDate"  readonly="readonly" id="endDate"  class="dateTime notPastDate" value="<%=ed%>"></alepo-core:input> 
										</alepo-core:div>
								</alepo-core:div>	
									<alepo-core:div class="col-md-6 pb-2" dependson="chargeAmount">
										<alepo-core:div class="row">
											<alepo-core:span class="chargeAmount">												
												<label><alepo-core:message key="CREDITTRANSFERPOLICY_chargeAmount" dependson="chargeAmount"/></label>
											</alepo-core:span>
										</alepo-core:div>
										<alepo-core:div class="row">
											<alepo-core:input type="text" name="chargeAmount" class="number" value="${creditTransferPolicy.chargeAmount}" style="width: 20%;"></alepo-core:input>
											<alepo-core:select name="chargeAmountType" style="width: 25%;" >
													<option value="0" > Flat </option>
													<option value="1" <%if(recordId != 0L && creditTransferPolicy!=null && creditTransferPolicy.getChargeAmountType()==1){%> selected="selected" <%} %>> Percentage </option>						
												</alepo-core:select>
									  </alepo-core:div>
									</alepo-core:div>
									<alepo-core:div class="col-md-6 pb-2" dependson="dataCommission">
										<alepo-core:div class="row">
											<alepo-core:span class="dataCommission">												
												<label><alepo-core:message key="CREDITTRANSFERPOLICY_DATACOMMISSION" dependson="dataCommission"/></label>
											</alepo-core:span>
										</alepo-core:div>
										<alepo-core:div class="row">
											<alepo-core:input type="text" name="dataCommission" class="number" value="${creditTransferPolicy.dataCommission}" style="width: 20%;"></alepo-core:input>
											
												<alepo-core:select name="dataCommissionType" style="width: 25%;">
													<option value="0" > Flat </option>
													<option value="1" <%if(recordId != 0L &&  creditTransferPolicy!=null && creditTransferPolicy.getDataCommissionType()==1){%> selected="selected" <%} %>> Percentage </option>						
												</alepo-core:select>
												
												<alepo-core:select name="dataCommissionUnit" style="width: 25%;" >
													<option value="MB" > MB </option>
												</alepo-core:select>
										</alepo-core:div>
									</alepo-core:div >											
								</div>
							</div>
							
						</div>
			</div>	
			<br/>
			<hr/>
			<br/>	
				<div class="actions">
					<%if(recordId == 0L){%>
						<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validateCreditTransfer();" dependson="save"/>
						<input id="reset-button" type="button" onclick="resetForm('alepo-giftingpolicy-fm');setDefaultValues()" value="<liferay-ui:message key="RESET" />">
					<%}else{%>
						<alepo-core:submit id="update-button" class="" languageKey="UPDATE" onclick="return validateCreditTransfer();" dependson="update"/>
					<%}%>
					<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="oTableCreditTransferPolicy_cancelPage()"> 
				</div>
	</fieldset>
</form>
</body>
<script type="text/javascript">
	function validateCreditTransfer()
	{
		var walletBankIndexStr = '<%=walletBankIndexStr%>';
		var allowedTransferFor = $("#allowedTransfer").val();
        var arr = walletBankIndexStr.split(",");
		for(var i=1;i<arr.length;i++)
		{
			if(!allowedTransferFor.includes(arr[i]))
			{
				alert("Limits associated with the wallet bank(s) will be deleted");
				break;
			}
		}
		return true;
	}

	jQuery(document).ready(function() {
		
		var recordId = "${recordId}";
		
		if (recordId != 0) {
			makeAjaxSubmit('alepo-giftingpolicy-fm', false, true);
		} else {
			makeAjaxSubmit('alepo-giftingpolicy-fm', true, true);
			
			
		}		
			
	});
	
	function onSuccessExecute(data) {
		oTableCreditTransferPolicy.draw(true);
		setDefaultValues();
	}
</script>