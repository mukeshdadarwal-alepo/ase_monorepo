<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.pg.model.PaymentGatewayConfig"%>
<%
    String userIndex = ParamUtil.getString(request,"subscriberIndex");
    String userId = ParamUtil.getString(request,"userId");
    long subscriberIndex = GetterUtil.getLong(userIndex,0);
    String reversePaymentNumber = ParamUtil.getString(request,"reversePaymentNumber");
    String paymentMethod = ParamUtil.getString(request,"paymentMethod");
    String amount = ParamUtil.getString(request,"amount");
    
    actionURL.setParameter("ENTITY",PaymentGatewayConfig.class.getName());
    actionURL.setParameter("CMD", "postAmount");
    
	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
	String currencySymbol = constantsMap.get("CurrencySymbol");
%>
<script type="text/javascript">
    function reverseAmount(subscriberIndex, paymentIndex, paymentMethod,amount) {
    	var comment = document.querySelector('textarea[name="operationcomment"]').value;
        $.ajax({
            type: "POST",
            url: "<%=actionURL%>",
            dataType: "json",
            data: {
                "subscriberIndex": subscriberIndex,
                "reversePaymentNumber": paymentIndex,
                "PaymentReceiver": "master",
                "TransactionType": "Debit",
                "PaymentMethod": paymentMethod,
                "amount": amount,
                "Comment":comment
            },
            success: function(jsonResult) {
                if (jsonResult.statusCode == "0") {
                    parent.showSuccessAlert($("#oPayments-list"), "Request Processed Successfully.");             
                    closePopup("reversePaymentPopup");
                } else {
                    showErrorAlert($('#oPayments-list'), jsonResult.statusText);
                }
            },
            error: function(jsonResult) {
                showErrorAlert($('#oPayments-list'), jsonResult.statusText);
            }
        });    
    }
</script>
<form id="alepo-postpayments-fm" name="<portlet:namespace/>fm">
    <alepo-core:div class="pb-2 px-4">
        <alepo-core:div class="row col-md-12 pb-2">
            <label><liferay-ui:message key="CUSTOMER_ID" /></label><span class="mx-2 pl-1"><b>:</b> <%=userId%></span>
        </alepo-core:div>
        <alepo-core:div class="row col-md-12 pb-2">
            <label><liferay-ui:message key="PAYMENT_ID" /></label><span class="mx-3"><b>:</b> <%=reversePaymentNumber%></span>
        </alepo-core:div>
        <alepo-core:div class="row col-md-12 pb-2">
            <label><liferay-ui:message key="TOTAL_AMOUNT" /></label><span class="mx-1"><b>:</b> <%=currencySymbol%> <%= amount%></span> 
        </alepo-core:div> 
        <alepo-core:div class="col-md-12 pb-2" dependson="operationcomment">
            <alepo-core:div class="row"><label><alepo-core:message key="Comments"/></label>
            </alepo-core:div>
            <alepo-core:div class="row">
                <textarea name="operationcomment" class="w-100" maxchars="750"></textarea>
            </alepo-core:div>
        </alepo-core:div>
    </alepo-core:div>
    <alepo-core:div class="actions alepo-card-footer mx-2">
        <button type="button" class="save-button" id="postPaymentSubmitBTN" onclick="reverseAmount(<%=subscriberIndex%>, <%=reversePaymentNumber%>, <%=paymentMethod%>,<%= amount%>);">
            <i class="fa-solid fa-circle-check btn-icon"></i> <liferay-ui:message key='SUBMIT'/>
        </button>                
        <button type="button" class="cancel-button" onclick="closePopup('reversePaymentPopup');">
            <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key='CANCEL'/>
        </button>        
    </alepo-core:div>
</form>