<jsp:directive.include file="../init.jsp" />
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>

<%
    
    actionURL.setParameter("ENTITY", CreditTransferLimits.class.getName());
	Map<String, String> bankTypeUnits = new HashMap<String, String>();
	bankCategoryMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "BankCategory");
	
	CreditTransferLimits creditTransferLimits = null;
	long recordId = GetterUtil.getLong(request.getParameter("creditLimitsRecId"));   
	long policyIndex = GetterUtil.getLong(request.getParameter("policyIndex"));   
	List<BankTypes>	walletBanksList = BankTypesLocalServiceUtil.getActiveBanks();
	CreditTransferPolicy creditTransferPolicyObj = CreditTransferPolicyLocalServiceUtil.getCreditTransferPolicy(policyIndex);	
	Map<String, String> limitTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin","CreditTransferLimitTypes");
	String CurrencySymbol = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "CurrencySymbol");
	
	for(BankTypes bt : walletBanksList) {
		String unit = "";
		if(bt.getBankCategory() == 1) {
			unit = CurrencySymbol;
		} else if(bt.getBankCategory() == 2) {
			unit = "mins";
		} else if(bt.getBankCategory() == 3) {
			unit = "MB";
		}
		bankTypeUnits.put(String.valueOf(bt.getBankTypeIndex()), unit);
	}
	
	Long bankIndex = 0L;
	if(recordId == 0L)
	{
		actionURL.setParameter("CMD", "addCreditTransferLimits");
		actionURL.setParameter("generatePrimaryKey", "true");		
		creditTransferLimits = CreditTransferLimitsLocalServiceUtil.createCreditTransferLimits(recordId);		
	}
	else
	{
	    actionURL.setParameter("CMD", "updateCreditTransferLimits");
	    creditTransferLimits = CreditTransferLimitsLocalServiceUtil.getCreditTransferLimits(recordId);
		bankIndex = creditTransferLimits.getBankTypeIndex();
	}
	creditTransferLimits.setCreditTransferPolicyIndex(policyIndex);
	request.setAttribute("creditTransferLimits", creditTransferLimits);
	request.setAttribute("recordId", recordId);
	request.setAttribute("limitTypeMap", limitTypeMap);
%>
   <form id="alepo-giftingpolicylimit-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
    <input type="hidden" name="creditTransferPolicyIndex" value="${creditTransferLimits.creditTransferPolicyIndex}"/>
	<input type="hidden" name="creditTransferLimitIndex" value="${creditTransferLimits.creditTransferLimitIndex}"/>
        <alepo-core:div class="taglib-search-iterator row px-4" >
            <alepo-core:div class="col-md-6 pb-2">
                <alepo-core:div class="row">
                    <alepo-core:div class="taglib-search-iterator row pl-4 pr-2">
                        <alepo-core:div dependson="GifterPolicyName" class="col-md-6 pb-2">
                            <alepo-core:div class="row">
                                <label>
                                    <alepo-core:message key="GIFTER_BANK"  />
									 <%if(recordId == 0L){%>
									<font color="red">*</font>
									 <%}else{%>
									  :&nbsp;
									 <%}%>
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
							     <%if(recordId == 0L){%>
                                 <select  class="required" name="bankTypeIndex"  id="bankTypeIndex">
									<%for(BankTypes bnkType:walletBanksList){
										if(creditTransferPolicyObj.getAllowedTransfer().contains(String.valueOf(bnkType.getBankTypeIndex()))){
										%>
									             
										<option  value="<%=bnkType.getBankTypeIndex()%>"><%=bnkType.getBankName()%></option>
									<%}}%>
								 </select>
								 <%}else{
									 String bankName =BankTypesLocalServiceUtil.getBankTypes(creditTransferLimits.getBankTypeIndex()).getBankName();
									 %>
								    <label class="left"> <%=bankName%></label>
								 <%}%>
                            </alepo-core:div>  
                        </alepo-core:div>
						
						<alepo-core:div dependson="creditTransferLimitType" class="col-md-6 pb-2">
                            <alepo-core:div class="row">
                                <label>
                                    <alepo-core:message key="LIMIT_TYPE"  />
									<%if(recordId == 0L){%>
									<font color="red">*</font>
									 <%}else{%>
									  :&nbsp;
									 <%}%>
                                </label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
							<%if(recordId == 0L){%>
                                 <select  class="required" id="limitType" name="limitType">
								   <c:forEach var="limitType" items="${limitTypeMap}">
                        						<option  value="${limitType.key}">${limitType.value}</option>
                  					</c:forEach>
								 </select>
							<%}else{								
								%>	 
								 <label class="left"> <%=limitTypeMap.get(String.valueOf(creditTransferLimits.getLimitType()))%></label>
							<%}%>
                            </alepo-core:div>
                        </alepo-core:div>
						
						<alepo-core:div id="creditTransferLimitMinTransaction" dependson="creditTransferLimits_minTransaction" class="col-md-6 pb-2">
                            <alepo-core:div class="row">
                                <label  >
                                    <alepo-core:message key="MIN_TRANSACTION_VALUE"  /><font color="red">*</font>
                                </label>
                            </alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="form-group search-field-group input-group my-0 pb-2">
									<alepo-core:input type="text" onchange="validateNum(this);" class="required prepend-right" value="<%=recordId != 0L ? creditTransferLimits.getMinTransactionValue():""%>" name="minTransactionValue"></alepo-core:input>
									<div class="input-group-append">
										<span class="input-group-text input-group-right my-0 mr-4" class="mt-2" id="unitsmin"></span>
									</div>
								</alepo-core:div>
							</alepo-core:div>
                        </alepo-core:div>
						
						<alepo-core:div dependson="creditTransferLimitMaxTransaction" class="col-md-6 pb-2">
                            <alepo-core:div class="row">
                                <label>
                                    <alepo-core:message key="MAX_TRANSACTION_VALUE"  /><font color="red">*</font>
                                </label>
                            </alepo-core:div>
							<alepo-core:div class="row">
								<alepo-core:div class="form-group search-field-group input-group my-0 pb-2">
									<alepo-core:input type="text" onchange="validateNum(this);" class="required prepend-right" value="<%=recordId != 0L ?creditTransferLimits.getMaxTransactionValue():""%>" name="maxTransactionValue" ></alepo-core:input>
									<div class="input-group-append">
										<span class="input-group-text input-group-right my-0 mr-4" class="mt-2" id="unitsmax"></span>
									</div>
								</alepo-core:div>
							</alepo-core:div>
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>
        </alepo-core:div>
	
        <alepo-core:div class="actions alepo-card-footer mx-2">
            <%if(recordId == 0L){%>
				<alepo-core:submit id="save-button" languageKey="SAVE"  dependson="save" iconClass="fa-solid fa-floppy-disk btn-icon"/>
           <button type="button" id="reset-button" onclick="resetForm('alepo-giftingpolicylimit-fm');">
               <i class="fa-solid fa- fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
           </button>
            <%}else{%>
				<alepo-core:submit id="update-button" class="" languageKey="UPDATE" iconClass="fa-solid fa-floppy-disk btn-icon"  dependson="update"/>
            <%}%>
            <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);">
                <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
            </button>
        </alepo-core:div>
</form>

<style>
.left{
	text-align: left!important;
}
label{
	padding-bottom: 5px;
}
</style>
<script type="text/javascript">
	
    var minTxnHTML = '';

	jQuery(document).ready(function() {	
		minTxnHTML = $("#creditTransferLimitMinTransaction").html();
           $("#alepo-giftingpolicylimit-fm .cancel-button").click(function(){
			   $(".ui-dialog-titlebar-close").click();
		   });
		   
		loadUnits();
		
		var recordId = "${recordId}";
		if (recordId != 0) {
			makeAjaxSubmit('alepo-giftingpolicylimit-fm', false, true);
			if('<%=creditTransferLimits.getLimitType()%>' == '2' || '<%=creditTransferLimits.getLimitType()%>' == '3' || '<%=creditTransferLimits.getLimitType()%>' == '4')
			  {
				 $("#creditTransferLimitMinTransaction").html('');   
			  }
		} else {
			makeAjaxSubmit('alepo-giftingpolicylimit-fm', true, true);
		}
   
        $("#limitType").change(function(){
			$("#creditTransferLimitMinTransaction").html(minTxnHTML);
			   if($("#limitType").val() == 2 || $("#limitType").val() == 3 || $("#limitType").val() == 4)
			   {
				 $("#creditTransferLimitMinTransaction").html('');   
			   }
		});  
		
		$("#bankTypeIndex").change(function(){
			loadUnits();
		});
	});
	
	function validateNum(ele)
	{
			var number = $(ele).val();			
			if(isNaN(number) ||  parseFloat(number) <= 0 )
			{
				alert("Please enter non-zero positive value");
				$(ele).val('');
				return;
			}
	}
	
	function loadUnits() {
		var types = "";
		<%if(recordId == 0L){%>
			types = $("#bankTypeIndex").val();
		<%}else{
			%>types = "<%=bankIndex%>";
		<%}%>
		const bankTypeUnitsArray = [];
		<%
			for(String id : bankTypeUnits.keySet()) {
				String u = bankTypeUnits.get(id);
				%>bankTypeUnitsArray[<%=id%>] = "<%=u%>";<%
			}
		%>
		document.getElementById("unitsmin").innerHTML = bankTypeUnitsArray[types];
		document.getElementById("unitsmax").innerHTML = bankTypeUnitsArray[types];
	}
	
	function onSuccessExecute(data) {
		oTableCreditTransferLimits.draw(true);		
	}
	
	function onfailureExecute()
	{
		var statusText = $(".portlet-msg-error").text();
     	if(statusText.includes("Invalid Value  for parameter"))
		{
			var failureMessage = '<%=LanguageUtil.get(PortalUtil.getLocale(request),"DUPLICATE_GIFT_LIMIT")%>';
			$(".portlet-msg-error").text(failureMessage);
		}
	
	} 
	

</script>