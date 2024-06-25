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
	entityClass="<%=BankTypes.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1,8,9,10"
	deleteKeyColumnIndex="1" 
	addVisible="true"
	linkColumnIndex="2"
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
	
	<fnrender columnIndex="6">
		return isBankActive(row);
	</fnrender>
	<fnrender columnIndex="7">
		if(row['isSharedBank'] == '1')
			return 'Yes';
		else return 'No';
	</fnrender>
	<fnrender columnIndex="4"> 
		   return getCategoryValue(row['bankCategory']);
	</fnrender>
	<fnrender columnIndex="0"> 
		   return '<input type="checkbox" name="deleteItem" value="'+ row['bankTypeIndex'] + '-' + isBankActive(row) + '" onClick="checksAllRev();" />';
	</fnrender>
	
    <actionHTML>
    	<button type="button" id="activate-button" class="update-button float-right" style="display:none;" onclick="javascript:activateDeActivateBankTypes('activateBank');"><i class="fa-solid fa-check-circle btn-icon"></i> <alepo-core:message key="ACTIVATE_BANK"/>
		</button>
		<button type="button" id="deactivate-button" class="update-button float-right" style="display:none;" onclick="javascript:activateDeActivateBankTypes('deActivateBank');"><i class="fa-solid fa-ban btn-icon"></i> <alepo-core:message key="DEACTIVATE_BANK"/>
		</button>
    </actionHTML>
    
</alepo-datatable:datatable>
