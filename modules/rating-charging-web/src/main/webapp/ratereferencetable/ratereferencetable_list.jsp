<%@ include file="../init.jsp"%>
<%
	actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY", RateReferenceTables.class.getName());
	
	PortletURL importURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	importURL.setParameter("mvcPath", "/ratereferencetable/ratereferencetable_importview.jsp");
	importURL.setParameter("CMD", "form");
%>

<script type="text/javascript">
	function addImportLink(tableIndex){
		var url = '<%=importURL%>' + "&" + '<%=plns%>' + "recordId="+tableIndex;
		return url;
	}
</script>
	
<alepo-datatable:datatable tableIdentifier="oTableRateReferenceTable"	
	datatableColumns="
		checkbox,
		table.ratereferencetables.rateReferenceTableIndex,
		table.ratereferencetables.referenceTableName,
		table.ratereferencetables.description,
		Import"
	queryId="ratereferencetable.list" 	
	languageKeyPrefix="RATE_REFERENCE_TABLE"
	entityClass="<%=RateReferenceTables.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hidddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	addVisible="false"
	sortedColumnIndex="1"
	aaSorting="[[ 1, 'asc' ]]" 	
	deleteVisible="false" showUpdateLink="false">
	
	<fnrender columnIndex="4">	
		 return '<a href="'+addImportLink(row['rateReferenceTableIndex'])+'"><i class="fa-solid fa-pen pr-1"></i>Import</a>';
	</fnrender>
	
 	<actionHTML>
 		<%if(isShowable("deleteReference")){ %>	
		<input id="delete-button" type="Button"
			value="<liferay-ui:message key="RATE_REFERENCE_TABLE_DELETE"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>', oTableRateReferenceTable,'','Deleting this Record will Delete Data present in the Table!! Are you sure you want to delete Records?','json');"
			style="display: none;" />
			<%} %>
    </actionHTML>
   
</alepo-datatable:datatable>
