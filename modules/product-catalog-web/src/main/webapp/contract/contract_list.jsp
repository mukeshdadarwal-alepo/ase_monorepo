
<jsp:directive.include file="../init.jsp"/>

<alepo-datatable:datatable tableIdentifier="oTableContract"	
	datatableColumns="
		checkbox,
		table.contract.contractIndex,
		table.contract.name,
		table.contract.tenure,
		[d]table.contract.availableFrom,
		[d]table.contract.withdrawOn,
		table.contract.description,
		table.contract.customField1,
		table.contract.customField2,
		table.contract.customField3,
		table.contract.customField4,
		table.contract.customField5,
		table.contract.customNumField1,
		table.contract.customNumField2,
		table.contract.customNumField3,
		table.contract.customNumField4,
		table.contract.customNumField5,
		table.contract.customNumField6,
		table.contract.customNumField7,
		table.contract.customNumField8,
		table.contract.customNumField9,
		table.contract.customNumField10,
		[d]table.contract.customDate1,
		[d]table.contract.customDate2,
		[d]table.contract.customDate3,
		[d]table.contract.customDate4,
		[d]table.contract.customDate5"
	searchColumns=""
	queryId="Contract.list"
	deleteVisible="true" 
	deleteCMD="deleteContract" 	
	languageKeyPrefix="Contract"
	addVisible="true" 
	usePostMethod="true"
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	sAjaxSource="<%=cleanResourceURL.toString()%>"
	entityClass="<%= Contract.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/contract/contract_form.jsp"
	updateMvcPath="/contract/contract_form.jsp"
	showUpdateLink="true"
	hidddenColumnsIndex="1,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26"
	addUpdateWithPopup="false">
</alepo-datatable:datatable>