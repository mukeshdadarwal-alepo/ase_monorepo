<%@ include file="../init.jsp"%>
<div id="content-panel">
<alepo-datatable:datatable tableIdentifier="obatchpaymentgateway"
	datatableColumns="
		checkBox,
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
	hiddenColumnsIndex="1"
	deleteCMD = "deletedependentcheck"
	entityClass="<%=PaymentGatewayConfig.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	queryId="paymentgatewayconfig.list"
	addVisible="true"
	updateMvcPath="/gatewayconfig/gatewayconfig_form.jsp"
	addMvcPath="/gatewayconfig/gatewayconfig_form.jsp"
	linkColumnIndex="2"
	deleteKeyColumnIndex="1"
	deleteVisible="true"
	showUpdateLink = "true">
	<searchColumnCriterias columnName="table.PaymentGatewayConfig.isEnabled">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.PaymentGatewayConfig.isEnabled">
		=All,1=Yes,0=No
	</searchColumnValues>
	<searchColumnCriterias columnName="table.PaymentGatewayConfig.gatewayType">
    </searchColumnCriterias>
	<searchColumnValues columnName="table.PaymentGatewayConfig.gatewayType">
		=All,1=Hosted,2=Server-To-Server,3=Wallet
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
		}else if((row['gatewayType'] == 3)) {
			return "<liferay-ui:message key="PaymentGatewayConfig_Wallet"/> ";	
		}
		return "";
	</fnrender>
	<deleteParameters>
		DEPENDENTENTITIES=<%=WebPaymentLogs.class.getName() %>,gatewayIndex;
	</deleteParameters>
</alepo-datatable:datatable>
</div>
