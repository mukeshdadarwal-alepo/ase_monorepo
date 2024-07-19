<%@ include file="../init.jsp"%>

<%
	boolean success = GetterUtil.getBoolean((String) session.getAttribute("success"), false);
	session.removeAttribute("success");
	request.setAttribute("success", success);			
%>

<script>
jQuery(document).ready(function() {
	if(<%=success%>)
	{
		showSuccessAlert('', '<liferay-ui:message key="SUCCESSMSG"/>');
	}
});
</script>

<alepo-datatable:datatable tableIdentifier="oTableBillTestTarget" 
	datatableColumns="
		checkbox,
		table.billTestTarget.billTestTargetIndex,
		table.billTestTarget.billTestTargetName,
		table.billTestTarget.billTestTargetDescription,
		[d]table.billTestTarget.createdDate,
		table.billTestTarget.createdBy,
		[d]table.billTestTarget.updatedDate,
		table.billTestTarget.updatedBy" 
	searchColumns="
		table.billTestTarget.billTestTargetName"
	queryId="billtesttarget.list" 
	entityClass="<%=BillTestTarget.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	deleteCMD="deleteBillTestTargets" 
	languageKeyPrefix="BILLTESTTARGETS" 
	deleteVisible="true" 
	addVisible="true" 
	showUpdateLink="true" 
	addUpdateWithPopup="false"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="1"
	addMvcPath="/billtesttarget/billtesttargetcustomer_list.jsp?renderAjaxForm=false"
	updateMvcPath="/billtesttarget/billtesttarget_edit.jsp?renderAjaxForm=false"
	linkColumnIndex="2"
	deleteKeyColumnIndex="1">  
</alepo-datatable:datatable>