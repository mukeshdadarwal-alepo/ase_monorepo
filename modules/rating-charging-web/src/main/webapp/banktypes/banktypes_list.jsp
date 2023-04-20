<jsp:directive.include file="../init.jsp" />
<jsp:directive.include file= "banktypes.js.jsp"/>
<jsp:directive.page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"/>

<script type="text/javascript">
function isBankActive(row)
{
	if(row['isActive'] == '1')
		return 'Yes';
	else return 'No';
}
</script>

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
	entityClass="<%=BankTypes.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="0,7,8,9" 
	addVisible="true"
	addMvcPath="/banktypes/banktypes_form.jsp"
	updateMvcPath="/banktypes/banktypes_form.jsp" 
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	
	<searchColumnCriterias columnName="table.BANKTYPES.isActive">           
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKTYPES.isActive">
          =All,0=No,1=Yes
	</searchColumnValues>
	 
	<searchColumnCriterias columnName="table.BANKTYPES.isSharedBank">           
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKTYPES.isSharedBank">
          =All,0=No,1=Yes
	</searchColumnValues>
	 
	<searchColumnCriterias columnName="table.BANKTYPES.bankCategory">        
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.BANKTYPES.bankCategory">
        <%=SearchCriteriasHelper.getCriteriaByMap(bankCategoryMap, true) %>
	</searchColumnValues>
	
	<fnrender columnIndex="5">
		return isBankActive(row);
	</fnrender>
	<fnrender columnIndex="6">
		if(row['isSharedBank'] == '1')
			return 'Yes';
		else return 'No';
	</fnrender>
	<fnrender columnIndex="3"> 
		   return getCategoryValue(row['bankCategory']);
	</fnrender>
	<fnrender columnIndex="10"> 
		   return '<input type="checkbox" name="deleteItem" value="'+ row['bankTypeIndex'] + '-' + isBankActive(row) + '" onClick="checksAllRev();" />';
	</fnrender>
	
    <actionHTML>
    	<alepo-core:button id="activate-button" class="update-button" style="display:none;" languageKey="ACTIVATE_BANK"  onClick="javascript:activateDeActivateBankTypes(\"activateBank\");"/>
	  	<alepo-core:button id="deactivate-button"   class="update-button" style="display:none;" languageKey="DEACTIVATE_BANK" onClick="javascript:activateDeActivateBankTypes(\"deActivateBank\");"/>
    </actionHTML>
    
</alepo-datatable:datatable>
