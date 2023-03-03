<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.model.BankTypes"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.include file= "banktypes.js.jsp"/>


<alepo-core:help name="banktype-guide" />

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
	hidddenColumnsIndex="0,7,8,9" 
	addVisible="true" 
	deleteVisible="false" showUpdateLink="true" addUpdateWithPopup="false">
	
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
        <%=SearchCriteriasHelper.getCriteriaByMap(bankCategoryMap, true) %>
	 </searchColumnValues>
	
	
		<fnrender columnIndex="5">
		 if(oObj.aData[5] == '1') {
		return 'Yes';
		} else {
		return 'No';
		}
		</fnrender>
		<fnrender columnIndex="6">
		 if(oObj.aData[6] == '1') {
		return 'Yes';
		} else {
		return 'No';
		}
		</fnrender>
		<fnrender columnIndex="3"> 
		   return getCategoryValue(oObj.aData[3]);
		</fnrender>
		
		<fnrender columnIndex="10"> 
		   var checkBox = '<input type="checkbox" name="deleteItem" value="'+ oObj.aData[0] + '-' + oObj.aData[5] + '" 
						onClick="checksAllRev();" />';
		return checkBox;
		</fnrender>
     <actionHTML>
      <alepo-core:button id="activate-button" class="update-button" style="display:none;" languageKey="ACTIVATE_BANK"  onClick="javascript:activateDeActivateBankTypes(\"activateBank\");"/>
	  <alepo-core:button id="deactivate-button"   class="update-button" style="display:none;" languageKey="DEACTIVATE_BANK" onClick="javascript:activateDeActivateBankTypes(\"deActivateBank\");"/>
    </actionHTML>
</alepo-datatable:datatable>





















