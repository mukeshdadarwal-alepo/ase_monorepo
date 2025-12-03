<%@include file="../init.jsp"%>

<%
	final Log logger = LogFactoryUtil.getLog("AssignCashRegister.jsp");
    CashRegister cashRegister=null; 
	actionURL.setParameter("ENTITY", CashRegister.class.getName());	
	long cashRegisterIndex = ParamUtil.getLong(request, "cashRegisterIndex", 0);
    actionURL.setParameter("CMD", "creditDebitFromCashRegister");
    cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("cashRegister", cashRegister);
    String loggedUser = (String) sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
    RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
    String affiliateIndex=String.valueOf(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
    Map<String, String> adjustmentType = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "adjustmentType");  	
    
%>
<script type="text/javascript">	
	jQuery(document).ready(function() {
		makeAjaxSubmit('cashRegister-withdraw-fm', false, true);
	});
	function onSuccessExecute(data){
		oTableCashRegister.draw(true);
		oTableCashRegisterLedger.draw(true);
	}
	function popupClose(ele){
		Liferay.Popup.close(ele);
		oTableCashRegister_cancelPage();
	}
</script>
<alepo-core:div class="container-fluid">
<form id="cashRegister-withdraw-fm" name="cashRegister-withdraw-fm"	action="${actionURL}" method="POST">
		<alepo-core:div class="taglib-search-iterator row pl-4 pr-0">
			<alepo-core:div dependson="cashRegisterId" class="col-md-6 pb-2">
				<alepo-core:div class="row">
						<alepo-core:span class="cashRegisterId">
							<label><alepo-core:message key="CD_cashRegisterId"
									dependson="cashRegisterId" /></label>
						</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
						<alepo-core:span>${cashRegister.cashRegisterId}</alepo-core:span>
						<input type="hidden" name="cashRegisterIndex" value="${cashRegister.cashRegisterIndex}" />
				</alepo-core:div>
			</alepo-core:div>

			<alepo-core:div dependson="currentBalance" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<alepo-core:span class="currentBalance">
						<label><alepo-core:message key="CD_currentBalance"
								dependson="currentBalance" /><FONT color=red>*</FONT></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:span currencyFormat="true" >${cashRegister.currentBalance}</alepo-core:span>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="transactionType" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<alepo-core:span class="transactionType">
						<label><alepo-core:message key="CD_transactionType"
								dependson="transactionType" /><FONT color=red>*</FONT></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:select name="transactionType" class="required">
						<option value="">-- Select --</option>
						<option value="Credit">Credit</option>
						<option value="Debit">Debit</option>
					</alepo-core:select>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="adjustmentType" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<alepo-core:span class="adjustmentType">
						<label><alepo-core:message key="ADJUSTMENTYPE"
								dependson="adjustmentType" /><FONT color=red>*</FONT></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:select id="adjustmentType" name="adjustmentType"
						class="required">
						<option value="">-- Select --</option>
						<% if (adjustmentType !=null) {  Iterator
                                    <String> iter = adjustmentType.keySet().iterator(); while (iter.hasNext()) 
									{ String key = iter.next(); String adjustmentTypeName = adjustmentType.get(key); %>
						<option value="<%=adjustmentTypeName%>"><%=adjustmentTypeName%>
                                        </option>
						<% } } %>
					</alepo-core:select>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div dependson="amount" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<alepo-core:span class="amount">
						<label><alepo-core:message key="CR_amount"
								dependson="amount" /><FONT color=red>*</FONT></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<input type="text" name="amount" class="required" min="0.0001" />
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="col-md-6 pb-2">
				<alepo-core:div dependson="remarks" class="row">
					<alepo-core:span class="remarks">
						<label><alepo-core:message key="CD_description" /><FONT
							color=red>*</FONT></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div dependson="remarks" class="row">
					<textarea id="remarks" name="remarks" maxchars="250" cols="50"
						rows="5" class="required"></textarea>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>

		<alepo-core:div class="actions alepo-card-footer p-3 ml-4">
			<alepo-core:submit id="update-button" class="submitbutton" languageKey='SUBMIT' dependson="withdraw" iconClass="fa-solid fa-circle-check btn-icon" />
			<alepo-core:button class="cancel-button" iconClass="fa-solid fa-xmark btn-outline-icon" languageKey="CANCEL" onClick="popupClose(this);" />
		</alepo-core:div>
</form>
</alepo-core:div>
