<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.rc.utils.tools.ajax.RateReferenceTableSQLAjaxProcessor"%>
<%
	actionURL.setParameter("CMD", "delete");
%>

<script type="text/javascript">
function addtableName(param, url, oTable, resultId, message, type)
{
	url = url + "&rateReferenceTableName=" + encodeURIComponent($("#rateReferenceTableName").val());
	confirmDelRecords(param, url, oTable,resultId,message, type); 
}

function getTableName(formId, data)
{
	data['rateReferenceTableName'] = $("#rateReferenceTableName").val();
}
</script>
	
<alepo-datatable:datatable tableIdentifier="oTableRateReferenceImport"	
	datatableColumns="
		checkbox,
		table.servicecategoryindex,
		table.category,
		table.contentlabel,
		table.description,
		table.rate1"
	languageKeyPrefix="RATE_REFERENCE_IMPORT"
	queryId="RATEREFERENCETABLE_IMPORT.LIST"
	entityClass="<%=RateReferenceTables.class.getName()%>"
	processorClass="<%=RateReferenceTableSQLAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	sortedColumnIndex="1"
	aaSorting="[[ 1, 'asc' ]]"
	addVisible="false"
	beforecallbackfunction="getTableName"
	deleteVisible="false" showUpdateLink="false">
	<fnrender columnIndex="0"> 
		return "<input type='checkbox' name='deleteItem'" + " value="+row['servicecategoryindex']+" 
		onclick=\"checkAllRev('deleteItem','check','oTableRateReferenceImport_delete-button','oTableRateReferenceImport-table');\" />";
	</fnrender>
 	<actionHTML>
 		<div style="display: none;">
 			<b><liferay-ui:message key="RATE_REFERENCE_TABLE_NAME" /> </b>:&nbsp; <input type="text" name="<portlet:namespace/>rateReferenceTableName" readonly="readonly" class="tableName">
 		</div>

		<button type="button" id="oTableRateReferenceImport_delete-button" class="delete-button float-right" onclick="javascript:addtableName('delmultiple', '<%=actionURL.toString()%>', oTableRateReferenceImport,'','','json');" style="display: none;">
          <i class="fa-regular fa-trash-can btn-icon"></i> <liferay-ui:message key="RATE_REFERENCE_IMPORT_DELETE"/>
        </button>
    </actionHTML>
   
</alepo-datatable:datatable>