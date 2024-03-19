<%@ include file="../init.jsp"%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/jquery.dynotable.js"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/codemirror.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/formatting.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/clike.js?212211222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/xml.js?2122s11222"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/payment_form.js?111"></script>
<link rel="stylesheet" href="<%=ctxPath%>/css/jquery.autocomplete.css" type="text/css" />
<script src="<%=ctxPath%>/js/jquery.autocomplete.js" type="text/javascript" charset="utf-8"></script>
<div id="content-panel">
<alepo-datatable:datatable tableIdentifier="obatchpaymentgateway"
	datatableColumns="
		checkbox,
		table.PaymentGatewayConfig.gatewayIndex,
		table.PaymentGatewayConfig.gatewayName,
		table.PaymentGatewayConfig.isEnabled,
		table.PaymentGatewayConfig.gatewayIdentifier,
		table.PaymentGatewayConfig.gatewayType"	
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
	addVisible="true"
	addMvcPath="/gatewayconfig/gatewayconfig_form.jsp"
	showUpdateLink = "true">
	<searchColumnValues columnName="table.PaymentGatewayConfig.isEnabled">
		=All,1=Yes,0=No
	</searchColumnValues>	
	<searchColumnValues columnName="table.PaymentGatewayConfig.gatewayType">
		=All,1=Hosted,2=Server-To-Server
	</searchColumnValues>
	<fnrender columnIndex="3">
		if((row['isEnabled'] == 0)) {
			return "No";	
		}else if((row['isEnabled'] == 1)) {
			return "Yes";	
		}
		return "";
	</fnrender>
	<fnrender columnIndex="5">
		if((row['gatewayType'] == 1)) {
			return "<liferay-ui:message key="PaymentGatewayConfig_Hosted"/> ";	
		}else if((row['gatewayType'] == 2)) {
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