<%@ include file="../init.jsp"%>
<p class="caption">
	<liferay-ui:message key="Server Nodes...." />
</p>
<alepo-datatable:datatable tableIdentifier="oTableBankTypes"	
	datatableColumns="
		checkbox,
		table.BANKTYPES.bankTypeIndex,
		table.BANKTYPES.bankName,
		table.BANKTYPES.bankDescription,
		table.BANKTYPES.bankCategory,
		table.BANKTYPES.serviceUnitType,
		table.BANKTYPES.isActive,
		table.BANKTYPES.isSharedBank,
		table.BANKTYPES.creditLimitTokenLabel,
		table.BANKTYPES.usageMonitorKey,
		table.BANKTYPES.glCodeForOverageUsage"
	searchColumns="
		table.BANKTYPES.bankName,
		table.BANKTYPES.isActive,
		table.BANKTYPES.bankCategory,
		table.BANKTYPES.isSharedBank"
	queryId="bankTypes.list"
	languageKeyPrefix="BANKTYPES"
	entityClass=""
	hidddenColumnsIndex="1,8,9,10" 
	addVisible="true"
	deleteKeyColumnIndex="1"
	deleteCMD="deletePlan"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteVisible="true" showUpdateLink="true" addUpdateWithPopup="false">
	
	<searchColumnCriterias columnName="table.BANKTYPES.isActive">           
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKTYPES.isActive">
          =All,0=No,1=Yes
	 </searchColumnValues>
	 
	 <searchColumnCriterias columnName="table.BANKTYPES.bankCategory">        
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.BANKTYPES.isSharedBank">           
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKTYPES.isSharedBank">
          =All,0=No,1=Yes
	 </searchColumnValues>
	
	<searchColumnValues columnName="table.BANKTYPES.bankCategory">
        =All,0=No,1=Yes
	 </searchColumnValues>
	
	
		<fnrender columnIndex="6">
		 	if(data['isActive'] == '1') {
				return 'Yes';
			} else {
				return 'No';
			}
		</fnrender>
		<fnrender columnIndex="7">
		 if(data['isSharedBank'] == '1') {
			return 'Yes';
		 } else {
			return 'No';
		 }
		</fnrender>
		
     <actionHTML>
      <alepo-core:button id="activate-button oTableBankTypes_delete-button" class="update-button float-right" style="display:none;" languageKey="ACTIVATE_BANK"  onClick="javascript:activateDeActivateBankTypes(\"activateBank\");"/>
	  <alepo-core:button id="deactivate-button oTableBankTypes_delete-button"   class="update-button float-right" style="display:none;" languageKey="DEACTIVATE_BANK" onClick="javascript:activateDeActivateBankTypes(\"deActivateBank\");"/>
    </actionHTML>
</alepo-datatable:datatable>