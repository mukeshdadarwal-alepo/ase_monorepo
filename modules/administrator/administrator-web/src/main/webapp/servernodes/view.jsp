<%@ include file="../init.jsp"%>

<p class="caption">
	<liferay-ui:message key="Server Nodes" />
</p>

<alepo-datatable:datatable tableIdentifier="oTableBankTypes"	
	datatableColumns="
		table.BANKTYPES.bankTypeIndex,
		table.BANKTYPES.bankName,
		table.BANKTYPES.bankDescription,
		table.BANKTYPES.bankCategory,
		table.BANKTYPES.serviceUnitType,
		table.BANKTYPES.isActive,
		table.BANKTYPES.isSharedBank,
		table.BANKTYPES.creditLimitTokenLabel,
		table.BANKTYPES.usageMonitorKey,
		table.BANKTYPES.glCodeForOverageUsage,
		checkbox"
	searchColumns="
		table.BANKTYPES.bankName,
		table.BANKTYPES.isActive,
		table.BANKTYPES.bankCategory,
		table.BANKTYPES.isSharedBank"
	queryId="bankTypes.list" 	
	languageKeyPrefix="BANKTYPES"
	entityClass=""
	hidddenColumnsIndex="0,7,8,9" 
	addVisible="true" 
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">

	
	</alepo-datatable:datatable>