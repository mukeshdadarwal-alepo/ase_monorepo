<%@ include file="../init.jsp"%>

<%@page import="java.util.Date"%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/jquery.dynotable.js"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/codemirror.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/formatting.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/clike.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/xml.js?2122s11222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/html/js/payment_form.js?111"></script>

<link rel="stylesheet" href="<%=ctxPath%>/html/css/jquery.autocomplete.css" type="text/css" />
<script src="<%=ctxPath%>/html/js/jquery.autocomplete.js" type="text/javascript" charset="utf-8"></script>
<alepo-core:help name="paymentGateways-guide"/>		
<div id="content-panel">
<alepo-datatable:datatable tableIdentifier="obatchpaymentgateway"
	datatableColumns="
		table.PaymentGatewayConfig.gatewayIndex,
		table.PaymentGatewayConfig.gatewayName,
		table.PaymentGatewayConfig.isEnabled,
		table.PaymentGatewayConfig.gatewayIdentifier,
		table.PaymentGatewayConfig.gatewayType,					
		checkbox
	"	
	searchColumns="
		table.PaymentGatewayConfig.gatewayName,
		table.PaymentGatewayConfig.isEnabled,
		table.PaymentGatewayConfig.gatewayType,
		table.PaymentGatewayConfig.gatewayIdentifier,
		"
	languageKeyPrefix="PAYMENT_GATEWAY"
	addUpdateWithPopup="false"
	aaSorting="[[ 1, 'desc' ]]"	
	hidddenColumnsIndex="0"
	deleteCMD = "deletedependentcheck"
	entityClass="<%=PaymentGatewayConfig.class.getName() %>"
	queryId="paymentgatewayconfig.list"
	showUpdateLink = "true"	
	>
	<searchColumnValues columnName="table.PaymentGatewayConfig.isEnabled">
		=All,1=Yes,0=No
	</searchColumnValues>	
	<searchColumnValues columnName="table.PaymentGatewayConfig.gatewayType">
		=All,1=Hosted,2=Server-To-Server
	</searchColumnValues>
	<fnrender columnIndex="2">
		if((oObj.aData[2] == 0)) {
			return "No";	
		}else if((oObj.aData[2] == 1)) {
			return "Yes";	
		}
		return "";
	</fnrender>
	<fnrender columnIndex="4">
		if((oObj.aData[4] == 1)) {
			return "<liferay-ui:message key="PaymentGatewayConfig_Hosted"/> ";	
		}else if((oObj.aData[4] == 2)) {
			return "<liferay-ui:message key="PaymentGatewayConfig_ServerToServer"/> ";	
		}
		return "";
	</fnrender>
	<deleteParameters>
		DEPENDENTENTITIES=<%=WebPaymentLogs.class.getName() %>,gatewayIndex;
	</deleteParameters>
</alepo-datatable:datatable>
</div>

<style>
#obatchpaymentgateway-search select{
	width: 100px;
}
#obatchpaymentgateway-search input[type=text]{
	width: 170px;
}
</style>
