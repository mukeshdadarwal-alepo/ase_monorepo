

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
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencySymbol = constantsMap.get("CurrencySymbol");
    
%>
<alepo-core:div class="card">
<form id="alepo-giftingpolicy-fm" name="<portlet:namespace/>fm"
	action="<%=actionURL%>" method="POST">
	<input type="hidden" name="creditTransferPolicyIndex" value="${creditTransferPolicy.creditTransferPolicyIndex}"/>
        <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="GIFTING_POLICY"/></h4>
			<alepo-core:div class="alepo-card-body border-bottom card-border-color">
					<alepo-core:div class="taglib-search-iterator row px-4">
							<alepo-core:div class="col-md-6 pb-2" dependson="PolicyName">
								<alepo-core:div class="row">
									<label><alepo-core:message key="GIFT_CREDIT_POLICYNAME"  dependson="PolicyName"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
										<alepo-core:input type="text"  maxchars="240"  name="PolicyName" value="${creditTransferPolicy.policyName}" class=""> </alepo-core:input>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-6 pb-2" dependson="description">
								<alepo-core:div class="row">
									<label><alepo-core:message key="PRODUCTS_DESCRIPTION" dependson="description"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:textarea name="description" id="description" maxchars="720"	class="">${creditTransferPolicy.description}</alepo-core:textarea>
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-6 pb-2" dependson="allowedPlanIndex">
								<alepo-core:div class="row">
									<label><alepo-core:message key="GIFTER_PLANNAME" dependson="allowedPlanIndex"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">	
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
							
							<alepo-core:div class="col-md-6 pb-2" dependson="startDate">
									<%	if(creditTransferPolicy.getStartDate() != null) {
											sd = AjaxHelper.formatDate(creditTransferPolicy.getStartDate());
									}
									if(creditTransferPolicy.getEndDate() != null) {
										ed = AjaxHelper.formatDate(creditTransferPolicy.getEndDate());
									}	%>
								<alepo-core:div class="row">
									<label><alepo-core:message key="GIFTCREDIT_START_DATE" dependson="startDate"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:input type="text" name="startDate" readonly="readonly"  id="startDate"  class="dateTime" value="<%=sd%>"></alepo-core:input> 
								</alepo-core:div>
							</alepo-core:div>
								
							<alepo-core:div class="col-md-6 pb-2" dependson="destPlanIndex">
								<alepo-core:div class="row">
									<label><alepo-core:message key="GIFTEE_PLANNAME" dependson="destPlanIndex"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:select name="destPlanIndex" >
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
							
							<alepo-core:div class="col-md-6 pb-2" dependson="endDate">
								<alepo-core:div class="row" >
									<label><alepo-core:message key="GIFTCREDIT_END_DATE" dependson="endDate"/></label>
								</alepo-core:div>
								<alepo-core:div class="row">
									<alepo-core:input type="text" name="endDate"  readonly="readonly" id="endDate"  class="dateTime notPastDate" value="<%=ed%>"></alepo-core:input> 
								</alepo-core:div>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-6 pb-2" dependson="allowedTransfer">
								<alepo-core:div class="row">
									<label><alepo-core:message key="CREDITTRANSFERPOLICY_allowGiftOf" dependson="allowedTransfer"/></label>
								</alepo-core:div>
								<alepo-core:div class="row" >
											<c:choose>
												<c:when test="${recordId == 0}">
													<alepo-core:select name="allowedTransfer"  multiple="multiple" class="mulsel-ht-100">
															<option value="0"><%=pcrfDataBank%></option>
														<c:forEach items="${activeBanksList}" var="bankTypes">
															<option value="${bankTypes.bankTypeIndex}">${bankTypes.bankName}</option>
														</c:forEach>
													</alepo-core:select>
												</c:when>
												<c:otherwise>
													<alepo-core:select name="allowedTransfer"  multiple="multiple" class="mulsel-ht-70">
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
							<alepo-core:div class="col-md-6 pb-2">
								<alepo-core:div class="row px-0">
									<alepo-core:div class="col-md-12" dependson="chargeAmount">
										<alepo-core:div class="row">
											<alepo-core:span class="chargeAmount">
												<label><alepo-core:message key="CREDITTRANSFERPOLICY_chargeAmount" dependson="chargeAmount"/></label>
											</alepo-core:span>
										</alepo-core:div>
										<alepo-core:div class="row pl-0 pr-3">
											 <alepo-core:div class="form-group search-field-group input-group my-0 pb-2">
                                                <div class="input-group-prepend py-0">
												  <select id="chargeAmountType" name="chargeAmountType" class="search-condition-select form-control my-0 ml-0">
														<option value="0" > Flat </option>
														<option value="1" <%if(recordId != 0L && creditTransferPolicy!=null && creditTransferPolicy.getChargeAmountType()==1){%> selected="selected" <%} %>> Percentage </option>
												  <select>
												  <label id="expireValue-error" class="error mt-0" for="expireValue"></label>
												</div>
												 <alepo-core:input id="expireValue" type="text" name="chargeAmount" class="form-control number notZero prepend-left prepend-right" value="${creditTransferPolicy.chargeAmount}" ></alepo-core:input>
												 <div class="input-group-append">
													 <span class="input-group-text input-group-right my-0 mr-4" name="chargeAmountUnit"><%=currencySymbol%></span>
													 <input type="hidden" value="<%=currencySymbol%>" name="chargeAmountUnit"/>
												 </div>
											 </alepo-core:div>
										</alepo-core:div>
									</alepo-core:div>
							    </alepo-core:div>
								<alepo-core:div class="row px-0">	
									<alepo-core:div class="col-md-12 pb-2" dependson="dataCommission">
										<alepo-core:div class="row px-0">
											<alepo-core:span class="dataCommission">												
												<label><alepo-core:message key="CREDITTRANSFERPOLICY_DATACOMMISSION" dependson="dataCommission"/></label>
											</alepo-core:span>
										</alepo-core:div>
										<alepo-core:div class="row pl-0 pr-3">
										  <alepo-core:div class="form-group search-field-group input-group">
                                            <div class="input-group-prepend">
                                               <select id="dataCommissionType" name="dataCommissionType" class="search-condition-select form-control my-0 ml-0">
                                                   <option value="0">Flat</option>
                                                   <option value="1" <%if(recordId != 0L && creditTransferPolicy!=null && creditTransferPolicy.getDataCommissionType()==1){%> selected="selected" <%} %>>Percentage</option>
                                               </select>
                                                   <label id="expireValueDataComission-error" class="error mt-0" for="expireValueDataComission"></label>
                                            </div>
                                                <alepo-core:input id="expireValueDataComission" type="text" name="dataCommission" class="form-control number dataCommissionPercentage prepend-left prepend-right" value="${creditTransferPolicy.dataCommission}"></alepo-core:input>
                                                   <div class="input-group-append">
                                                      <span class="input-group-text input-group-right my-0 mr-4" name="dataCommissionUnit">MB</span>
                                                      <input type="hidden" value="MB" name="dataCommissionUnit"/>
                                                   </div>
                                          </alepo-core:div>
									    </alepo-core:div >
									</alepo-core:div >
								</alepo-core:div>										
							</alepo-core:div>
					</alepo-core:div>			
				</alepo-core:div>
					
				<div class="actions alepo-card-footer mx-2">
					<%if(recordId == 0L){%>
						<alepo-core:submit id="save-button" languageKey="SAVE" onclick="return validateCreditTransfer();" dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
						<button type="button" id="reset-button" onclick="resetForm('alepo-giftingpolicy-fm');setDefaultValues()">
                          <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
                        </button>
					<%}else{%>
						<alepo-core:submit id="update-button" class="" languageKey="UPDATE" onclick="return validateCreditTransfer();" dependson="update" iconClass="fa-solid fa-floppy-disk btn-icon" />
					<%}%>
					<button type="button" class="cancel-button" onclick="closeForm('<%=renderURL.toString()%>')">
                      <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
                    </button>
				</div>
</form>
</alepo-core:div>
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
		var currencySymbol = '<%=currencySymbol%>';

		// Function to handle unit changes for both fields
		function setupUnitChange(selectId, unitSpanName, defaultFlatUnit) {
			$("#" + selectId).on("change", function() {
				var selectedType = $(this).val();
				var unitSpan = $("span[name='" + unitSpanName + "']");
				var hiddenUnitInput = $("input[name='" + unitSpanName + "']");

				if (selectedType === "1") { // Percentage selected
					unitSpan.text("%");
					hiddenUnitInput.val("%");
				} else { // Flat selected
					unitSpan.text(defaultFlatUnit);
					hiddenUnitInput.val(defaultFlatUnit);
				}
			});

			// Trigger initial state
			$("#" + selectId).trigger("change");
		}

		// Setup Transfer Fee unit change with dynamic currency symbol
		setupUnitChange("chargeAmountType", "chargeAmountUnit", currencySymbol);

		// Setup Data Commission unit change
		setupUnitChange("dataCommissionType", "dataCommissionUnit", "MB");
			
	});
	
	function onSuccessExecute(data) {
		oTableCreditTransferPolicy.draw(true);
		setDefaultValues();
	}
	
	jQuery.validator.addMethod("notZero", function(value, element) {
		var chargeAmountType = $("#chargeAmountType").val(); 
		if(chargeAmountType == 1 && value > 100)
    	{
    		$("#expireValue-error").show();
    		return false;
    	}
    	else if(chargeAmountType == 0)
    	{
    		$("#expireValue-error").hide();
    		return true;
    	}
    	else
    	{
    		$("#expireValue-error").hide();
    		return true;
    	}
	}, '<liferay-ui:message key="ENTER_MIN_PERCENTAGE_VALUE"/>');
	
	jQuery.validator.addMethod("dataCommissionPercentage", function(value, element) {
		var dataCommissionType = $("#dataCommissionType").val(); 
		if(dataCommissionType == 1 && value > 100)
    	{
    		$("#expireValueDataComission-error").show();
    		return false;
    	}
    	else if(dataCommissionType == 0)
    	{
    		$("#expireValueDataComission-error").hide();
    		return true;
    	}
    	else
    	{
    		$("#expireValueDataComission-error").hide();
    		return true;
    	}
	}, '<liferay-ui:message key="ENTER_MIN_PERCENTAGE_VALUE"/>');
</script>