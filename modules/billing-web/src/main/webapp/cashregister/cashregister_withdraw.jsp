<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.alepo.utils.SqlQueriesUtil"%>
<%@page import="com.alepo.product.ase.service.persistence.SqlQueryUtil"%>
<jsp:directive.page isELIgnored="false" />
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<%
	final Log logger = LogFactoryUtil.getLog("AssignCashRegister.jsp");
    CashRegister cashRegister=null; 
	String strutsActionPath = "/ase/cashregister_view";
	actionURL.setParameter("struts_action", strutsActionPath);
	actionURL.setParameter("ENTITY", CashRegister.class.getName());	
	long cashRegisterIndex = ParamUtil.getLong(request, "cashRegisterIndex", 0);
    actionURL.setParameter("CMD", "creditDebitFromCashRegister");
    cashRegister = CashRegisterLocalServiceUtil.getCashRegister(cashRegisterIndex);
    request.setAttribute("actionURL", actionURL);
    request.setAttribute("cashRegister", cashRegister);
    String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
    RoleBasedAccessUtility rbaUtility=RoleBasedAccessUtility.getInstance();
    String affiliateIndex=String.valueOf(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX));
    Map<String, String> adjustmentType = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "adjustmentType");  	
    
%>
<script type="text/javascript">	
	jQuery(document).ready(function() {
		makeAjaxSubmit('cashRegister-withdraw-fm', false, true);
	});
	function onSuccessExecute(data){
		oTableCashRegister.fnDraw(true);
		oTableCashRegisterLedger.fnDraw(true);
	}
	function popupClose(ele){
		Liferay.Popup.close(ele);
		oTableCashRegister_cancelPage();
	}
</script>
<form id="cashRegister-withdraw-fm" name="cashRegister-withdraw-fm"
	action="${actionURL}" method="POST">
	<fieldset>
		<legend></legend>
		<div class="taglib-search-iterator row px-4">
			<alepo-core:div dependson="cashRegisterId" class="col-md-6 pb-2">
				<alepo-core:div class="row">
					<alepo-core:span class="cashRegisterId">
						<label><alepo-core:message key="CD_cashRegisterId"
								dependson="cashRegisterId" /></label>
					</alepo-core:span>
				</alepo-core:div>
				<alepo-core:div class="row">
					<alepo-core:span>${cashRegister.cashRegisterId}</alepo-core:span>
					<input type="hidden" name="cashRegisterIndex"
						value="${cashRegister.cashRegisterIndex}" />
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
			<div class="col-md-6 pb-2">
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
			</div>
		</div>
		<br />
		<hr />
		<br />
		<div class="actions">
			<alepo-core:submit id="update-button" class="submitbutton"
				languageKey='SUBMIT' dependson="withdraw" />
			<alepo-core:button class="cancel-button" languageKey="CANCEL"
				onClick="popupClose(this);" />
		</div>
	</fieldset>
</form>
