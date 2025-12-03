<jsp:directive.include file="../../../init.jsp" />

<%
    final Log logger = LogFactoryUtil.getLog("bankAccountDetails.jsp");
    String subscriberIndex = (String) request.getParameter("recId");
    String statusIndex = "";
    String accountType = "";
    String bank = "";
	String key = "";
	String value = "";

    SubscriberAccount subscriberAccount = SubscriberAccountLocalServiceUtil.getSubscriberAccountBySubscriberIndex(Long.parseLong(subscriberIndex));
    statusIndex = String.valueOf(subscriberAccount.getStatus());
    bank=subscriberAccount.getBankName();
    accountType=subscriberAccount.getAccountType();
    
    actionURL.setParameter("CMD", "updateSubscriberAccount");
     
    actionURL.setParameter("ENTITY", SubscriberAccount.class.getName());
    
    String[] statusList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "Status").split(",");
    String[] accountTypeList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "AccountType").split(",");
    String[] bankNameList = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "DirectDebit", "BankName").split(",");
    
    Map<String,String> statusMap = new TreeMap<String,String>();
    Map<String,String> accountTypeMap = new TreeMap<String,String>();
    Map<String,String> bankMap = new TreeMap<String,String>();
    
    for(int i=0 ; i< statusList.length; i++)
	{
	    String[] statusVal = statusList[i].split("=");
	    statusMap.put(statusVal[0], statusVal[1]);
	}
    
    for(int i=0 ; i< accountTypeList.length; i++)
	{
	    String[] accountTypeVal = accountTypeList[i].split("=");
	    accountTypeMap.put(accountTypeVal[0],accountTypeVal[1]);
	}
    
    for(int i=0 ; i< bankNameList.length; i++)
	{
	    String[] bankNameVal = bankNameList[i].split("=");
	    bankMap.put(bankNameVal[0],bankNameVal[1]);
	}
    	
    request.setAttribute("subscriberIndex", subscriberIndex);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("bank", bank);
    request.setAttribute("statusIndex", statusIndex);
	request.setAttribute("accountType", accountType);
	
%>

<script type="text/javascript">
	 jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-bankAccountDetails-fm', false, true);	
		 $('#accountHoldersName').change(function () {
			updateDirecDebitStatus('Account Holders Name');
		}); 
		
		$('#accountNumber').change(function () {
			updateDirecDebitStatus('Account Number');
		});
		
		$('#branchCode').change(function () {
			updateDirecDebitStatus('Branch Code');
		});
		
		$('#accountType').change(function () {
			updateDirecDebitStatus('Account Type');
		});
		
		$('#bankName').change(function () {
			updateDirecDebitStatus('Bank Name');
		});
		
		$('#directDebitDays').change(function () {
			var directDebitAfterDays = $('#directDebitDays').val();
			if(isNaN(directDebitAfterDays) || parseInt(directDebitAfterDays) != parseFloat(directDebitAfterDays) || parseInt(directDebitAfterDays) < 0 || parseInt(directDebitAfterDays) > 30)
			{
				alert("Please enter value between 0-30");
				$('#directDebitDays').val('');
				return;
			}
			
			updateDirecDebitStatus('Direct Debit After');
		});
		
	 });

	 
	function updateDirecDebitStatus(FieldName) 
	{
		if ($('#status').val() != "0") 
		{
			alert("If "+FieldName+" is updated then Direct Debit Status will reset/change to Approval Pending");
			$('#status').val("0");
		}
	}
	
	function onChangeStatus() {
		$("input[name='status']").val($("#status").val());
	}

	function onSuccessExecute() {
		$('#reload-account-summary').click()
	}
	 function resetDirectDebitDays() {
	   $('#directDebitDays').val('0');
	 }
	
</script>
	 
<div class="container-fluid">
    <form id="alepo-bankAccountDetails-fm" name="fm" action="${actionURL}" method="POST" class="bankAccountFormPadding">
		<input type="hidden" name="subscriberIndex" value="${subscriberIndex}" />
		<input type="hidden" name="status" value="0" />
		<input type="hidden" name="paymentType" value="1" />
		<div class="taglib-search-iterator row px-4">
			<alepo-core:div dependson="accountHoldersName" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="ACCOUNT_HOLDERS_NAME" dependson="accountHoldersName"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:input name="accountHoldersName" id="accountHoldersName" maxchars="255" size="39" value="<%=subscriberAccount.getAccountHoldersName()%>" class=" w-100 required"/>
					<input type="hidden" name="accountIndex" id="accountIndex" maxchars="255" size="39" value="<%= subscriberAccount.getAccountIndex()%>" class="" />
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="status" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="DIRECT_DEBIT_STATUS" dependson="status"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:select name="status" id="status" onchange="onChangeStatus();" class="w-100">
						<c:forEach items='<%=statusMap %>' var="statusEntry">
							<option value="${statusEntry.key}" <c:out value="${statusIndex == statusEntry.key? 'selected':''}"   />>${statusEntry.value}</option>				
						</c:forEach>
					</alepo-core:select>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="accountNumber" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="ACCOUNT_NUMBER" dependson="accountNumber"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:input name="accountNumber" id="accountNumber" maxchars="255" size="39" value="<%=subscriberAccount.getAccountNumber()%>" class=" w-100 required" />
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="accountType" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="BANK_ACCOUNT_TYPE" dependson="accountType"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">				
					<alepo-core:select name="accountType" id="accountType" onchange="" class="w-100">
						<option value="">--Select--</option>
						<c:forEach items='<%= accountTypeMap%>' var="accountTypeEntry">
							<option value="${accountTypeEntry.key}" <c:out value="${accountType == accountTypeEntry.key? 'selected':''}"   />>${accountTypeEntry.value}</option>				
						</c:forEach>
					</alepo-core:select>			
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="bankName" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="BANKNAME" dependson="bankName"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">				
					<alepo-core:select name="bankName" id="bankName" onchange="" class="w-100">
						<option value="">--Select--</option>
						<c:forEach items='<%=bankMap %>' var="banksEntry">		
							<option value="${banksEntry.key}" <c:out value="${bank == banksEntry.key? 'selected':''}"   />>${banksEntry.value}</option>				
						</c:forEach>
					</alepo-core:select>			
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="branchCode" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="BRANCH_CODE" dependson="branchCode"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:input name="branchCode" id="branchCode" maxchars="255" size="39" value="<%= subscriberAccount.getBranchCode()%>" class=" w-100 required" />
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="branchAddress" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="BRANCH_ADDRESS" dependson="branchAddress"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:textarea name="branchAddress" class="w-100" maxlength="512" dependson="branchAddress" maxchars="512" cols="15" rows="1" ><%=subscriberAccount.getBranchAddress()%></alepo-core:textarea>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="directDebitAfterDays" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<label><alepo-core:message key="DIRECT_DEBIT_AFTER_DAYS" dependson="directDebitAfterDays"/></label>
				</alepo-core:div>
				<alepo-core:div class="row">				
					<alepo-core:input name="directDebitDays" id="directDebitDays" maxchars="255" size="39" value="<%=subscriberAccount.getDirectDebitDays()%>" class=" w-100 required" />
					<alepo-core:span dependson="directDebitAfterDays">
					 <alepo-core:message key="DAYS_OF_INVOICE_GENERATION" />
					</alepo-core:span>
				</alepo-core:div>
			</alepo-core:div>
		</div>
		<div class="actions alepo-card-footer mx-2">
			<%if(isShowable("paymentType")){ %>
			<alepo-core:submit id="update-button" class="submitbutton" languageKey='UPDATE' onclick="" iconClass="fa-solid fa-floppy-disk btn-icon"/>
			<%} %>
			<button id="reset-button" type="button" onclick="resetForm('alepo-bankAccountDetails-fm');resetDirectDebitDays();" class="btn-outline-icon"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
			</button>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/> 
		</div>
	</form>
</div>
