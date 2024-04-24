<%@ include file="../init.jsp"%>

<script type="text/javascript">
		function onSuccessExecute(data){
			oTableKB.draw(false);
		}
</script>

<alepo-datatable:datatable tableIdentifier="oTableKB"
	datatableColumns="checkbox,
		table.STANDARDREPLY.ttStandardReplyIndex,
		table.STANDARDREPLY.title,
		table.STANDARDREPLY.status,
		table.STANDARDREPLY.visibility,
		table.STANDARDREPLY.REPLYTEXT,
		table.DEPARTMENT.NAME,
		table.STANDARDREPLY.FORAFFILIATES"
	queryId="TTSTANDARDREPLY.REPLYLISTQUERY"	
	searchColumns="table.STANDARDREPLY.REPLYTEXT,
		table.STANDARDREPLY.status,
		table.STANDARDREPLY.title,
		table.DEPARTMENT.NAME,
		table.STANDARDREPLY.FORAFFILIATES,
		table.STANDARDREPLY.visibility"
	languageKeyPrefix="TROUBLETICKET_STANDARDREPLY"
	entityClass="<%=TTStandardReply.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath="/standardreply/standardreply_form.jsp"
	updateMvcPath="/standardreply/standardreply_edit.jsp"
	showUpdateLink="true"
	linkColumnIndex="2"
	deleteCMD="deleteReply"
	addVisible="true" 
	hidddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	popupWidthHeight = "450,500">
	<fnrender columnIndex="3"> 
		if(row['status'] ==1){
			return "Active";
		}else{
			return "Inactive";
		}
	</fnrender>
	<fnrender columnIndex="4"> 
		if(row['visibility'] ==1){
			return "Internal comments";
		}else if(row['visibility'] ==2){
			return "External comments";
		}else {
		return "Both";
		}
	</fnrender>
	<fnrender columnIndex="5"> 
	   return '<div style="word-wrap: break-word; width: 200px" >'+row['REPLYTEXT']+'</div>';
	</fnrender>
	<fnrender columnIndex="6">
		if((row['NAME'] != null) && (row['NAME'] != ""))
		{
			return row['NAME'];
		}
		else
		{
			return "N/A";
		}
	</fnrender>
	<fnrender columnIndex="7"> 
			if(row['FORAFFILIATES'] ==1)
			{
				return "Yes";
			}
			else if(row['FORAFFILIATES'] ==0)
			{
				return "No";
			}
	</fnrender>
	<searchColumnValues columnName="table.STANDARDREPLY.status">
			 =All,1=Active,0=Inactive
	</searchColumnValues>
	<searchColumnCriterias columnName="table.STANDARDREPLY.status">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.STANDARDREPLY.visibility">
			 =All,1=Internal comments,2=External comments,0=Both
	</searchColumnValues>
	<searchColumnCriterias columnName="table.STANDARDREPLY.visibility">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.STANDARDREPLY.FORAFFILIATES">
			=All,1=Yes,0=No
	</searchColumnValues>
	<searchColumnCriterias columnName="table.STANDARDREPLY.FORAFFILIATES">
	</searchColumnCriterias>
</alepo-datatable:datatable>